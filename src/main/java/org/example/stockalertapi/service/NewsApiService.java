package org.example.stockalertapi.service;

import org.example.stockalertapi.entity.News;
import org.example.stockalertapi.repository.NewsRepository;
import org.example.stockalertapi.response.Article;
import org.example.stockalertapi.response.NewsApiResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;

@Service
public class NewsApiService {

    private final RestTemplate restTemplate;
    private final NewsRepository newsRepository;

    @Value("${news.api.key}")
    private String apiKey;

    @Value("${news.api.url}")
    private String apiUrl;

    public NewsApiService(RestTemplate restTemplate,
                          NewsRepository newsRepository) {
        this.restTemplate = restTemplate;
        this.newsRepository = newsRepository;
    }

    public NewsApiResponse fetchNews(String company) {

        String url = apiUrl
                + "?q=" + company
                + "&sortBy=publishedAt"
                + "&language=en"
                + "&apiKey=" + apiKey;

        return restTemplate.getForObject(url, NewsApiResponse.class);
    }

    public void saveNews(String company) {

        NewsApiResponse response = fetchNews(company);

        if (response == null || response.getArticles() == null) {
            return;
        }

        for (Article article : response.getArticles()) {

            if (article.getUrl() == null) {
                continue;
            }

            if (newsRepository.findByUrl(article.getUrl()).isPresent()) {
                continue;
            }

            News news = new News();

            news.setHoldingId(null);
            news.setHeadline(article.getTitle());
            news.setSummary(article.getDescription());
            news.setSource("NewsAPI");
            news.setUrl(article.getUrl());
            news.setSentiment("Unknown");
            news.setPublishedAt(LocalDateTime.now());

            newsRepository.save(news);
        }
    }
}