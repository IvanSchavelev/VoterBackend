package com.med.voter.controller

import jakarta.validation.Valid
import java.util.*
import java.util.stream.Collectors

import org.springframework.beans.factory.annotation.Autowired
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.security.authentication.AuthenticationManager
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.security.core.userdetails.UserDetails
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.security.core.GrantedAuthority
import org.springframework.security.core.authority.SimpleGrantedAuthority
import org.springframework.web.bind.annotation.CrossOrigin
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import io.swagger.v3.oas.annotations.Operation

import org.slf4j.LoggerFactory

import com.med.voter.dto.LoginUser
import com.med.voter.dto.RegisterUser
import com.med.voter.jwt.JwtResponse
import com.med.voter.jwt.ResponseMessage
import com.med.voter.domain.User
import com.med.voter.domain.Voter
import com.med.voter.dto.ChangeMyPassword
import com.med.voter.dto.UserData
import com.med.voter.jwt.JwtAuthEntryPoint
//import com.med.reg.jwt.JwtAuthEntryPoint.Companion.logger
import com.med.voter.repository.UserRepository
import com.med.voter.repository.GroupRepository
import com.med.voter.jwt.JwtProvider
import com.med.voter.service.VoterService
import io.swagger.v3.oas.annotations.security.SecurityRequirement
import org.springframework.security.core.annotation.AuthenticationPrincipal

@CrossOrigin(origins = ["*"], maxAge = 3600)
@RestController
@RequestMapping("/auth")
class AuthController() {

    @Autowired
    lateinit var authenticationManager: AuthenticationManager

    @Autowired
    lateinit var userRepository: UserRepository

    @Autowired
    lateinit var groupRepository: GroupRepository

    @Autowired
    lateinit var encoder: PasswordEncoder

    @Autowired
    lateinit var jwtProvider: JwtProvider

    @Autowired
    private val tokenProvider: JwtProvider? = null

    @Autowired
    lateinit var voterService: VoterService

    @PostMapping("/signin")
    @Operation(summary = "Авторизация")
    fun authenticateUser(
        @Valid @RequestBody loginRequest: LoginUser): ResponseEntity<*> {

        val userCandidate: Optional<User> = userRepository.findByUsername(loginRequest.username!!)

        /*val user = userCandidate.get()
        logger.error("USER CANDIDATE: ${user.username}")*/

        if (userCandidate.isPresent) {
            val user: User = userCandidate.get()

            //logger.error("1) USER CANDIDATE: ${user.username}")

            val authentication = authenticationManager.authenticate(
                UsernamePasswordAuthenticationToken(loginRequest.username, loginRequest.password))

            //logger.error("2) AUTHENTICATION: ${authentication.name}")

            SecurityContextHolder.getContext().setAuthentication(authentication)
            val jwt: String = jwtProvider.generateJwtToken(user.username!!)
            val authorities: List<GrantedAuthority> = user.groups!!.stream().map({ role -> SimpleGrantedAuthority(role.name)}).collect(Collectors.toList<GrantedAuthority>())
            return ResponseEntity.ok(JwtResponse(user.id, user.username, user.fullname, jwt, authorities))
        } else {
            return ResponseEntity(ResponseMessage("Пользователь не найден"),
                HttpStatus.BAD_REQUEST)
        }
    }

    @PostMapping("/signup")
    @Operation(summary = "Регистрация")
    fun registerUser(
        @Valid @RequestBody registerUser: RegisterUser): ResponseEntity<*> {

        val userCandidate: Optional<User> = userRepository.findByUsername(registerUser.username!!)

        if (!userCandidate.isPresent) {
            if (usernameExists(registerUser.username!!)) {
                return ResponseEntity(ResponseMessage("Такой логин уже занят"),
                    HttpStatus.BAD_REQUEST)
            }
            else if (fullnameExists(registerUser.fullname!!)) {
                return ResponseEntity(ResponseMessage("Пользователь с таким именем уже зарегистрирован"),
                    HttpStatus.BAD_REQUEST)
            }

            // Creating user's account
            val user = User(
                0,
                registerUser.username!!,
                registerUser.fullname!!,
                encoder.encode(registerUser.password),
                true
            )
            user!!.groups = Arrays.asList(groupRepository.findByName("ROLE_USER").get())

            userRepository.save(user)

            return ResponseEntity(ResponseMessage("Пользователь ${user.username} успешно зарегистрирован"), HttpStatus.OK)
        } else {
            return ResponseEntity(ResponseMessage("Пользователь уже существует"),
                HttpStatus.BAD_REQUEST)
        }
    }

