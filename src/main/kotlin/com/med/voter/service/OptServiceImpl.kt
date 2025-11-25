package com.med.voter.service

import com.med.voter.domain.Opt
import com.med.voter.dto.OptStat
import com.med.voter.repository.OptRepository
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.time.LocalDateTime

@Service
class OptServiceImpl : OptService {

    @Autowired
    lateinit var optRepository: OptRepository

    override fun save(opt: Opt) {
        optRepository.save(opt)
    }

    override fun delete(id: Long) {
        optRepository.deleteById(id)
    }

    @Transactional
    override fun deleteByQuestId(questId: Long) {
        optRepository.deleteByQuestId(questId)
    }

    /*override fun findAll(): Iterable<Opt> {
        return optRepository.findAll()
    }*/

    override fun findById(id: Long): Opt? {
        val res = optRepository.findById(id)
        if (res.isPresent) {
            return res.get()
        }
        else return null
        /*return optRepository.findById(id).map { opt -> opt }.orElse(null)*/
    }

    override fun findByQuestId(questId: Long): List<Opt> {
        return optRepository.findByQuestId(questId)
    }

    override fun getOptStatistics(questId: Long, minTime: LocalDateTime?, maxTime: LocalDateTime?): List<OptStat> {
        return optRepository.getOptStatistics(questId, minTime, maxTime)
    }
}