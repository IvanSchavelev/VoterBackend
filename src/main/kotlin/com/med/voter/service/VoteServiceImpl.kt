package com.med.voter.service

import com.med.voter.domain.Vote
import com.med.voter.repository.AnsRepository
import com.med.voter.repository.VoteRepository
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.time.LocalDateTime

@Service
class VoteServiceImpl : VoteService {

    @Autowired
    lateinit var voteRepository: VoteRepository

    @Autowired
    lateinit var ansRepository: AnsRepository

    @Transactional
    override fun save(vote: Vote) {
        val savedVote = voteRepository.save(vote)
        vote.ansList.forEach { ans ->
            ans.voteId = savedVote.id!!
        }
        ansRepository.saveAll(vote.ansList)
    }

    override fun delete(id: Long) {
        voteRepository.deleteById(id)
    }

    override fun deleteByQuestId(questId: Long) {
        voteRepository.deleteByQuestId(questId)
    }

    override fun findById(id: Long): Vote? {
        val res = voteRepository.findById(id)
        if (res.isPresent) {
            return res.get()
        }
        else return null
        /*return voteRepository.findById(id).map { vote -> vote }.orElse(null)*/
    }

    override fun findByUserId(userId: Long): List<Vote> {
        return voteRepository.findByUserId(userId)
    }

    override fun findByQuestId(questId: Long): List<Vote> {
        return voteRepository.findByQuestId(questId)
    }

    override fun findByUserIdAndQuestId(userId: Long, questId: Long): List<Vote> {
        return voteRepository.findByUserIdAndQuestId(userId, questId)
    }

    override fun findByTimeBetween(minTime: LocalDateTime, maxTime: LocalDateTime): List<Vote> {
        return voteRepository.findByTimeBetween(minTime, maxTime)
    }
}