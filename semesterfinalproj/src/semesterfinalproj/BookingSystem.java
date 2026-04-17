
package semesterfinalproj;
import java.util.Scanner;
public class BookingSystem {
    private TreeSelector trees;
    private Scanner sc;
    private long totalRevenue;
    private CarNode[] rentedCars;
    private int rentedCount;


       public BookingSystem() {
    	rentedCars = new CarNode[500];
    	rentedCount = 0;
        trees = new TreeSelector();
        sc = new Scanner(System.in);
        totalRevenue = 0;
    }
    public void run() {
        while (true) {
            showMenu();
            int choice =sc.nextInt();
            switch (choice) {
                case 1:
                    selectTree();
                    break;
                case 2:
                    addCar();
                    break;
                case 3:
                    addCustomer();
                    break;
                case 4:
                    displayCars();
                    break;
                case 5:
                    displayCustomers();
                    break;
                case 6:
                    searchCar();
                    break;
                case 7:
                    searchCustomerByCNIC();
                    break;
                case 8:
                    deleteCar();
                    break;
                case 9:
                    deleteCustomer();
                    break;
                case 10:
                    bookRide();
                    break;
                case 11:
                    returnCar();
                    break;
                case 12:
                    showRevenue();
                    break;
                case 13:
                    System.out.println("Exiting.");
                    return;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }

    private void showMenu() {
        System.out.println("\n Abdullah's & Ahmed's Car Rental System's Menu ");
        System.out.println("Selected Tree: " + (trees.getSelected() == 1 ? "Linked BST" : "Array BST"));
        System.out.println("1. Select Tree Type (1: Linked, 2: Array)");
        System.out.println("2. Add Car");
        System.out.println("3. Add Customer");
        System.out.println("4. Display Cars");
        System.out.println("5. Display Customers");
        System.out.println("6. Search Car (by model)");
        System.out.println("7. Search Customer (by CNIC)");
        System.out.println("8. Delete Car (by model)");
        System.out.println("9. Delete Customer (by CNIC)");
        System.out.println("10. Book Ride");
        System.out.println("11. Return Car");
        System.out.println("12. Total Revenue");
        System.out.println("13. Exit");
        System.out.print("Enter choice: ");
    }

    private void selectTree() {
        System.out.print("Enter 1 for Linked BST or 2 for Array BST: ");
        int t =sc.nextInt();
        if (t == 1 || t == 2) {
            trees.setSelected(t);
            System.out.println("Tree set.");
        } else {
            System.out.println("Invalid");
        }
    }

    private void addCar() {
        System.out.print("Reg No: ");
        String reg = sc.next();
        System.out.print("Model: ");
        int model =sc.nextInt();
        System.out.print("Name: ");
        String name =sc.next();
        int cost;
        do {
        System.out.print("Cost per km: ");
        cost = sc.nextInt();
        }while(cost <1);
        trees.insertCar(reg, model, name, cost);
        System.out.println("Car added.");
    }

    private void addCustomer() {
        System.out.print("Name: ");
        String name = sc.next();
        int age;
        do {
        System.out.print("Age: ");
        age =sc.nextInt();
        }while(age<1);
        System.out.print("Phone: ");
        String phone =sc.next();
        System.out.print("Enter Your prov for cnic");
        System.out.print("1  Khyber Pakhtunkhwa\n"
        		+ "2  FATA (Merged Tribal Areas)\n"
        		+ "3 Punjab\n"
        		+ "4 Sindh\n"
        		+ "5 Balochistan\n"
        		+ "6 Islamabad Capital Territory\n"
        		+ "7 Gilgit-Baltistan\n"
        		+ "8 Azad Jammu & Kashmir");
        String prov=sc.next();
        System.out.print("Enter your 7 digits unique CNIC ");
        int unq=sc.nextInt();
        System.out.print("Enter 0 for female and 1 for male");
        String gend=sc.next();
        trees.insertCustomer(name, age, phone,unq, prov,gend);;
        System.out.println("Customer added.");
    }

    private void displayCars() {
        if (trees.isCarEmpty()) {
            System.out.println("No cars.");
            return;
        }
        trees.displayCars();
    }

    private void displayCustomers() {
        if (trees.isCustomerEmpty()) {
            System.out.println("No customers.");
            return;
        }
        trees.displayCustomers();
    }

    private void searchCar() {
        System.out.print("Enter model: ");
        int model =sc.nextInt();
        CarNode c = trees.searchCar(model);
        if (c == null) {
            System.out.println("Car not found.");
        } else {
            System.out.println("Found: Model:" + c.model + " Reg:" + c.regNo + " Cost/km:" + c.costPerKm);
        }
    }

    private void searchCustomerByCNIC() {
        System.out.print("Enter Unique-7 digits cnic Number: ");
        int CNIC =sc.nextInt();
        CustomerNode c = trees.searchCustomerByCNIC(CNIC);
        if (c == null) {
            System.out.println("Customer not found.");
        } else {
            System.out.println("Found: Name:" + c.name + " Age:" + c.age + " Phone:" + c.phone+" CNIC:"+c.cnic);
        }
    }

    private void deleteCar() {
        System.out.print("Enter model to delete: ");
        int model =sc.nextInt();
        trees.deleteCar(model);
        System.out.println("Delete operation attempted.");
    }

    private void deleteCustomer() {
        System.out.print("Enter CNIC to delete: ");
        int CNIC = sc.nextInt();
        trees.deleteCustomerByCNIC(CNIC);
        System.out.println("Delete attempted.");
    }
    private void bookRide()
    {
    	CarNode selectedCar=null;
    	 System.out.print("Enter customer CNIC: ");
       int cnic = sc.nextInt();
       CustomerNode cust = trees.searchCustomerByCNIC(cnic);
       if (cust == null) {
           System.out.println("Customer not found. Register first.");
           return;
       }
       System.out.println("Available cars:");
       displayCars();
       System.out.print("Enter model to book: ");
       int model =sc.nextInt();
       CarNode car = trees.searchCar(model);
       if (car == null) 
       {
           System.out.println("Car not available.");
           return;
       }
       selectedCar=car;
       System.out.print("Enter distance (int km): ");
       int dist = sc.nextInt();
       long bill = (long) dist * (long) car.costPerKm;
       totalRevenue += bill;
       rentedCars[rentedCount++]=selectedCar;
       trees.deleteCar(model);
       System.out.println("Booking confirmed. Bill = Rs " + bill);
    }
    
    


    private void returnCar() {
    	
    	System.out.print("Enter Reg No to return: ");
    	String reg = sc.next();

    	int index = -1;
    	for (int i = 0; i < rentedCount; i++) {
    	    if (rentedCars[i] != null && rentedCars[i].regNo.equals(reg)) {
    	        index = i;
    	        break;
    	    }
    	}
    	if (index == -1)
    	{
    	    System.out.println("This car was not rented from system.");
    	    return;
    	}
    	
    	// restore car
    	CarNode car = rentedCars[index];
    	trees.insertCar(car.regNo, car.model, car.name, car.costPerKm);

    	// remove from temp storage
    	rentedCars[index] = rentedCars[rentedCount - 1];
    	rentedCars[rentedCount - 1] = null;
    	rentedCount--;
    	System.out.println("Car returned successfully.");

    }

    private void showRevenue() {
        System.out.println("Total Revenue: Rs " + totalRevenue);
    }
  
}