    @PostMapping("/changeMyPassword")
    @SecurityRequirement(name = "JWT")
    @Operation(summary = "Изменение своего пароля")
    fun changeMyPassword(
        @Valid @RequestBody changeMyPassword: ChangeMyPassword,
        @AuthenticationPrincipal currentUser: UserDetails?/*,
        @RequestHeader(name="Authorization")
        @Parameter(description = "Токен авторизации")
        token: String?*/): ResponseEntity<*> {

        if (currentUser != null) {
            val username = currentUser.username
            val userCandidate: Optional<User> = userRepository.findByUsername(username)
            if (userCandidate.isPresent) {
                val user = userCandidate.get()
                val tempauth = authenticationManager.authenticate(
                    UsernamePasswordAuthenticationToken(
                        username,
                        changeMyPassword.oldpassword))
                if (tempauth.isAuthenticated) {
                    user.password = encoder.encode(changeMyPassword.newpassword)
                    userRepository.save(user)
                    return ResponseEntity(ResponseMessage("Пароль пользователя ${username} изменён"), HttpStatus.OK)
                }
                else {
                    return ResponseEntity(ResponseMessage("Неправильный старый пароль"),
                        HttpStatus.BAD_REQUEST)
                }
            } else {
                return ResponseEntity(ResponseMessage("Текущий пользователь не найден"),
                    HttpStatus.BAD_REQUEST)
            }
        }
        else {
            return ResponseEntity(ResponseMessage("Не видно авторизованного пользователя"),
                HttpStatus.BAD_REQUEST)
        }
    }

    @PostMapping("/setMyData")
    @SecurityRequirement(name = "JWT")
    @Operation(summary = "Изменение своих данных")
    fun setMyData(
        @Valid @RequestBody userData: UserData,
        @AuthenticationPrincipal currentUser: UserDetails?): ResponseEntity<*> {

        if (currentUser != null) {
            val username = currentUser.username
            val userCandidate: Optional<User> = userRepository.findByUsername(username)
            if (userCandidate.isPresent) {
                val user = userCandidate.get()
                var voterList = voterService.findByUserId(user.id!!)
                var voterId: Long? =
                    if (voterList.isEmpty()) null
                    else voterList[0].id
                var voter = Voter(voterId,user.id,userData.sex,userData.birthdate)
                try {
                    voterService.save(voter)
                    return ResponseEntity(ResponseMessage("Данные пользователя сохранены"), HttpStatus.OK)
                }
                catch (e: Exception) {
                    return ResponseEntity(ResponseMessage("Ошибка сохранения данных пользователя"),
                        HttpStatus.BAD_REQUEST)
                }
            } else {
                return ResponseEntity(ResponseMessage("Текущий пользователь не найден"),
                    HttpStatus.BAD_REQUEST)
            }
        }
        else {
            return ResponseEntity(ResponseMessage("Не видно авторизованного пользователя"),
                HttpStatus.BAD_REQUEST)
        }
    }

    private fun fullnameExists(fullname: String): Boolean {
        return userRepository.findByFullname(fullname).isPresent
    }

    private fun usernameExists(username: String): Boolean {
        return userRepository.findByUsername(username).isPresent
        //return userRepository.findByUsername(username).count() > 0
    }

    companion object {
        private val logger = LoggerFactory.getLogger(JwtAuthEntryPoint::class.java)
    }
}
