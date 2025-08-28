package pe.com.demoquarkus.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import pe.com.demoquarkus.entity.Customer;

import java.util.List;

@ApplicationScoped
public class CustomerRepository implements PanacheRepository<Customer> {

    public List<Customer> getCustomers(){
        return listAll();
    }

    public Customer getCustomerById(Long id){
        return findById(id);
    }

    public Customer getCustomerByName(String name){
        //retirm asdasd
        return find("firstName", name).firstResult();
    }

    public Long countAllCustomers(){
        return count();
    }

    public void addCustomer(Customer customer){
        persist(customer);
    }
}
