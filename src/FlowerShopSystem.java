import java.util.ArrayList;
import java.util.Scanner;


public class FlowerShopSystem {

    //use ArrayList store all the flowers
    private static final ArrayList<Flower> flowerList = new ArrayList<>();
    private static final Scanner scanner = new Scanner(System.in);


    public static void main(String[] args){
        //initialize some flowers
        initFlowers();
        //loop menu
        while (true) {
            System.out.println("\n=====Flower shop management system=====");
            System.out.println("1.view all flowers");
            System.out.println("2.add new flower");
            System.out.println("3.modify the information of the flowers");
            System.out.println("4.search flowers by name");
            System.out.println("5.delete flower");
            System.out.println("6.log out");
            System.out.print("please choose the number:");

            if(!scanner.hasNextInt()){
                System.out.println("Error!Please enter a correct number.");
                scanner.next();
                continue;
            }

            int choice = scanner.nextInt();
            scanner.nextLine();
            switch(choice){
                case 1:
                    showAllFlowers();
                    break;
                case 2:
                    addFlower();
                    break;
                case 3:
                    editFlower();
                    break;
                case 4:
                    searchFlowerByName();
                    break;
                case 5:
                    deleteFlower();
                    break;
                case 6:
                    System.out.println("The system has exited.Goodbye！");
                    return;
                default:
                    System.out.println("Input error！Please reselect.");
            }
            System.out.println("\nPress enter key to continue...");
            scanner.nextLine();
        }
    }


    //initialize the sample flowers
    private static void initFlowers(){
        flowerList.add(new Flower("red rose",8,50,"rose"));
        flowerList.add(new Flower("lily",12,30,"lily"));
        flowerList.add(new Flower("sunflower",15,40,"composite"));
    }


    //view all the flowers
    private static void showAllFlowers(){
        System.out.println("\n=====List of all flowers=====");
        if(flowerList.isEmpty()){
            System.out.println("There is no information for the flower！");
        }
        else{
            for(int i=0;i<flowerList.size();i++){
                System.out.println((i+1)+"."+flowerList.get(i));
            }
        }
    }


    //add new flowers
    private static void addFlower(){

        System.out.println("\n=====add new flower=====");

        System.out.print("Please enter flower name:");
        String name = scanner.nextLine();

        System.out.print("Please enter price:");
        String priceForTest = scanner.nextLine();
        while (!judgeIsDouble(priceForTest)) {
            System.out.print("Please enter a price in double : ");
            priceForTest = scanner.nextLine();
        }
        double price = Double.parseDouble(priceForTest);

        System.out.print("Please enter inventory:");
        String inventoryForTest = scanner.nextLine();
        while(!judgeIsInteger(inventoryForTest)) {
            System.out.print("Please enter a number in integer : ");
            inventoryForTest = scanner.nextLine();
        }
        int stock = Integer.parseInt(inventoryForTest);

        System.out.print("Please enter kind:");
        String category = scanner.nextLine();

        flowerList.add(new Flower(name,price,stock,category));

        System.out.println("added successfully");
    }


    //modify the information of the flower
    private static void editFlower(){
        System.out.println("\n=====Modify the information of the flower=====");
        showAllFlowers();
        if(flowerList.isEmpty()){
            System.out.println("There is no flower to modify!");
            return;
        }

        System.out.print("\nplease enter the number to modify (1-" + flowerList.size() + "): ");
        String numberForTest = scanner.nextLine();
        while (!judgeIsInteger(numberForTest)) {
            System.out.print("Please enter a number in integer : ");
            numberForTest = scanner.nextLine();
        }
        int index = Integer.parseInt(numberForTest) - 1;

        if(index >= 0 && index<flowerList.size()){
            Flower flower = flowerList.get(index);

            System.out.print("Please enter the new price(original price:" + flower.getPrice()+"):");
            String priceForTest = scanner.nextLine();
            while (!judgeIsDouble(priceForTest)) {
                System.out.print("Please enter a price in double : ");
                priceForTest = scanner.nextLine();
            }
            double newPrice = Double.parseDouble(priceForTest);

            System.out.print("Please enter the new inventory(original inventory:"+flower.getStock()+"):");
            String inventoryForTest = scanner.nextLine();
            while(!judgeIsInteger(inventoryForTest)) {
                System.out.print("Please enter a number in integer : ");
                inventoryForTest = scanner.nextLine();
            }
            int newStock = Integer.parseInt(inventoryForTest);


            System.out.print("Please enter the new kind(original kind:"+flower.getCategory()+"):");
            String newCategory = scanner.nextLine();

            flower.setPrice(newPrice);
            flower.setStock(newStock);
            flower.setCategory(newCategory);

            System.out.println("Modified Successfully！");
        }
        else{
            System.out.println("The serial number was entered incorrect！");
        }
    }


    //search flower by name
    private static void searchFlowerByName(){
        System.out.println("\n=====Search the flower by name=====");
        System.out.print("Please enter flower name:");
        String searchName = scanner.nextLine().trim();
        boolean found = false;
        System.out.println("\n===== search results =====");
        for (Flower flower : flowerList) {
            if(flower.getName().equals(searchName)){
//                System.out.println("find matching flower");
                System.out.println(flower);
                found = true;
//                break;
            }
        }
        if(!found){
            System.out.println("Not flower named「" + searchName + "」found，please check whether the input is correct！");
        }
    }


    private static void deleteFlower(){
        System.out.println("\n=====Delete the flower=====");
        showAllFlowers();

        if(flowerList.isEmpty()){
            System.out.println("There is no flower to delete!");
            return;
        }
        try {
            System.out.print("\nplease enter the number to delete (1-" + flowerList.size() + "): ");

            if (!scanner.hasNextInt()) {
                System.out.println("Error!Please enter a correct number！");
                scanner.next();
                return;
            }

            int index = scanner.nextInt() - 1;
            scanner.nextLine();

            if (index < 0 || index >= flowerList.size()) {
                System.out.println("Error！");
                return;
            }
            Flower flowerToDelete = flowerList.get(index);
            System.out.println("Are you sure to delete: " + flowerToDelete + " ？");
            System.out.print("Please enter 'yes' to delete: ");
            String confirmation = scanner.nextLine();

            if (confirmation.equalsIgnoreCase("yes")) {
                flowerList.remove(index);
                System.out.println("Deleted successfully！");
            } else {
                System.out.println("You have cancelled the deletion.");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            scanner.nextLine();
        }
    }


    static boolean judgeIsDouble(String input) {

        boolean flag = true;
        if (input.isEmpty())
            return false;
        try {
            Double.parseDouble(input);
        } catch (NumberFormatException e) {
            flag = false;
        }
        return flag;

    }


    static boolean judgeIsInteger(String input) {

        boolean flag = true;
        if (input.isEmpty())
            return false;
        try {
            Integer.parseInt(input);
        } catch (NumberFormatException e) {
            flag = false;
        }
        return flag;

    }

}
