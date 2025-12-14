package br.com.hazforge.controller;

import br.com.hazforge.dto.CustomerDTO;
import br.com.hazforge.service.CustomerService;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

@Path("/api/customers")
public class CustomerController {

    @Inject
    private CustomerService service;


    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<CustomerDTO> findAll() {
        return service.findAll();
    }

    @POST
    @Transactional
    public Response create(CustomerDTO dto) {
        try {
            service.create(dto);
            return Response.ok().build();
        } catch (Exception e) {
            e.printStackTrace();
            return Response.serverError().build();
        }
    }

    @PUT
    @Path("/{id}")
    @Transactional
    public Response update(
            @PathParam("id") Long id,
            CustomerDTO dto
    ) {

        try {
            service.update(id, dto);
            return Response.accepted().build();
        } catch (Exception e) {
            e.printStackTrace();
            return Response.serverError().build();
        }

    }

    @DELETE
    @Path("/{id}")
    @Transactional
    public Response delete(@PathParam("id") Long id) {
        try {
            service.delete(id);
            return Response.accepted().build();
        }catch (Exception e) {
            e.printStackTrace();
            return Response.serverError().build();
        }
    }

}
