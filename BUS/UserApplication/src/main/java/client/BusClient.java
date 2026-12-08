/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package client;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.HeaderParam;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.Produces;
import java.util.Collection;
import models.Busmaster;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;
import org.eclipse.microprofile.config.Config;
import org.eclipse.microprofile.config.ConfigProvider;

/**
 *
 * @author 123
 */

@RegisterRestClient(baseUri = "http://localhost:8085/BusApplication/rest/bus")
public interface BusClient {

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    Collection<Busmaster> getBuses(
            @HeaderParam("Authorization") String authorization,
            @QueryParam("source") String source,
            @QueryParam("destination") String destination
    );

    default String getToken() {

        Config config = ConfigProvider.getConfig();

        String token = config.getOptionalValue("jwt", String.class)
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .orElseThrow(() -> new IllegalStateException(
                        "JWT token missing in microprofile-config.properties"));

        if (token.startsWith("Bearer ")) {
            return token;
        }

        return "Bearer " + token;
    }
}
