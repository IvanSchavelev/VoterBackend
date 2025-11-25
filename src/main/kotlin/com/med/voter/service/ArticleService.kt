package com.med.voter.service

import com.med.voter.domain.Article

interface ArticleService {
    fun createArticle(article: Article)
    fun findAll(): Iterable<Article>
    fun findById(id: Long): Article?
    fun findByStr(str: String): List<Article>
}