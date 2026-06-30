package app;


public class Product {
    private String id , name ;
    private double price;
    

public Product (String name , String id , double price){
    this.id = id;
    this.name = name ;
    this.price =price;
}
@Override
public String toString(){
    return "\n"+ "\n naem of the product :" + name +"\n id of the product : "+ id + "\n price of the product: " +price +"\n"+"\n";
}
    
public void setName(String name ){
    this.name = name;
}
public String getName(){
    return name;
}
public void setPrice(double price){
    this.price = price ;
}
public double getPrice(){
    return price;
}
public void setId(String id ){
    this.id = id;
}
public String getId(){
    return id;
}
    
    
}