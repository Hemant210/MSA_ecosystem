package Clients;

import Enitiy.Busmaster;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import java.util.Collection;
import org.eclipse.microprofile.config.Config;
import org.eclipse.microprofile.config.ConfigProvider;
import org.eclipse.microprofile.rest.client.annotation.ClientHeaderParam;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

@RegisterRestClient(configKey = "myclient")
public interface ExampleClient {

    @GET
    @Produces("application/json")
    @ClientHeaderParam(name = "Authorization", value = "{generateToken}")
    public Collection<Busmaster> getBus(
            @QueryParam("source") String source,
            @QueryParam("destination") String destination);

    @GET
    @Path("/getall")
    @Produces("application/json")
    @ClientHeaderParam(name = "Authorization", value = "{generateToken}")
    public Collection<Busmaster> getAllBus();

    default String generateToken() {
        Config config = ConfigProvider.getConfig();
        String token = "Bearer " + config.getValue("jwt-string", String.class);
        return token;
    }
}