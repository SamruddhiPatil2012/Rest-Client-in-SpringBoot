package com.prowings.restclient.service;

import com.prowings.restclient.model.Post;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;


@Service
@Slf4j
public class RestClientService {

    private RestClient restClient;

    public RestClientService(RestClient restClient) {
        this.restClient = restClient;
    }

    public Post getPostById(Long id){
        return restClient
                .get()
                .uri("https://dummyjson.com/posts/{id}", id)
                .retrieve()
                .body(Post.class);
    }
}
