package com.med.voter.repository

import com.med.voter.domain.Quest
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.CrudRepository
import org.springframework.data.repository.query.Param
import org.springframework.stereotype.Repository
import java.time.LocalDateTime

@Repository
interface QuestRepository: CrudRepository<Quest, Long> {
    fun findByUserId(@Param("user_id")userId: Long): List<Quest>

    @Query("from Quest q where :dt between coalesce(q.start,'1900-01-01T00:00:00') and coalesce(q.end,'9999-12-31T23:59:59')")
    fun findByDateTime(@Param("dt") dt: LocalDateTime): List<Quest>
}