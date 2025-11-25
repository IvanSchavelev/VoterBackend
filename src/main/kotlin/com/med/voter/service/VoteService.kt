package com.med.voter.service

import com.med.voter.domain.Vote
import java.time.LocalDateTime

interface VoteService {
    fun save(vote: Vote)
    fun delete(id: Long)
    fun deleteByQuestId(questId: Long)
    //fun findAll(): Iterable<Vote>
    fun findById(id: Long): Vote?
    fun findByUserId(userId: Long): List<Vote>
    fun findByQuestId(questId: Long): List<Vote>
    fun findByUserIdAndQuestId(userId: Long, questId: Long): List<Vote>
    fun findByTimeBetween(minTime: LocalDateTime, maxTime: LocalDateTime): List<Vote>
}