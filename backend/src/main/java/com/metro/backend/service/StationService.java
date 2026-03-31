package com.metro.backend.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.metro.backend.exception.BadRequestException;
import jakarta.annotation.PostConstruct;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

@Service
public class StationService {

    private final Map<String, Integer> stationPrices = new HashMap<>();

    @PostConstruct
    public void loadStations() {
        ObjectMapper mapper = new ObjectMapper();
        ClassPathResource resource = new ClassPathResource("stations.json");

        try (InputStream inputStream = resource.getInputStream()) {
            JsonNode root = mapper.readTree(inputStream);
            JsonNode stationsNode = root.get("stations");
            if (stationsNode == null || !stationsNode.isObject()) {
                throw new BadRequestException("Invalid stations.json format");
            }

            stationsNode.fields().forEachRemaining(entry -> {
                String stationName = entry.getKey().trim().toUpperCase();
                JsonNode stationData = entry.getValue();
                int price = stationData.get("price").asInt();
                stationPrices.put(stationName, price);
            });
        } catch (IOException ex) {
            throw new BadRequestException("Unable to load stations.json");
        }
    }

    public int calculateFare(String sourceStation, String destinationStation) {
        String source = normalize(sourceStation);
        String destination = normalize(destinationStation);

        validateStation(source);
        validateStation(destination);

        if (source.equals(destination)) {
            throw new BadRequestException("Source and destination cannot be same");
        }

        return Math.abs(stationPrices.get(destination) - stationPrices.get(source));
    }

    private void validateStation(String station) {
        if (!stationPrices.containsKey(station)) {
            throw new BadRequestException("Invalid station: " + station);
        }
    }

    public String normalize(String station) {
        if (station == null || station.isBlank()) {
            throw new BadRequestException("Station name is required");
        }
        return station.trim().toUpperCase();
    }
}
