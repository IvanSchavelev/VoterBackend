package com.med.voter.repository

import com.med.voter.domain.Article
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.CrudRepository
import org.springframework.data.repository.query.Param
import org.springframework.stereotype.Repository

@Repository
interface ArticleRepository: CrudRepository<Article, Long> {
    @Query("SELECT a.art_id id, a.art_date, a.art_header, a.art_text FROM article a WHERE upper(a.art_header) like upper(concat('%',:str,'%')) or upper(a.art_text) like upper(concat('%',:str,'%'))", nativeQuery = true)
    fun findByStr(@Param("str")str: String): List<Article>
}