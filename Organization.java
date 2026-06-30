package app;

public class  Organization {
private String name , address , id;
private Product[] products;
private Customer[] customers;


public  Organization (String name , String address , String id , Product[] prodcuts , Customer[]  customers  ){
this.name = name ;
this.address = address;
this.id = id;
this.products = prodcuts;
this.customers = customers;
}

@Override
public String toString (){
   String information= "\n name of the organization : "+ name 
            + "\n address of the organization : " + address
            +  "\n id of the organization : "+ id 
            +"\n"+ "\n total product of the organization : \n"  ;
   for (int i=0 ; i<products.length ; i++){
       information+=products[i].toString();
       information+="\n";
   }
   information += "\n total customers of the organization : ";
   
   for (int i=0 ; i<customers.length ; i++){
       information+=customers[i].toString();
       information+="\n";
   }
   
   return information;
}
// seters and geters 
public void setProducts(Product[] products){
    this.products = products; 
}
public Product[] getProducts(){    
    return products;
}
public void setCustomes(Customer[] customors){
    this.customers = customers;
}
public Customer[] getCustomers(){    
    return customers ;
}
public void setName(String name ){    
    this.name = name;
}
public String getName(){
    return name;
}
public void setAddress(String address){  
    this.address = address;
}
public String getAddress(){
    return address;
}
public void setId(String id ){   
    this.id = id;
}
public String getId(){
    return id;
}
}