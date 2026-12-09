
package Clients;

import entity.Category;
import entity.Stocks;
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
public interface StockClient {

    @GET
    @Path("/getstocks")
    @Produces("application/json")
    @ClientHeaderParam(name = "Authorization", value = "{generateToken}")
    public Collection<Stocks> getStocks(
            @QueryParam("category") String category,
            @QueryParam("fromDate") String fromDate,
            @QueryParam("toDate") String toDate);

    @GET
    @Path("/getcategory")
    @Produces("application/json")
    @ClientHeaderParam(name = "Authorization", value = "{generateToken}")
    public Collection<Category> getAllCategory();

    default String generateToken() {
        Config config = ConfigProvider.getConfig();
        return "Bearer " + config.getValue("jwt-string", String.class);
    }
}
