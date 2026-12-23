package vistula.edu.pl.CRUD_App;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import org.jetbrains.kotlin.com.intellij.openapi.components.Service;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

import java.time.Duration;
import java.util.List;
import java.util.Optional;

@Service
public class PartnerClient {
    @JsonIgnoreProperties(ignoreUnknown = true)
    public record PartnerCustomer(Long id, String firstName, String lastName, String sex) {}

    private final RestClient client;

    public PartnerClient(@Value("${partner.api.url}") String url) {
        var factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(Duration.ofSeconds(3));
        factory.setReadTimeout(Duration.ofSeconds(5));
        client = RestClient.builder().requestFactory(factory).baseUrl(url).build();
    }

    public Optional<List<PartnerCustomer>> fetch() {
        try {
            return Optional.ofNullable(client.get().uri("/api/customers").retrieve()
                    .body(new ParameterizedTypeReference<List<PartnerCustomer>>() {}));
        } catch (RestClientException e) {
            return Optional.empty();
        }
    }
}