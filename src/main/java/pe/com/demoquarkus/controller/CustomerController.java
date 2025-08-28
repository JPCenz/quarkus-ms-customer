package pe.com.demoquarkus.controller;


import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.jboss.logging.Logger;
import pe.com.demoquarkus.entity.Customer;
import pe.com.demoquarkus.repository.CustomerRepository;

import java.net.URI;
import java.util.List;

@Path("/api/customers")
public class CustomerController {

    @Inject
    Logger logger;

    @Inject
    CustomerRepository repository;

    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Transactional
    public Response addCustomer(Customer customer) {
        repository.persist(customer);
        return Response.created(URI.create("/api/customer/" + customer.id)).build();

    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Customer> getCustomers() {
        //Crea un log
        //
        logger.info("Metodo getCustomers");
        return repository.getCustomers();
    }

    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Customer getCustomer(@PathParam("id") long id) {
        logger.info("Metodo getCustomer");
        return repository.getCustomerById(id);
    }

    @GET
    @Path("/search/{name}")
    @Produces(MediaType.APPLICATION_JSON)
    public Customer getCustomerByName(@PathParam("name") String name) {
        logger.info("Metodo getCustomerByName");
        return repository.getCustomerByName(name);
    }

    @GET
    @Path("/count")
    @Produces(MediaType.TEXT_PLAIN)
    public long countAllCustomer() {
        logger.info("Metodo countAllCustomer");
        return repository.countAllCustomers();
    }

    @PUT
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    @Transactional
    public Customer updateCustomer(@PathParam("id") long id, Customer customer) {
        Customer entity = Customer.findById(id);
        if(entity == null) {
            throw new NotFoundException();
        }

        int age = customer.age>0?customer.age:entity.age;
        String firstName = customer.firstName.isEmpty()? entity.firstName:
                customer.firstName;
        entity.firstName=firstName;
        entity.age=age;

        Customer.persist(entity);
        return entity;
    }

    @DELETE
    @Path("/{id}")
    @Transactional
    public void deleteCustomer(@PathParam("id") Long id) {
        Customer entity = Customer.findById(id);
        if(entity == null) {
            throw new NotFoundException();
        }
        Customer.deleteById(entity.id);
    }

}
