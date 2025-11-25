package com.med.voter.repository

import com.med.voter.domain.Opt
import com.med.voter.domain.Quest
import com.med.voter.dto.OptStat
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.CrudRepository
import org.springframework.data.repository.query.Param
import org.springframework.stereotype.Repository
import org.springframework.transaction.annotation.Transactional
import java.time.LocalDateTime

@Repository
interface OptRepository: CrudRepository<Opt,Long> {
    fun findByQuestId(@Param("questId")questId: Long): List<Opt>

    //@Transactional
    fun deleteByQuestId(@Param("questId")questId: Long)

    @Query("select opt_id as id, opt_text as text, count(*) as cnt " +
            "from opt inner join ans on opt.opt_id = ans.ans_opt_id " +
            "inner join vote on ans.ans_vote_id = vote.vote_id " +
            "where opt.opt_quest_id = :questId " +
            "and vote.vote_time between " +
            "cast(coalesce(:minTime,'1900-01-01T00:00:00') as timestamp) and " +
            "cast(coalesce(:maxTime,'9999-12-31T23:59:59') as timestamp) " +
            "group by opt_id, opt_text ", nativeQuery = true)
    fun getOptStatistics(
        @Param("questId")questId: Long,
        @Param("minTime")minTime: LocalDateTime?,
        @Param("maxTime")maxTime: LocalDateTime?): List<OptStat>
}