package com.med.voter.repository

import com.med.voter.domain.Ans
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.CrudRepository
import org.springframework.data.repository.query.Param
import org.springframework.stereotype.Repository
import java.time.LocalDateTime

@Repository
interface AnsRepository : CrudRepository<Ans, Long> {
    fun findByVoteId(@Param("voteId")voteId: Long): List<Ans>

    @Query("from Ans a inner join Vote v on a.voteId = v.id where v.questId = :questId")
    fun findByQuestId(@Param("questId")questId: Long): List<Ans>

    @Query("from Ans a inner join Vote v on a.voteId = v.id where v.questId = :questId and v.time between :minTime and :maxTime")
    fun findByQuestIdAndTimeBetween(
        @Param("questId")questId: Long,
        @Param("minTime")minTime: LocalDateTime,
        @Param("maxTime")maxTime: LocalDateTime): List<Ans>

}