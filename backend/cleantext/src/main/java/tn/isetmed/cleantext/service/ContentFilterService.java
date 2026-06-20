package tn.isetmed.cleantext.service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import tn.isetmed.cleantext.dto.ToxicRequest;
import tn.isetmed.cleantext.dto.ToxicResponse;

@Service
@RequiredArgsConstructor
public class ContentFilterService {

    private final RestTemplate restTemplate;

    // URL de l'API IA (FastAPI)
    @Value("${ai.toxic.url:http://localhost:5001/predict}")
    private String toxicApiUrl;

    public FilterResult filter(String text) {
        if (text == null || text.isBlank()) {
            return new FilterResult(text, true, null);
        }

        try {
            // 1) Appel à l'API Python
            ToxicRequest req = new ToxicRequest(text);
            ToxicResponse resp = restTemplate.postForObject(
                    toxicApiUrl,
                    req,
                    ToxicResponse.class
            );

            if (resp == null) {
                // IA n'a rien répondu → on ne bloque pas le message
                return new FilterResult(text, true, "IA_NO_RESPONSE");
            }

            // 2) Si l'IA dit que c'est clean → on laisse passer
            if (resp.isClean()) {
                return new FilterResult(text, true, null);
            }

            // 3) Si toxique → on masque + on met une raison
            // ici je mets tout en "***" pour bien montrer à la soutenance
            String cleaned = "*** Message modéré par l'IA ***";

            String reason = String.format(
                    "IA_TOXIC(%.2f)",
                    resp.getProbabilityToxic()
            );

            return new FilterResult(cleaned, false, reason);

        } catch (Exception ex) {
            ex.printStackTrace();
            // Si l'IA est down → fallback: on laisse passer (ou tu peux décider de bloquer)
            return new FilterResult(text, true, "IA_ERROR");
        }
    }

    public record FilterResult(String cleanText, boolean clean, String reason) {}
}
