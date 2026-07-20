package org.example.stockalertapi.controller;

import jakarta.validation.Valid;
import org.example.stockalertapi.dto.NewsDTO;
import org.example.stockalertapi.entity.News;
import org.example.stockalertapi.mapper.NewsMapper;
import org.example.stockalertapi.service.NewsService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/news")
public class NewsController {

    private final NewsService newsService;

    public NewsController(NewsService newsService) {
        this.newsService = newsService;
    }

    @PostMapping
    public News saveNews(@Valid @RequestBody NewsDTO newsDTO) {

        News news = NewsMapper.toEntity(newsDTO);

        return newsService.saveNews(news);
    }

    @GetMapping
    public List<News> getAllNews() {
        return newsService.getAllNews();
    }

    @GetMapping("/{id}")
    public News getNewsById(@PathVariable Long id) {
        return newsService.getNewsById(id);
    }

    @PutMapping("/{id}")
    public News updateNews(@PathVariable Long id,
                           @RequestBody News news) {

        return newsService.updateNews(id, news);
    }

    @DeleteMapping("/{id}")
    public String deleteNews(@PathVariable Long id) {

        newsService.deleteNews(id);

        return "News Deleted Successfully";
    }
}