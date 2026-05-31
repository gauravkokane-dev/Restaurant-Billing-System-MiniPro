
import java.util.Scanner;
class Main {
    public static void main(String[] args) {
    System.out.println("===== RESTAURANT MENU =====");
     System.out.println("1. Pizza           - ₹400");
    System.out.println("2. Buregr            - ₹220");
     System.out.println("3. Biryani         - ₹300");
    System.out.println("4. Puri Bhaji       - ₹200");
    System.out.println("5. Masala Dosa      - ₹180");
     System.out.println("6. Pav Bhaji        - ₹200");
    System.out.println("7. Sandwich           - ₹100");
      System.out.println("8. Chole Bhature     - ₹240");
        System.out.println("9. Veg Thali        - ₹350");
          System.out.println("10. Tea           - ₹20");
          Scanner sc = new Scanner(System.in);
          System.out.println(" Enter your Number");
          int choice = sc.nextInt();
          int qty = 0;
          String itemName = "";
          
          int itemPrice = 0;
          int total = 0;
          
          if(choice == 1){
              itemName = "Pizza";
              itemPrice = 400;
              System.out.println("How Many quantity do you want");
              qty = sc.nextInt();
              total = qty * itemPrice;
              System.out.println("You total bill is  :" + total);
        }
        else if(choice == 2){
             itemName = "Burger";
            itemPrice = 220;
              System.out.println("How Many quantity do you want");
              qty = sc.nextInt();
              total = qty * itemPrice;
              System.out.println("You total bill is  :" + total);
            
        }
        else if(choice == 3){
             itemName = "Biryani";
             itemPrice = 300;
              System.out.println("How Many quantity do you want");
              qty = sc.nextInt();
              total = qty * itemPrice;
              System.out.println("You total bill is  :" + total);
        }
         else if(choice == 4){
             itemName = "Puri Bhaji";
             itemPrice = 200;
              System.out.println("How Many quantity do you want");
              qty = sc.nextInt();
              total = qty * itemPrice;
              System.out.println("You total bill is  :" + total);
        }
    
     else if(choice == 5){
         itemName = "Masala dosa";
             itemPrice = 180;
              System.out.println("How Many quantity do you want");
              qty = sc.nextInt();
              total = qty * itemPrice;
              System.out.println("You total bill is  :" + total);
        }
         else if(choice == 6){
             itemName = "Pav Bhaji";
             itemPrice = 200;
              System.out.println("How Many quantity do you want");
              qty = sc.nextInt();
              total = qty * itemPrice;
              System.out.println("You total bill is  :" + total);
        }
         else if(choice == 7){
             itemName = "Sandwitch";
             itemPrice = 100;
              System.out.println("How Many quantity do you want");
              qty = sc.nextInt();
              total = qty * itemPrice;
              System.out.println("You total bill is  :" + total);
        }
         else if(choice == 8){
             itemName = "Sanwitch";
             itemPrice = 240;
              System.out.println("How Many quantity do you want");
              qty = sc.nextInt();
              total = qty * itemPrice;
              System.out.println("You total bill is  :" + total);
        }
         else if(choice == 9){
             itemName = "Chole BHature";
             itemPrice = 350;
              System.out.println("How Many quantity do you want");
              qty = sc.nextInt();
              total = qty * itemPrice;
              System.out.println("You total bill is  :" + total);
        }
         else if(choice == 10){
             itemName = "Tea";
             itemPrice = 20;
              System.out.println("How Many quantity do you want");
              qty = sc.nextInt();
              total = qty * itemPrice;
              System.out.println("You total bill of Tea  :" + total);
        }
        else {
            System.out.println("Invalid chocie");
        }
        if(choice >= 1 && choice <=10){
            System.out.println("\n====== Receipt =====");
            System.out.println("Food Item : " + itemName);
            System.out.println("Price : " + itemPrice);
            System.out.println("Quantity  : " + qty);
            System.out.println("Total Bill : " + total);
            System.out.println("============");
            System.out.println("Thank you visit again");        
            
        }
        
        

    
    
    }
}