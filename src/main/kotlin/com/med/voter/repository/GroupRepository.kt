package com.med.voter.repository

import java.util.Optional
import com.med.voter.domain.Group
import org.springframework.data.repository.query.Param
import org.springframework.data.repository.CrudRepository
import org.springframework.stereotype.Repository

@Repository
interface GroupRepository : CrudRepository<Group, Long> {

    fun findByName(@Param("name") name: String): Optional<Group>
}