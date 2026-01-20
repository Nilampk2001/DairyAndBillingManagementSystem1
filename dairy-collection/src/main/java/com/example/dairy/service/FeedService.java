package com.example.dairy.service;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import com.example.dairy.model.Feed;
import com.example.dairy.repo.FeedRepository;

import java.util.List;

@Service
public class FeedService {

    @Autowired
    private FeedRepository repository;

    public void saveFeed(Feed feed) {
        repository.save(feed);
    }

    public List<Feed> getAllFeeds() {
        return repository.findAll();
    }

    public Feed getFeedById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public void deleteFeed(Long id) {
        repository.deleteById(id);
    }
}
