package com.med.voter.controller

import com.med.voter.domain.Voter
import com.med.voter.jwt.ResponseMessage
import com.med.voter.service.VoterService
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.Parameter
import io.swagger.v3.oas.annotations.security.SecurityRequirement
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.security.access.prepost.PreAuthorize
import org.springframework.web.bind.annotation.*

@RestController
@SecurityRequirement(name = "JWT")
@PreAuthorize("hasAnyRole('USER','ADMIN')")
@RequestMapping("/voter")
class VoterController() {
//class VoterController(@Autowired val voterService: VoterService) {

    @Autowired
    lateinit var voterService: VoterService

    @PostMapping("/voter")
    @Operation(summary = "Сохранить респондента")
    fun saveVoter(@RequestBody voter: Voter): ResponseEntity<Voter> {
        try {
            voterService.save(voter)
            return ResponseEntity.ok(voter)
        }
        catch (e: Exception) {
            return ResponseEntity.badRequest().build()
        }
    }

    @DeleteMapping("/voter/{id}")
    @Operation(summary = "Удалить информацию о респонденте по его идентификатору")
    fun deleteVoter(
        @PathVariable(value = "id")
        @Parameter(description = "Id респондента", required = true)
        id: Long): ResponseEntity<*> {
        try {
            voterService.delete(id)
            return ResponseEntity(ResponseMessage("Информация о респонденте удалена"),
                HttpStatus.OK)
            /*return ResponseEntity.noContent().header("Content-Length", "0").build()*/
        }
        catch (e: Exception) {
            return ResponseEntity(ResponseMessage("Ошибка удаления информации о респонденте"),
                HttpStatus.BAD_REQUEST)
            /*return ResponseEntity.badRequest().build()*/
        }
    }

    @GetMapping("/voters")
    @Operation(summary = "Получить информацию обо всех респондентах")
    fun getAllVoters(): ResponseEntity<Iterable<Voter>> {
        return ResponseEntity.ok(voterService.findAll())
    }

    @GetMapping("/voter/{id}")
    @Operation(summary = "Получить информацию о респонденте по его идентификатору")
    fun getVoterById(
        @PathVariable(value = "id")
        @Parameter(description = "Id респондента", required = true)
        id: Long): ResponseEntity<Voter> {
        val voter = voterService.findById(id)
        if (voter != null)
            return ResponseEntity.ok(voter)
        else
            return ResponseEntity.notFound().build()
    }

    @GetMapping("/votersByUserId")
    @Operation(summary = "Получить респондента по id пользователя")
    fun getVoterByUserId(
        @RequestParam("user_id")
        @Parameter(description = "Id пользователя")
        userId: Long): ResponseEntity<List<Voter>> {
        val list = voterService.findByUserId(userId)
        if (list.count() > 0)
            return ResponseEntity.ok(list)
        else
            return ResponseEntity.notFound().build()
    }

}