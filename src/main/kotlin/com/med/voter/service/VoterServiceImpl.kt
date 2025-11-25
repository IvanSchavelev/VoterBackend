package com.med.voter.service

import com.med.voter.domain.Voter
import com.med.voter.repository.VoterRepository
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.stereotype.Service

@Service
class VoterServiceImpl(@Autowired val voterRepository: VoterRepository) : VoterService {

    /*override fun create(voter: Voter) {
        if (voter.id == null)
            voterRepository.save(voter)
        else throw Exception("Нельзя вставлять запись с явно указанным значением автоинкрементного ключа")
    }

    override fun update(voter: Voter) {
        if (voter.id != null)
            if (voterRepository.existsById(voter.id!!))
                voterRepository.save(voter)
            else throw Exception("Запись с таким id не существует")
        else throw Exception("Нельзя изменять запись без указания значения ключа")
    }*/

    override fun save(voter: Voter) {
        voterRepository.save(voter)
    }

    override fun delete(id: Long) {
        voterRepository.deleteById(id)
    }

    override fun findAll(): Iterable<Voter> {
        return voterRepository.findAll()
    }

    override fun findById(id: Long): Voter? {
        val res = voterRepository.findById(id)
        if (res.isPresent) {
            return res.get()
        }
        else return null
        /*return voterRepository.findById(id).map { voter -> voter }.orElse(null)*/
    }

    override fun findByUserId(userId: Long): List<Voter> {
        return voterRepository.findByUserId(userId)
    }
}
