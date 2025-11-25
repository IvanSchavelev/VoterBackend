package com.med.voter.controller

import com.med.voter.domain.Opt
import com.med.voter.domain.Quest
import com.med.voter.domain.User
import com.med.voter.domain.Ans
import com.med.voter.domain.Vote
import com.med.voter.dto.OptStat
import com.med.voter.dto.QuestDto
import com.med.voter.dto.VoteDto
import com.med.voter.jwt.ResponseMessage
import com.med.voter.repository.UserRepository
import com.med.voter.service.OptService
import com.med.voter.service.QuestService
import com.med.voter.service.VoteService
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.Parameter
import io.swagger.v3.oas.annotations.security.SecurityRequirement
import jakarta.validation.Valid
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.security.access.prepost.PreAuthorize
import org.springframework.security.core.annotation.AuthenticationPrincipal
import org.springframework.security.core.userdetails.UserDetails
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import java.time.LocalDateTime
import java.util.Optional

@RestController
@SecurityRequirement(name = "JWT")
@PreAuthorize("hasAnyRole('USER','ADMIN')")
@RequestMapping("/main")
class MainController {

    @Autowired
    lateinit var userRepository: UserRepository

    @Autowired
    lateinit var questService: QuestService

    @Autowired
    lateinit var optService: OptService

    @Autowired
    lateinit var voteService: VoteService

    /*@Autowired
    lateinit var ansService: AnsService*/

    /*@PostMapping("/quest")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Сохранить опрос")
    fun saveQuest(@RequestBody quest: Quest): ResponseEntity<Quest> {
        try {
            questService.save(quest)
            return ResponseEntity.ok(quest)
        }
        catch (e: Exception) {
            return ResponseEntity.badRequest().build()
        }
    }*/

    @PostMapping("/quest")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Сохранить опрос")
    fun saveQuest2(
        @Valid @RequestBody questDto: QuestDto,
        @AuthenticationPrincipal currentUser: UserDetails?): ResponseEntity<Quest> {
        // Текущий пользователь для сохранения нового опроса
        var user: User? = null
        if (currentUser != null) {
            val username = currentUser.username
            val userCandidate: Optional<User> = userRepository.findByUsername(username)
            if (userCandidate.isPresent) {
                user = userCandidate.get()
            }
        }
        // Если текущий пользователь не определён, создавать опрос нельзя
        if (user == null) {
            return ResponseEntity.status(403).build()
            /*return ResponseEntity(ResponseMessage("Не определён текущий пользователь"), HttpStatus.BAD_REQUEST)*/
        }
        // Существующий опрос для обновления
        var quest: Quest? = null
        if (questDto.id != null) {
            quest = questService.findById(questDto.id!!)
        }
        // Если существующий опрос по id не найден, создаём новый под id текущего пользователя
        if (quest == null)
            quest = Quest(
                null,
                user.id!!,
                questDto.text,
                questDto.limit,
                questDto.start,
                questDto.end
            )
        // Если существующий опрос по id найден, изменяем его содержание, в том числе авторство
        else {
            quest.userId = user.id!!
            quest.text = questDto.text
            quest.limit = questDto.limit
            quest.start = questDto.start
            quest.end = questDto.end
        }
        try {
            questService.save(quest)
            return ResponseEntity.ok(quest)
        }
        catch (e: Exception) {
            /*return ResponseEntity(ResponseMessage("Ошибка создания опроса"), HttpStatus.BAD_REQUEST)*/
            /*return ResponseEntity.badRequest().build()*/
            return ResponseEntity.status(404).build()
        }
    }

    @DeleteMapping("/quest/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Удалить опрос по его идентификатору")
    fun deleteQuest(
        @PathVariable(value = "id")
        @Parameter(description = "Id опроса", required = true)
        id: Long): ResponseEntity<*> {
        try {
            questService.delete(id)
            return ResponseEntity(ResponseMessage("Опрос удалён"),
                HttpStatus.OK)
            /*return ResponseEntity.noContent().header("Content-Length", "0").build()*/
        }
        catch (e: Exception) {
            return ResponseEntity(ResponseMessage("Ошибка удаления опроса"),
                HttpStatus.BAD_REQUEST)
            /*return ResponseEntity.badRequest().build()*/
        }
    }

