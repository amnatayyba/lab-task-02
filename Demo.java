public class Demo{

     public static void main(String[] args){
      Product p1=new Product("LED", 1200.50 ,5);
      Product p2=new Product("Fan", 1500.50 ,4);
    p1.display();
    p2.display();

p1.SetName(" Smart LED");

    System.out.println("\n After Updating Name:");
    System.out.println(p1.getName());
    }
}