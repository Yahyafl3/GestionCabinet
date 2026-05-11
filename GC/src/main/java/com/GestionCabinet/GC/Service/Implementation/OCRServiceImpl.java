package com.GestionCabinet.GC.Service.Implementation;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

import com.GestionCabinet.GC.Repository.PatientRepository;
import com.GestionCabinet.GC.Repository.ScancinRepository;
import com.GestionCabinet.GC.Service.Traitement.OCRService;
import com.GestionCabinet.GC.entities.Patient;
import com.GestionCabinet.GC.entities.ScanCIN;
import com.GestionCabinet.GC.exception.ResourceNotFoundException;

import java.util.Base64;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class OCRServiceImpl implements OCRService {

    private final ScancinRepository scancinRepository;
    private final PatientRepository patientRepository;

    @Value("${groq.api.key}")
    private String apiKey;

    private final RestTemplate restTemplate = new RestTemplate();
    private final ObjectMapper objectMapper = new ObjectMapper();

    private static final String GROQ_URL = "https://api.groq.com/openai/v1/chat/completions";
    private static final String MODEL = "meta-llama/llama-4-scout-17b-16e-instruct";

    private static final String PROMPT = """
        Tu es un expert en lecture de cartes d'identité marocaines (CNIE).
        Extrais EXACTEMENT ces informations de la carte visible dans l'image :
        - NOM (nom de famille en majuscules, côté latin)
        - PRENOM (prénom(s) en majuscules, côté latin)
        - CIN (numéro commençant par une lettre, ex: K01234567, BE123456)
        - DATE_NAISSANCE (format JJ/MM/AAAA)

        Réponds UNIQUEMENT en JSON valide, sans texte avant ou après :
        {
          "nom": "...",
          "prenom": "...",
          "cin": "...",
          "dateNaissance": "JJ/MM/AAAA"
        }
        Si une information est illisible, mets une chaîne vide "".
        """;

    @Override
    public Map<String, String> extractFromCIN(MultipartFile file) throws Exception {
        // 1. Convertir image en Base64
        String base64Image = Base64.getEncoder().encodeToString(file.getBytes());
        String mediaType = file.getContentType() != null ? file.getContentType() : "image/jpeg";
        String imageUrl = "data:" + mediaType + ";base64," + base64Image;

        // 2. Corps de la requête (format OpenAI compatible)
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("model", MODEL);
        requestBody.put("max_tokens", 300);
        requestBody.put("messages", List.of(
                Map.of("role", "user", "content", List.of(
                        Map.of(
                                "type", "image_url",
                                "image_url", Map.of("url", imageUrl)
                        ),
                        Map.of("type", "text", "text", PROMPT)
                ))
        ));

        // 3. Headers Groq
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", "Bearer " + apiKey);

        // 4. Appel API
        HttpEntity<Map<String, Object>> request = new HttpEntity<>(requestBody, headers);
        ResponseEntity<String> response = restTemplate.postForEntity(
                GROQ_URL, request, String.class
        );

        // 5. Parser réponse (format OpenAI)
        JsonNode root = objectMapper.readTree(response.getBody());
        String text = root.path("choices").get(0)
                .path("message").path("content").asText().trim();

        // 6. Nettoyer si Claude/Groq ajoute des backticks markdown
        text = text.replaceAll("```json", "").replaceAll("```", "").trim();

        // 7. Parser le JSON CIN
        JsonNode result = objectMapper.readTree(text);

        Map<String, String> extracted = new HashMap<>();
        extracted.put("nom",           result.path("nom").asText(""));
        extracted.put("prenom",        result.path("prenom").asText(""));
        extracted.put("cin",           result.path("cin").asText(""));
        extracted.put("dateNaissance", result.path("dateNaissance").asText(""));
        return extracted;
    }

    @Override
    public String extractTextFromImage(MultipartFile file) {
        try {
            Map<String, String> data = extractFromCIN(file);
            return String.format("NOM: %s\nPRENOM: %s\nCIN: %s\nDATE: %s",
                    data.get("nom"), data.get("prenom"),
                    data.get("cin"), data.get("dateNaissance"));
        } catch (Exception e) {
            return "[Erreur extraction CIN] " + e.getMessage();
        }
    }

    @Override
    public String extractText(MultipartFile file) {
        return extractTextFromImage(file);
    }

    @Override
    public ScanCIN saveScanCIN(MultipartFile file, Long patientId) {
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Patient non trouvé : " + patientId));

        String texteExtrait = extractTextFromImage(file);

        ScanCIN scan = new ScanCIN();
        scan.setImage(file.getOriginalFilename());
        scan.setTexteExtrait(texteExtrait);
        scan.setPatient(patient);

        return scancinRepository.save(scan);
    }

    @Override
    public ScanCIN getScanByPatient(Long patientId) {
        return scancinRepository.findByPatientId(patientId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Aucun scan CIN trouvé pour le patient : " + patientId));
    }
}