    @GetMapping("/quests")
    @Operation(summary = "Получить все опросы")
    fun getAllQuests(): ResponseEntity<Iterable<Quest>> {
        try {
            return ResponseEntity.ok(questService.findAll())
        }
        catch (e: Exception) {
            return ResponseEntity.badRequest().build()
        }
    }

    @GetMapping("/quest/{id}")
    @Operation(summary = "Получить опрос по его идентификатору")
    fun getQuestById(
        @PathVariable(value = "id")
        @Parameter(description = "Id опроса", required = true)
        id: Long): ResponseEntity<Quest> {
        val quest = questService.findById(id)
        if (quest != null)
            return ResponseEntity.ok(quest)
        else
            return ResponseEntity.notFound().build()
    }

    @GetMapping("/questsByUserId")
    @Operation(summary = "Получить опросы по id автора")
    fun getQuestsByUserId(
        @RequestParam("userId")
        @Parameter(description = "Id пользователя")
        userId: Long): ResponseEntity<List<Quest>> {
        val list = questService.findByUserId(userId)
        if (list.count() > 0)
            return ResponseEntity.ok(list)
        else
            return ResponseEntity.notFound().build()
    }

    @GetMapping("/actualQuests")
    @Operation(summary = "Получить актуальные опросы")
    fun getActualQuests(): ResponseEntity<Iterable<Quest>> {
        return ResponseEntity.ok(questService.findByDateTime(LocalDateTime.now()))
    }

    @PostMapping("/opt")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Сохранить вариант ответа")
    fun saveOpt(@RequestBody opt: Opt): ResponseEntity<Opt> {
        try {
            optService.save(opt)
            return ResponseEntity.ok(opt)
        }
        catch (e: Exception) {
            return ResponseEntity.badRequest().build()
        }
    }

    @DeleteMapping("/opt/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Удалить вариант ответа по его идентификатору")
    fun deleteOpt(
        @PathVariable(value = "id")
        @Parameter(description = "Id варианта ответа", required = true)
        id: Long): ResponseEntity<*> {
        try {
            optService.delete(id)
            return ResponseEntity(ResponseMessage("Вариант ответа удалён"),
                HttpStatus.OK)
            /*return ResponseEntity.noContent().header("Content-Length", "0").build()*/
        }
        catch (e: Exception) {
            return ResponseEntity(ResponseMessage("Ошибка удаления варианта ответа"),
                HttpStatus.BAD_REQUEST)
            /*return ResponseEntity.badRequest().build()*/
        }
    }

    @DeleteMapping("/optsByQuestId/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Удалить все варианты ответа по идентификатору вопроса")
    fun deleteOptsByQuestId(
        @PathVariable(value = "id")
        @Parameter(description = "Id опроса", required = true)
        id: Long): ResponseEntity<*> {
        try {
            optService.deleteByQuestId(id)
            return ResponseEntity(ResponseMessage("Варианты ответов удалены"),
                HttpStatus.OK)
            /*return ResponseEntity.noContent().header("Content-Length", "0").build()*/
        }
        catch (e: Exception) {
            return ResponseEntity(ResponseMessage("Ошибка удаления вариантов ответов"),
                HttpStatus.BAD_REQUEST)
            /*return ResponseEntity.badRequest().build()*/
        }
    }

    @GetMapping("/opt/{id}")
    @Operation(summary = "Получить вариант ответа по его идентификатору")
    fun getOptById(
        @PathVariable(value = "id")
        @Parameter(description = "Id варианта ответа", required = true)
        id: Long): ResponseEntity<Opt> {
        val opt = optService.findById(id)
        if (opt != null)
            return ResponseEntity.ok(opt)
        else
            return ResponseEntity.notFound().build()
    }

    @GetMapping("/optsByQuestId")
    @Operation(summary = "Получить варианты ответа по id вопроса")
    fun getOptsByQuestId(
        @RequestParam("questId")
        @Parameter(description = "Id опроса")
        questId: Long): ResponseEntity<List<Opt>> {
        val list = optService.findByQuestId(questId)
        if (list.count() > 0)
            return ResponseEntity.ok(list)
        else
            return ResponseEntity.notFound().build()
    }

