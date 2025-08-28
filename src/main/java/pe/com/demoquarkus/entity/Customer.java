package pe.com.demoquarkus.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Customer extends PanacheEntity {

    public Long id;
    public String firstName;
    public String lastName;
    public int age;
    public String type;

    public static Customer findByName(String name){
        return find("firstName", name).firstResult();
    }

}
