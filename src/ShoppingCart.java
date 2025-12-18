import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class ShoppingCart {

    public static void main(String[] args) {
        //shopping cart items will be hardcoded individually
        //Would you like to add or remove an item? 1. ADD 2. REMOVE

        System.out.println("Welcome to my odd shopping cart. See available items for your purchase");
        System.out.println("1. Sugar - kshs. 490\n2. Rice - kshs. 310\n3. Milk - 165\n4. Nissan GTRS - kshs. 2.3Mil\n5. Chocolate - kshs. 210");
        HashMap<String, Integer> itemsWithPrice = new HashMap<String, Integer>();
        Scanner input = new Scanner(System.in);
        itemsWithPrice.put("Sugar", 490);
        itemsWithPrice.put("Rice", 310);
        itemsWithPrice.put("Milk", 165);
        itemsWithPrice.put("Chocolate", 210);
        itemsWithPrice.put("Nissan GTRS", 2300000);

        ArrayList<String> cartItems = new ArrayList<>();

        System.out.println("What would you like to add to your cart? Use the values of the items to select");
        int choice = input.nextInt();
        if (choice == 1) {
            cartItems.add("Sugar");
            System.out.println("Sugar is added to the cart. Cost:" + itemsWithPrice.get("Sugar"));
        } else if (choice == 2) {
            cartItems.add("Rice");
            System.out.println("Rice is added to the cart. Cost" + itemsWithPrice.get("Rice"));
        } else if (choice == 3) {
            cartItems.add("Milk");
            System.out.println("Milk is added to the cart. Cost" + itemsWithPrice.get("Milk"));
        } else if (choice == 4) {
            cartItems.add("Chocolate");
            System.out.println("Chocolate is added to the cart. Cost" + itemsWithPrice.get("Chocolate"));
        } else if (choice == 5) {
            cartItems.add("Nissan GTRS");
            System.out.println("Nissan GTRS is added to the cart. Cost" + itemsWithPrice.get("Nissan GTRS"));
        }
        int operationChoice = 0;
        while (operationChoice != 3){
            System.out.println("Would you like to add or remove an item? \n1. ADD\n2. REMOVE\n3.DONE(EXIT)");
            operationChoice = input.nextInt();
            if (operationChoice == 1) {
                System.out.println("Options:\n1. Sugar - kshs. 490\n2. Rice - kshs. 310\n3. Milk - 165\n4. Nissan GTRS - kshs. 2.3Mil\n5. Chocolate - kshs. 210");
                System.out.println("\nAlready in cart: "+ cartItems);
                System.out.println("Enter the item to be added to your cart");
                int addMoreItems = input.nextInt();
                if (addMoreItems == 1) {
                    cartItems.add("Sugar");
                    System.out.println("Sugar is added to the cart. Cost:" + itemsWithPrice.get("Sugar"));
                } else if (addMoreItems == 2) {
                    cartItems.add("Rice");
                    System.out.println("Rice is added to the cart. Cost" + itemsWithPrice.get("Rice"));
                } else if (addMoreItems == 3) {
                    cartItems.add("Milk");
                    System.out.println("Milk is added to the cart. Cost" + itemsWithPrice.get("Milk"));
                } else if (addMoreItems == 4) {
                    cartItems.add("Chocolate");
                    System.out.println("Chocolate is added to the cart. Cost" + itemsWithPrice.get("Chocolate"));
                } else if (addMoreItems == 5) {
                    cartItems.add("Nissan GTRS");
                    System.out.println("Nissan GTRS is added to the cart. Cost" + itemsWithPrice.get("Nissan GTRS"));
                }
            }
        }

    }
}