    @PostMapping("/vote")
    @Operation(summary = "Сохранить факт голосования")
    fun saveVote2(
        @Valid @RequestBody voteDto: VoteDto,
        @AuthenticationPrincipal currentUser: UserDetails?): ResponseEntity<Vote> {
        // Текущий пользователь для сохранения факта голосования
        var user: User? = null
        if (currentUser != null) {
            val username = currentUser.username
            val userCandidate: Optional<User> = userRepository.findByUsername(username)
            if (userCandidate.isPresent) {
                user = userCandidate.get()
            }
        }
        // Если текущий пользователь не определён, создавать факт голосования нельзя
        if (user == null) {
            return ResponseEntity.status(403).build()
            /*return ResponseEntity(ResponseMessage("Не определён текущий пользователь"), HttpStatus.BAD_REQUEST)*/
        }
        // Для контроля корректности ответов надо проверить, есть ли такой вопрос
        val quest = questService.findById(voteDto.questId)
        if (quest == null)
            return ResponseEntity.status(424).build()
        // Для контроля корректности ответов надо проверить, есть ли в вопросе такие варианты ответов
        voteDto.optIds.forEach { optId ->
            var found = false
            quest.optList.forEach { opt ->
                if (opt.id == optId)
                    found = true
            }
            if (!found)
                return ResponseEntity.status(424).build()
        }
        // Надо проверить, не превышено ли максимально допустимое число ответов
        if (voteDto.optIds.count() > quest.limit)
            return ResponseEntity.status(413).build()
        // Проверка, голосовал ли уже этот пользователь по этому опросу
        var vote: Vote? = null
        val list = voteService.findByUserIdAndQuestId(user.id!!, quest.id!!)
        if (list.count() > 0)
            vote = list[0]
        // Если пользователь ещё не голосовал по этому опросу, создаём новый факт голосования
        if (vote == null) {
            vote = Vote(
                null,
                user.id!!,
                voteDto.questId,
                LocalDateTime.now(),
                MutableList<Ans>(0, { Ans(null, 0, 0) })
            )
        }
        // Если пользователь уже голосовал по этому опросу, обновляем дату и очищаем список ответов
        else {
            vote.time = LocalDateTime.now()
            vote.ansList.clear()
        }
        // Добавляем выбранные варианты ответов
        voteDto.optIds.forEach { optId ->
            vote.ansList.add(Ans(null, vote.id, optId))
        }
        // Вставляем факт голосования с выбранными вариантами ответов
        try {
            voteService.save(vote)
            return ResponseEntity.ok(vote)
        }
        catch (e: Exception) {
            /*return ResponseEntity(ResponseMessage("Ошибка создания опроса"), HttpStatus.BAD_REQUEST)*/
            /*return ResponseEntity.badRequest().build()*/
            return ResponseEntity.status(404).build()
        }
    }

    @GetMapping("/votesByQuestIdAndUserId")
    @Operation(summary = "Получить факты голосования по id пользователя и id опроса")
    fun getVotesByQuestIdAndUserId(
        @RequestParam("userId")
        @Parameter(description = "Id пользователя")
        userId: Long,
        @RequestParam("questId")
        @Parameter(description = "Id опроса")
        questId: Long): ResponseEntity<List<Vote>> {
        val list = voteService.findByUserIdAndQuestId(userId, questId)
        if (list.count() > 0)
            return ResponseEntity.ok(list)
        else
            return ResponseEntity.notFound().build()
    }

    @GetMapping("/getOptStatistics")
    @Operation(summary = "Получить варианты ответа по id вопроса")
    fun getOptStatistics(
        @RequestParam("questId")
        @Parameter(description = "Id опроса")
        questId: Long): ResponseEntity<List<OptStat>> {
        val list = optService.getOptStatistics(questId)
        if (list.count() > 0)
            return ResponseEntity.ok(list)
        else
            return ResponseEntity.notFound().build()
    }

}