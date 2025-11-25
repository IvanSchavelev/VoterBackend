package com.med.voter.service

import com.med.voter.domain.Opt
import com.med.voter.dto.OptStat
import java.time.LocalDateTime

interface OptService {
    fun save(opt: Opt)
    fun delete(id: Long)
    fun deleteByQuestId(questId: Long)
    //fun findAll(): Iterable<Opt>
    fun findById(id: Long): Opt?
    fun findByQuestId(questId: Long): List<Opt>
    fun getOptStatistics(questId: Long, minTime: LocalDateTime? = null, maxTime: LocalDateTime? = null): List<OptStat>
}