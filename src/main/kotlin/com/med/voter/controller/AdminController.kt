package com.med.voter.controller

import com.med.voter.domain.Group
import jakarta.validation.Valid
import java.util.*

import org.springframework.beans.factory.annotation.Autowired
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.security.authentication.AuthenticationManager
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.security.access.prepost.PreAuthorize
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

import org.slf4j.LoggerFactory

import com.med.voter.jwt.ResponseMessage
import com.med.voter.domain.User
import com.med.voter.dto.ChangePassword
import com.med.voter.dto.SetRole
import com.med.voter.jwt.JwtAuthEntryPoint
//import com.med.reg.jwt.JwtAuthEntryPoint.Companion.logger
import com.med.voter.repository.UserRepository
import com.med.voter.repository.GroupRepository
import com.med.voter.jwt.JwtProvider
import org.springframework.web.bind.annotation.GetMapping
import com.med.voter.service.UserService
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.Parameter
import io.swagger.v3.oas.annotations.security.SecurityRequirement
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.ResponseBody

@RestController
@SecurityRequirement(name = "JWT")
@PreAuthorize("hasRole('ADMIN')")
//@PreAuthorize("hasAnyRole('USER','ADMIN')")
@RequestMapping("/admin")
class AdminController(@Autowired val userService: UserService) {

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

    @DeleteMapping("/user/{id}")
    //@PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Удалить пользователя по его идентификатору")
    fun deleteUser(
        @PathVariable(value = "id")
        @Parameter(description = "Id пользователя", required = true)
        id: Long): ResponseEntity<*> {
        try {
            userService.delete(id)
            return ResponseEntity(ResponseMessage("Пользователь удалён"),
                HttpStatus.OK)
            /*return ResponseEntity.noContent().header("Content-Length", "0").build()*/
        }
        catch (e: Exception) {
            return ResponseEntity(ResponseMessage("Ошибка удаления пользователя"),
                HttpStatus.BAD_REQUEST)
            /*return ResponseEntity.badRequest().build()*/
        }
    }

    @GetMapping("/users")
    //@PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    @ResponseBody
    @Operation(summary = "Получить информацию обо всех пользователях")
    fun getAllUsers(): ResponseEntity<Iterable<User>> {
        try {
            return ResponseEntity.ok(userService.findAll())
        }
        catch (e: Exception) {
            return ResponseEntity(emptyList<User>(), HttpStatus.FORBIDDEN)
        }
    }

    @GetMapping("/user/{id}")
    @ResponseBody
    @Operation(summary = "Получить информацию о пользователе по его идентификатору")
    fun getUserById(
        @PathVariable(value = "id")
        @Parameter(description = "User id", required = true)
        id: Long): ResponseEntity<User> {
        val user = userService.findById(id)
        if (user != null)
            return ResponseEntity.ok(user)
        else
            return ResponseEntity.notFound().build()
    }

    @GetMapping("/userByUsername")
    @Operation(summary = "Получить пользователя по имени (логину)")
    fun getUserByUsername(
        @RequestParam("username")
        @Parameter(description = "Имя пользователя")
        username: String): ResponseEntity<User> {
        val user = userService.findByUsername(username)
        if (user != null)
            return ResponseEntity.ok(user)
        else
            return ResponseEntity.notFound().build()
    }

    @GetMapping("/userByFullname")
    @ResponseBody
    @Operation(summary = "Получить пользователя по полному имени")
    fun getUserByFullname(
        @RequestParam("fullname")
        @Parameter(description = "Полное имя пользователя")
        fullname: String/*,
        @RequestHeader(name="Authorization")
        @Parameter(description = "Токен авторизации")
        token: String*/): ResponseEntity<User> {
        val user = userService.findByFullname(fullname)
        if (user != null)
            return ResponseEntity.ok(user)
        else
            return ResponseEntity.notFound().build()
    }

    @GetMapping("/usersByStr")
    @ResponseBody
    @Operation(summary = "Получить пользователей по подстроке полного имени или логина")
    fun getUsersByFullnameLike(
        @RequestParam("str")
        @Parameter(description = "Строка поиска")
        str: String): ResponseEntity<List<User>> {
        try {
            return ResponseEntity.ok(userService.findByStr(str))
        }
        catch (e: Exception) {
            return ResponseEntity(emptyList<User>(), HttpStatus.FORBIDDEN)
        }
    }

    @PostMapping("/changePassword")
    //@PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Изменение пароля указанного пользователя")
    fun changePassword(@Valid @RequestBody changePassword: ChangePassword): ResponseEntity<*> {

        val userCandidate: Optional <User> = userRepository.findByUsername(changePassword.username!!)

        if (userCandidate.isPresent) {
            val user = userCandidate.get()
            user.password = encoder.encode(changePassword.newpassword)
            userRepository.save(user)
            return ResponseEntity(ResponseMessage("Пароль пользователя ${changePassword.username} изменён"), HttpStatus.OK)
        } else {
            return ResponseEntity(ResponseMessage("Текущий пользователь не найден"),
                HttpStatus.BAD_REQUEST)
        }
    }

    @PostMapping("/setRole")
    //@PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Изменение роли указанного пользователя")
    fun setRole(@Valid @RequestBody setRole: SetRole): ResponseEntity<*> {
        val userCandidate: Optional<User> = userRepository.findByUsername(setRole.username)
        val groupCandidate = groupRepository.findByName(setRole.role)
        if (userCandidate.isPresent and groupCandidate.isPresent) {
            val user = userCandidate.get()
            val group = groupCandidate.get()
            var found: Boolean = false
            user.groups.forEach { gr -> if (gr.name == group.name) found = true }
            if (!found and setRole.enable)
                user.groups.add(group)
            if (found and !(setRole.enable))
                user.groups.removeIf { gr -> gr.name == group.name }
            userRepository.save(user)
            return ResponseEntity(ResponseMessage("Роль пользователя ${setRole.username} изменена"), HttpStatus.OK)
        } else {
            if (!userCandidate.isPresent)
                return ResponseEntity(
                    ResponseMessage("Пользователь не найден"),
                    HttpStatus.BAD_REQUEST)
            if (!groupCandidate.isPresent)
                return ResponseEntity(
                    ResponseMessage("Неизвестная роль"),
                    HttpStatus.BAD_REQUEST)
            return ResponseEntity(
                ResponseMessage("Неизвестная ошибка"),
                HttpStatus.INTERNAL_SERVER_ERROR)
        }
    }

    companion object {
        private val logger = LoggerFactory.getLogger(JwtAuthEntryPoint::class.java)
    }
}
