public class Product{
   private String id;
   private String name;
   private double price;
   private int quantity;

// class variables
 private static int counter=0;

// Default constructors
public Product(){
       System.out.println("user defined no arrgument constructor");
}

// constructor call
public Product(String name ,double price ,int quantity){
   counter++;
   this.id=String.format("P%03d" , counter);
   this.name=name;
   this.price=price;
   this.quantity=quantity;
}


// setter function
 
public void SetName(String name){
this.name=name;
}
public void SetPrice(double price){
this.price=price;
}
public void SetQuantity(int quantity){
this.quantity=quantity;
}



// getter function
  public String getID(){
  return id;
  }
  public String getName(){
  return name;
 }
  public double getPrice(){
  return price;
  }
  public int getQuantity(){
  return quantity;
  }
// Display method
 public void display(){
       System.out.printf("ID: %s | Name: %s | Price: %2f | Quantity: %d\n",
id,name,price,quantity);
     }
}