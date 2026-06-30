
/*
mayar alhassani
id 446002675
alanoud alharbi
id 446002576
group 9

*/



package app;
import java.util.Scanner;

public class App {

   
    public static void main(String[] args) {
       Scanner n = new Scanner (System.in);
       
       
       System.out.println("please enter the name of the first customer");
       String name = n.nextLine();
       System.out.println("please enter the id of the first customer ");
       String id = n.next();
       System.out.println("please enter the address of the first customer");
       String address = n.next();
       System.out.println("please enter the mobilNumber of the first customer");
       String mobileNumber = n.next();
       System.out.println("please enter the email of the first customer");
       String email = n.next();      
       
       System.out.println("please enter the name of the second customer");
       n.nextLine();
       String name2 = n.nextLine();
       System.out.println("please enter the id of the second customer ");
       String id2 = n.next();
       System.out.println("please enter the address of the second customer");
       String address2 = n.next();
       System.out.println("please enter the mobilNumber of the second customer");
       String mobileNumber2 = n.next();
       System.out.println("please enter the email of the second customer");
       String email2 = n.next();
       
       Customer customer1 = new Customer (name,id,address,mobileNumber,email);
       Customer customer2 = new Customer (name2,id2,address2,mobileNumber2,email2);
       
       Product product1 = new Product (" laptop", "p001",3000.00);
       Product product2 = new Product ("phone","p002",4000.00);
       
       Customer [] customers = {customer1 ,customer2 }; 
       Product[] products = {product1 , product2 };  
       
       Organization org = new Organization("technology","makkah","1111",products,customers);
       System.out.println(org.toString());
       
       
       
       
       
    }
    
}