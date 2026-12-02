package uk.ac.westminster.products_api;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/Customers")
public class CustomerController {


    Address address = new Address("Kirimandala Mawatha","Nawala","0067");


    @GetMapping("/{id}")
    public Customer getByID(@PathVariable long id){

        return new Customer(id,"Jainth","jainthofficial@gmail.com",address);

    }


}
