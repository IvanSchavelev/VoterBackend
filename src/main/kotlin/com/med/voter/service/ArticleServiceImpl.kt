package com.med.voter.service

import com.med.voter.domain.Article
import com.med.voter.repository.ArticleRepository
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.stereotype.Service

@Service
class ArticleServiceImpl(@Autowired val articleRepository: ArticleRepository): ArticleService {
    override fun createArticle(article: Article) {
        if (article.id == null)
            articleRepository.save(article)
        else throw Exception("Нельзя вставлять запись с явно указанным значением автоинкрементного ключа")
    }

    override fun findAll(): Iterable<Article> {
        return articleRepository.findAll()
    }

    override fun findById(id: Long): Article? {
        return articleRepository.findById(id).map {
            article -> article
        }.orElse(null)
    }

    override fun findByStr(str: String): List<Article> {
        return articleRepository.findByStr(str)
    }

}
