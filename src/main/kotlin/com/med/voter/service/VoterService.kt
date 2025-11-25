package com.med.voter.service

import com.med.voter.domain.Voter

interface VoterService {
    //fun create(voter: Voter)
    //fun update(voter: Voter)
    fun save(voter: Voter)
    fun delete(id: Long)
    fun findAll(): Iterable<Voter>
    fun findById(id: Long): Voter?
    fun findByUserId(userId: Long): List<Voter>
}