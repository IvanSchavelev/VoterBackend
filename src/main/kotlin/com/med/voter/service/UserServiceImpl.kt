package com.med.voter.service

import com.med.voter.domain.User
import com.med.voter.repository.UserRepository
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.stereotype.Service

@Service
class UserServiceImpl(@Autowired val userRepository: UserRepository) : UserService {
    override fun delete(id: Long) {
        return userRepository.deleteById(id)
    }

    override fun findAll(): Iterable<User> {
        return userRepository.findAll()
    }

    override fun findById(id: Long): User? {
        val res = userRepository.findById(id)
        if (res.isPresent()) {
            return res.get()
        }
        else return null
        /*return userRepository.findById(id).map {
            user -> user
        }.orElse(null)*/
    }

    override fun findByUsername(username: String): User? {
        //return userRepository.findByStr(username).firstOrNull()
        val res = userRepository.findByUsername(username)
        if (res.isPresent()) {
            return res.get()
        }
        else return null
        /*return userRepository.findByUsername(username).map {
            user -> user
        }.orElse(null)*/
    }

    override fun findByFullname(fullname: String): User? {
        return userRepository.findByFullname(fullname).map {
            user -> user
        }.orElse(null)
    }

    override fun findByStr(str: String): List<User> {
        return userRepository.findByStr(str)
    }
}