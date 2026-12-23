package vistula.edu.pl.CRUD_App;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.List;
import java.util.Optional;

@Service
public class PartnerClient {

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record PartnerProduct(Long id, String name, String description,
                                 BigDecimal price, Integer stock) {}

    private final RestClient client;

    public PartnerClient(@Value("${partner.api.url}") String url) {
        var factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(Duration.ofSeconds(3));
        factory.setReadTimeout(Duration.ofSeconds(5));
        client = RestClient.builder().requestFactory(factory).baseUrl(url).build();
    }

    public Optional<List<PartnerProduct>> fetch() {
        try {
            return Optional.ofNullable(client.get().uri("/api/products").retrieve()
                    .body(new ParameterizedTypeReference<List<PartnerProduct>>() {}));
        } catch (RestClientException e) {
            return Optional.empty();
        }
    }
}