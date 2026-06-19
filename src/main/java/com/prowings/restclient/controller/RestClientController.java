package com.prowings.restclient.controller;

import com.prowings.restclient.model.Post;
import com.prowings.restclient.service.RestClientService;
import lombok.Getter;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/posts/")
public class RestClientController {

    private final RestClientService restClientService;
    public RestClientController(RestClientService restClientService){
        this.restClientService = restClientService;
    }

    @GetMapping("/{id}")
    public Post getProduct(@PathVariable Long id){
        return restClientService.getPostById(id);
    }
}
