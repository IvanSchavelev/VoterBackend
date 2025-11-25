package com.med.voter.service

import com.med.voter.domain.Ans
import java.time.LocalDateTime

interface AnsService {
    fun save(ans: Ans)
    fun delete(id: Long)
    //fun findAll(): Iterable<Ans>
    fun findById(id: Long): Ans?
    fun findByVoteId(voteId: Long): List<Ans>
    fun findByQuestId(questId: Long): List<Ans>
    fun findByQuestIdAndTimeBetween(questId: Long, minTime: LocalDateTime, maxTime: LocalDateTime): List<Ans>
}