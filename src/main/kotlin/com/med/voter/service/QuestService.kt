package com.med.voter.service

import com.med.voter.domain.Quest
import org.springframework.data.domain.Sort
import java.time.LocalDateTime

interface QuestService {
    fun save(quest: Quest)
    fun delete(id: Long)
    fun findAll(): Iterable<Quest>
    fun findById(id: Long): Quest?
    fun findByUserId(userId: Long): List<Quest>
    fun findByDateTime(dt: LocalDateTime): List<Quest>
}