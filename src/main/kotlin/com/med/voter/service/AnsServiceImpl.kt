package com.med.voter.service

import com.med.voter.domain.Ans
import com.med.voter.domain.Vote
import com.med.voter.repository.AnsRepository
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.time.LocalDateTime

@Service
class AnsServiceImpl : AnsService {

    @Autowired
    lateinit var ansRepository: AnsRepository

    override fun save(ans: Ans) {
        ansRepository.save(ans)
    }

    override fun delete(id: Long) {
        ansRepository.deleteById(id)
    }

    override fun findById(id: Long): Ans? {
        val res = ansRepository.findById(id)
        if (res.isPresent) {
            return res.get()
        }
        else return null
    }

    override fun findByVoteId(voteId: Long): List<Ans> {
        return ansRepository.findByVoteId(voteId)
    }

    override fun findByQuestId(questId: Long): List<Ans> {
        return ansRepository.findByQuestId(questId)
    }

    override fun findByQuestIdAndTimeBetween(questId: Long, minTime: LocalDateTime, maxTime: LocalDateTime): List<Ans> {
        return ansRepository.findByQuestIdAndTimeBetween(questId, minTime, maxTime)
    }
}