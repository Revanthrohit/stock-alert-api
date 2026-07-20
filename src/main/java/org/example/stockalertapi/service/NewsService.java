package org.example.stockalertapi.service;

import org.example.stockalertapi.entity.News;
import org.example.stockalertapi.repository.NewsRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NewsService {

    private final NewsRepository newsRepository;

    public NewsService(NewsRepository newsRepository) {
        this.newsRepository = newsRepository;
    }

    public News saveNews(News news) {
        return newsRepository.save(news);
    }

    public List<News> getAllNews() {
        return newsRepository.findAll();
    }

    public News getNewsById(Long id) {
        return newsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("News not found"));
    }

    public News updateNews(Long id, News news) {

        News existingNews = newsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("News not found"));

        existingNews.setHoldingId(news.getHoldingId());
        existingNews.setHeadline(news.getHeadline());
        existingNews.setSummary(news.getSummary());
        existingNews.setSource(news.getSource());
        existingNews.setUrl(news.getUrl());
        existingNews.setSentiment(news.getSentiment());
        existingNews.setPublishedAt(news.getPublishedAt());

        return newsRepository.save(existingNews);
    }

    public void deleteNews(Long id) {

        News news = newsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("News not found"));

        newsRepository.delete(news);
    }
}