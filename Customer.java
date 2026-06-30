package app;

public class Customer {    
    private String name , id , address , mobileNumber , email ;    
   
    
    public Customer (String name , String id , String address , String mobileNumber , String email){
    this.name = name ;    
    this.id = id ;
    this.address = address;    
    this.mobileNumber = mobileNumber;
    this.email = email;    
}        
 
    @Override
public String toString (){
    return "\n"+"\n the name of the customer : "+name+"\n the address of the customer : "+address+"\n id of the customer : "
            +id+"\n the mobileNumber of the customer : "+mobileNumber+"\n the email of the customer: "+email+"\n"+"\n";
    
}   
    
public void setId (String id){
    this.id = id ;
}    
public String getId (){
    return id;
}
public void setName(String name ){
    this.name = name ;
}
public String getName(){
    return name;
}public void setaddress(String address ){
    this.address = address;
}
public String getAddress(){ 
    return address;
}
public void setMobileNumber(String mobileNumber){
    this.mobileNumber = mobileNumber;
}
public String getMobileNumber(){
    return mobileNumber;
}
public void setEmail(){
    this.email = email ;
}
public String getEmail(){
    return email;}

}