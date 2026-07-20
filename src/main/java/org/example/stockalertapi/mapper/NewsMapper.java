package org.example.stockalertapi.mapper;

import org.example.stockalertapi.dto.NewsDTO;
import org.example.stockalertapi.entity.News;

public class NewsMapper {

    public static News toEntity(NewsDTO dto) {
        News news = new News();
        news.setHoldingId(dto.getHoldingId());
        news.setHeadline(dto.getHeadline());
        news.setSummary(dto.getSummary());
        news.setSource(dto.getSource());
        news.setUrl(dto.getUrl());
        news.setSentiment(dto.getSentiment());
        news.setPublishedAt(dto.getPublishedAt());
        return news;
    }

    public static NewsDTO toDTO(News news) {
        NewsDTO dto = new NewsDTO();
        dto.setHoldingId(news.getHoldingId());
        dto.setHeadline(news.getHeadline());
        dto.setSummary(news.getSummary());
        dto.setSource(news.getSource());
        dto.setUrl(news.getUrl());
        dto.setSentiment(news.getSentiment());
        dto.setPublishedAt(news.getPublishedAt());
        return dto;
    }
}