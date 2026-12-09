package com.mycompany.stockapplication.service;

import Models.DataBean;
import entity.Category;
import entity.Stocks;
import jakarta.annotation.security.RolesAllowed;
import jakarta.ejb.EJB;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import java.sql.Date;
import java.util.Collection;

@Path("/example")
public class ExampleService {

    @EJB
    DataBean db;

    @GET
    @Path("/getstocks")
    @Produces("application/json")
    @RolesAllowed("STOCKUSER")
    public Collection<Stocks> getStocks(
            @QueryParam("category") String category,
            @QueryParam("fromDate") String fromDate,
            @QueryParam("toDate") String toDate) {

        return db.getStocks(
                category,
                Date.valueOf(fromDate),
                Date.valueOf(toDate)
        );
    }

    @GET
    @Path("/getcategory")
    @Produces("application/json")
    @RolesAllowed("STOCKUSER")
    public Collection<Category> getAllCategory() {
        return db.getAllCategory();
    }
}
