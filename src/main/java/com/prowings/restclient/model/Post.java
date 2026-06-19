package com.prowings.restclient.model;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;
@JsonIgnoreProperties(ignoreUnknown = true)
    public record Post (
            Long id,
            String title,
            String body
           // List<String> tags,
            //Reactions reactions
            //Integer views,
           // Integer userId
    ){
    }
