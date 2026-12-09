package busapplication.service;

import Enitiy.Busmaster;
import Models.DataBean;
import jakarta.annotation.security.RolesAllowed;
import jakarta.data.repository.Query;
import jakarta.ejb.EJB;
import jakarta.persistence.PersistenceUnit;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.Response;
import java.util.Collection;

@Path("/example")
public class ExampleService {

    @EJB
    DataBean db;

    @GET // ye method lagana h konsa role allowed h paper me jo diya hoga vo ruk likne dethik h haok
    @Produces("Application/json")
    @RolesAllowed("TRAVELLER")
    public Collection<Busmaster> getBus(@QueryParam("source") String source, @QueryParam("destination") String destination) {
        return db.getBus(source, destination);
    }

    @GET
    @Path("/getall")
    @Produces
    @RolesAllowed("TRAVELLER")
    public Collection<Busmaster> getAllBus() {
        return db.getAllBus();
    }

}
