package hr.algebra.jelsanili;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ParkJson {

    public static List<Park> dohvatiParkove() throws IOException, InterruptedException {
        URI adresa = URI.create("https://roamschoolfamily.com/data/parks.json");

        try (HttpClient klijent = HttpClient.newHttpClient()) {
            HttpRequest zahtjev = HttpRequest.newBuilder(adresa).GET().build();
            HttpResponse<String> odgovor =
                    klijent.send(zahtjev, HttpResponse.BodyHandlers.ofString());

            if (odgovor.statusCode() != 200) {
                throw new IOException("Dohvat parkova nije uspio. HTTP status: "
                        + odgovor.statusCode());
            }

            ObjectMapper mapper = new ObjectMapper();
            JsonNode dokument = mapper.readTree(odgovor.body());

            List<Park> parkovi = new ArrayList<>();

            for (JsonNode zapis : dokument.get("parks")) {
                String naziv = zapis.get("name").asText();
                double povrsinaKm2 = zapis.get("areaAcres").asDouble() * 0.0040468564224;
                int godina = LocalDate.parse(zapis.get("established").asText()).getYear();

                parkovi.add(new Park(naziv, povrsinaKm2, godina));
            }

            return parkovi;
        }
    }
}