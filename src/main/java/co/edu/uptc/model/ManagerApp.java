package co.edu.uptc.model;

import java.util.ArrayList;
import java.util.List;
import co.edu.uptc.exceptions.Result;
import co.edu.uptc.exceptions.ValidatePeople;
import co.edu.uptc.exceptions.ValidateProduct;
import co.edu.uptc.interfaces.ModelInterface;
import co.edu.uptc.pojo.Person;
import co.edu.uptc.pojo.Product;

public class ManagerApp implements ModelInterface{
    private List<Person> listPeople = new ArrayList<>(); 
    private List<Product> listProducts = new ArrayList<>(); 
    private static ManagerApp instance;
    
    private ManagerApp() {
    }

    public static ManagerApp getInstance(){
        if (instance == null) {
            instance = new ManagerApp();
        }
        return instance;
    } 
    
    @Override
    public Result<Person> add(Person person){ 
        ValidatePeople validator = new ValidatePeople();
        Result<Person> result = validator.validate(person);
        if (result.isSuccess()) {
            listPeople.add(person); 
        }
        return result;
    }

    @Override
    public List<Person> getAll(){
        return listPeople; 
    } 

    @Override
    public void remove(int pos){
        listPeople.remove(pos); 
    }

    @Override
    public Person searchPerson(String documentType, String numberDocument){ 
        for (int i = 0; i < listPeople.size(); i++) {
            if (listPeople.get(i).getDocumentType().equals(documentType) && listPeople.get(i).getNumberDocument().equals(numberDocument)) {
                return listPeople.get(i);
            }
        }
        return null;
    }

    @Override
    public int searchIndexPerson(String documentType, String numberDocument){ 
        int indexPerson = -1; 
        for (int i = 0; i < listPeople.size(); i++) {
            if (listPeople.get(i).getDocumentType().equals(documentType) && listPeople.get(i).getNumberDocument().equals(numberDocument)) {
                indexPerson =  i; 
            }
        }
        return indexPerson; 
    }


    public Result<Product> addProduct(Product product){ 
        ValidateProduct validator = new ValidateProduct();
        Result<Product> result = validator.validate(product);
        if (result.isSuccess()) {
            listProducts.add(product); 
        }
        return result;
    }

    public List<Product> getAllProduct(){
        return listProducts; 
    } 

    public void removeProduct(int pos){
        listProducts.remove(pos); 
    }

    public Product searchProduct(String code){ 
        for (int i = 0; i < listProducts.size(); i++) {
            if (listProducts.get(i).getCode().equals(code)) {
                return listProducts.get(i);
            }
        }
        return null;
    }

    public int searchProductIndex(String code){
        int indexProduct = -1;  
        for (int i = 0; i < listProducts.size(); i++) {
            if (listProducts.get(i).getCode().equals(code)) {
                return indexProduct = i; 
            }
        }
        return indexProduct;
    }

}
