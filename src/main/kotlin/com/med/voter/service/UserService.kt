package com.med.voter.service

import com.med.voter.domain.User

interface UserService {
    fun delete(id: Long)
    fun findAll(): Iterable<User>
    fun findById(id: Long): User?
    fun findByUsername(username: String): User?
    fun findByFullname(fullname: String): User?
    fun findByStr(str: String): List<User>
}