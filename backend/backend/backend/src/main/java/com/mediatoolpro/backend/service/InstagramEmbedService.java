
package com.mediatoolpro.backend.service;

import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.util.UriComponentsBuilder;

@Service
public class InstagramEmbedService {

    private final RestClient restClient = RestClient.create();

    public Map getInstagramEmbed(String url) {

        String apiUrl = UriComponentsBuilder
                .fromUriString(
                    "https://graph.facebook.com/v27.0/instagram_oembed"
                )
                .queryParam("url", url)
                .queryParam("omitscript", true)
                .build()
                .encode()
                .toUriString();

        return restClient.get()
                .uri(apiUrl)
                .retrieve()
                .body(Map.class);
    }
}
