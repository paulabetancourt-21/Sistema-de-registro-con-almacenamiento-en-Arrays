package co.edu.uptc.interfaces;

import java.util.List;
import co.edu.uptc.exceptions.Result;
import co.edu.uptc.pojo.Person;
import co.edu.uptc.pojo.Product;

public interface PresenterInterface {
    void setView(ViewInterface view); 
    void setModel(ModelInterface model); 
    Result<Person> add(Person person); 
    List<Person> getAll(); 
    void remove(int pos); 
    Person searchPerson(String documentType, String numberDocument); 
    int searchIndexPerson(String documentType, String numberDocument); 
    Result<Product> addProduct(Product product); 
    List<Product> getAllProduct(); 
    void removeProduct(int pos); 
    Product searchProduct(String code); 
    int searchProductIndex(String code); 
}
