import java.util.Scanner;

public class HotelMenu {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int tableNo;
        int category;
        int item;
        int qty;
        int price = 0;
        int total = 0;

        System.out.println("***********************************");
        System.out.println("        WELCOME TO STAR HOTEL");
        System.out.println("***********************************");

        System.out.print("Enter Table Number: ");
        tableNo = sc.nextInt();

        System.out.println("\nAvailable Food Categories");
        System.out.println("1. Fried Rice");
        System.out.println("2. Fried Noodles");
        System.out.println("3. Biryani");
        System.out.println("4. Juices");

        System.out.print("\nSelect a category: ");
        category = sc.nextInt();

        switch (category) {

            case 1:
                System.out.println("\nFried Rice Menu");
                System.out.println("1. Veg Fried Rice - 120");
                System.out.println("2. Egg Fried Rice - 140");
                System.out.println("3. Chicken Fried Rice - 160");

                System.out.print("Select item: ");
                item = sc.nextInt();

                if (item == 1) price = 120;
                else if (item == 2) price = 140;
                else if (item == 3) price = 160;

                break;

            case 2:
                System.out.println("\nFried Noodles Menu");
                System.out.println("1. Veg Noodles - 110");
                System.out.println("2. Egg Noodles - 130");
                System.out.println("3. Chicken Noodles - 150");

                System.out.print("Select item: ");
                item = sc.nextInt();

                if (item == 1) price = 110;
                else if (item == 2) price = 130;
                else if (item == 3) price = 150;

                break;

            case 3:
                System.out.println("\nBiryani Menu");
                System.out.println("1. Veg Biryani - 150");
                System.out.println("2. Chicken Biryani - 200");
                System.out.println("3. Mutton Biryani - 250");

                System.out.print("Select item: ");
                item = sc.nextInt();

                if (item == 1) price = 150;
                else if (item == 2) price = 200;
                else if (item == 3) price = 250;

                break;

            case 4:
                System.out.println("\nJuices Menu");
                System.out.println("1. Orange Juice - 60");
                System.out.println("2. Apple Juice - 70");
                System.out.println("3. Mango Juice - 80");

                System.out.print("Select item: ");
                item = sc.nextInt();

                if (item == 1) price = 60;
                else if (item == 2) price = 70;
                else if (item == 3) price = 80;

                break;

            default:
                System.out.println("Invalid choice");
                sc.close();
                return;
        }

        System.out.print("\nEnter quantity: ");
        qty = sc.nextInt();

        total = price * qty;

        System.out.println("\n***********************************");
        System.out.println("              FINAL BILL");
        System.out.println("***********************************");
        System.out.println("Table Number   : " + tableNo);
        System.out.println("Price per item : Rs." + price);
        System.out.println("Quantity       : " + qty);
        System.out.println("Total Amount   : Rs." + total);
        System.out.println("***********************************");

        System.out.println("Thank You! Visit Again.");

        sc.close();
    }
}
