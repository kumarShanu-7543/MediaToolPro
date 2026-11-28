
package com.mediatoolpro.backend.dto;

import jakarta.validation.constraints.NotBlank;
import org.hibernate.validator.constraints.URL;

public class UrlRequest {

    @NotBlank(message = "URL is required")
    @URL(
        regexp = "^(https?)://.*$",
        message = "Please enter a valid HTTP or HTTPS URL"
    )
    private String url;

    // Getter Method
    public String getUrl() {
        return url;
    }

    // Setter Method
    public void setUrl(String url) {
        this.url = url;
    }
}
