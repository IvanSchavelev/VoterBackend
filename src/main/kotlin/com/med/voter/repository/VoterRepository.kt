package com.med.voter.repository

import com.med.voter.domain.Voter
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.CrudRepository
import org.springframework.data.repository.query.Param
import org.springframework.stereotype.Repository

@Repository
interface VoterRepository: CrudRepository<Voter, Long> {
    fun findByUserId(@Param("user_id")userId: Long): List<Voter>
}
