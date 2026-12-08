
package Service;

import EJB.BusBeanLocal;
import entity.Busmaster;
import jakarta.annotation.security.RolesAllowed;
import jakarta.ejb.EJB;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.BadRequestException;
import java.util.Collection;

@Path("bus")
public class BusService {

    @EJB
    private BusBeanLocal busBean;

    @GET
    @RolesAllowed("TRAVELLER")
    public Collection<Busmaster> getBuses(
            @QueryParam("source") String source,
            @QueryParam("destination") String destination) {

        if (source == null || source.isBlank()
                || destination == null || destination.isBlank()) {
            throw new BadRequestException(
                    "Source and destination are required");
        }

        return busBean.getBuses(
                source.trim(),
                destination.trim());
    }
}
