package org.example.stockalertapi.controller;

import org.example.stockalertapi.response.NewsApiResponse;
import org.example.stockalertapi.service.NewsApiService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/live-news")
public class LiveNewsController {

    private final NewsApiService newsApiService;

    public LiveNewsController(NewsApiService newsApiService) {
        this.newsApiService = newsApiService;
    }

    // Fetch live news only
    @GetMapping("/{company}")
    public NewsApiResponse getLiveNews(@PathVariable String company) {
        return newsApiService.fetchNews(company);
    }

    // Fetch and save news into PostgreSQL
    @PostMapping("/save/{company}")
    public String saveNews(@PathVariable String company) {

        newsApiService.saveNews(company);

        return "News Saved Successfully";
    }
}