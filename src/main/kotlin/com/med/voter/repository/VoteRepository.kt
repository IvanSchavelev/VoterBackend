package com.med.voter.repository

import com.med.voter.domain.Vote
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.CrudRepository
import org.springframework.data.repository.query.Param
import org.springframework.stereotype.Repository
import org.springframework.transaction.annotation.Transactional
import java.time.LocalDateTime

@Repository
interface VoteRepository : CrudRepository<Vote, Long> {
    fun findByUserId(@Param("userId")userId: Long): List<Vote>
    fun findByQuestId(@Param("questId")questId: Long): List<Vote>
    fun findByUserIdAndQuestId(
        @Param("userId")userId: Long,
        @Param("questId")questId: Long): List<Vote>
    fun findByTimeBetween(
        @Param("minTime")minTime: LocalDateTime,
        @Param("maxTime")maxTime: LocalDateTime): List<Vote>

    @Transactional
    fun deleteByQuestId(@Param("questId")questId: Long)
}