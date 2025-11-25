package com.med.voter.service

import com.med.voter.domain.Quest
import com.med.voter.repository.QuestRepository
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.data.domain.Sort
import org.springframework.stereotype.Service
import java.time.LocalDateTime

@Service
class QuestServiceImpl : QuestService {

    @Autowired
    lateinit var questRepository: QuestRepository

    override fun save(quest: Quest) {
        questRepository.save(quest)
    }

    override fun delete(id: Long) {
        questRepository.deleteById(id)
    }

    override fun findAll(): Iterable<Quest> {
        return questRepository.findAll()
    }

    override fun findById(id: Long): Quest? {
        val res = questRepository.findById(id)
        if (res.isPresent) {
            return res.get()
        }
        else return null
        /*return questRepository.findById(id).map { quest -> quest }.orElse(null)*/
    }

    override fun findByUserId(userId: Long): List<Quest> {
        return questRepository.findByUserId(userId)
    }

    override fun findByDateTime(dt: LocalDateTime): List<Quest> {
        return questRepository.findByDateTime(dt)
    }
}