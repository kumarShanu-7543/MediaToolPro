
package com.mediatoolpro.backend.service;

import org.springframework.stereotype.Service;

import java.net.URI;
import java.util.Map;

@Service
public class InstagramUrlService {
	
	

    public Map<String, Object> detectUrlType(String url) {

        try {
            URI uri = URI.create(url.trim());

            String host = uri.getHost();

            if (host == null ||
                !(host.equalsIgnoreCase("instagram.com") ||
                  host.equalsIgnoreCase("www.instagram.com"))) {

                return Map.of(
                    "valid", false,
                    "message", "Invalid Instagram URL"
                );
            }

            String path = uri.getPath();

            if (path == null) {
                path = "";
            }

            String type;

            if (path.startsWith("/p/")) {
                type = "POST";

            } else if (path.startsWith("/reel/")) {
                type = "REEL";

            } else if (path.startsWith("/stories/")) {
                type = "STORY";

            } else if (path.equals("/") || path.isEmpty()) {
                type = "UNKNOWN";

            } else {
                type = "PROFILE";
            }

            return Map.of(
                "valid", true,
                "platform", "INSTAGRAM",
                "type", type,
                "url", url
            );

        } catch (Exception e) {

            return Map.of(
                "valid", false,
                "message", "Invalid URL format"
            );
        }
    }
}
