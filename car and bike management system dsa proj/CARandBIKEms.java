import java.util.*;
class Vehicle{
int id;
String name;
String type; 
double price;
String status;

Vehicle (int id,String name,String type,double price){
this.id=id;
this.name=name;
this.type=type;
this.price=price; 
this.status = "Under Repair";
} 
void showdisplay(){
System.out.println("ID" + id );
System.out.println("NAME OF THE VEHICLE " + name);
System.out.println("TYPE OF VEHICLE" + type);
System.out.println("PRICE: " + price);
System.out.println("STATUS: " + status);
}
}
class Car extends Vehicle{
   int seats;
   Car(int id,String name,String type,double price,int seats){
      super(id,name,type,price);
      this.seats=seats;
   } 
   
      void showdisplay(){
         super.showdisplay();
      System.out.println("SEATS" + seats);
   }  
}  
class Bike extends Vehicle{
   int engineCC;
   Bike(int id,String name,String type,double price,int engineCC){
      super(id,name,type,price);
      this.engineCC=engineCC;
   }
   void showdisplay(){
      super.showdisplay();
      System.out.println("ENGINE CC" + engineCC);
   }
}
class WaitingRequest {
    String customerName;
    String vehicleName;

    WaitingRequest(String customerName, String vehicleName) {
        this.customerName = customerName;
        this.vehicleName = vehicleName;
    }
void display() {
        System.out.println("Customer Name: " + customerName);
        System.out.println("Requested Vehicle: " + vehicleName);
    }
}
class CARandBIKEms {

static Scanner sc = new Scanner(System.in);

static ArrayList<Vehicle> vehicles = new ArrayList<Vehicle>();

static WaitingRequest queue[] = new WaitingRequest[5];
    static int front = 0;
    static int rear = -1;
   
static void addVehicle() {
    System.out.println("1. Add Car");
    System.out.println("2. Add Bike");
    int choice = sc.nextInt();

    
    if (choice != 1 && choice != 2) {
        System.out.println("Invalid Choice!");
        return;
    }

    System.out.print("Enter ID: ");
    int id = sc.nextInt();
    

    for (int i = 0; i < vehicles.size(); i++) {
    if (vehicles.get(i).id == id) {
        System.out.println("ID already exists!");
        return;
    }
}
sc.nextLine();
    System.out.print("Enter Name: ");
    String name = sc.nextLine();

    System.out.print("Enter Price: ");
    double price = sc.nextDouble();

    if (choice == 1) {
        System.out.print("Enter Seats: ");
        int seats = sc.nextInt();
        vehicles.add(new Car(id, name, "Car", price, seats));
        System.out.println("Car Added Successfully!");
    } else {
        System.out.print("Enter Engine CC: ");
        int engineCC = sc.nextInt();
        vehicles.add(new Bike(id, name, "Bike", price, engineCC));
        System.out.println("Bike Added Successfully!");
    }
}

static void displayVehicles() {

    if (vehicles.isEmpty()) {

        System.out.println("No Vehicles Available!");

    } else {

        for (int i = 0; i < vehicles.size(); i++) {

            vehicles.get(i).showdisplay();
            System.out.println("----------------");
        }
    }
}    
static void bubbleSort() {

    for (int i = 0; i < vehicles.size() - 1; i++) {
        
        for (int j = 0; j < vehicles.size() - 1 - i; j++) {

            if (vehicles.get(j).price > vehicles.get(j + 1).price) {

                Vehicle temp = vehicles.get(j);

                vehicles.set(j, vehicles.get(j + 1));

                vehicles.set(j + 1, temp);
            }
        }
    }

    System.out.println("Vehicles Sorted By Price!");
}
static void insertionSort(){
for (int i = 1; i < vehicles.size(); i++){
     Vehicle key = vehicles.get(i);
        int j = i - 1;
        while (j >= 0 && vehicles.get(j).price > key.price) {
            vehicles.set(j + 1, vehicles.get(j));
            j--;
        }
    vehicles.set(j + 1, key);
}
System.out.println("Vehicles Sorted By Price Using Insertion Sort!");
}

static void selectionSort() {
    int i = 0;
    while (i < vehicles.size()) {

        Vehicle smallest = vehicles.get(i);
        int index = i;

        int j = i + 1;
        while (j < vehicles.size()) {
            if (vehicles.get(j).id < smallest.id) {
                smallest = vehicles.get(j);
                index = j;
            }
            j++;
        }

        // deal swaps
        vehicles.set(index, vehicles.get(i));
        vehicles.set(i, smallest);
        i++;
    }
    System.out.println("Vehicles Sorted By ID!");
}
        
static void searchVehicle(){
    System.out.println("Enter Vehicle ID to Search:");
    int searchId = sc.nextInt();
    boolean found=false;
    for (int i=0; i<vehicles.size(); i++){
        if (vehicles.get(i).id==searchId){
            vehicles.get(i).showdisplay();
            found=true;
            break;
        }
    }
    if (!found){
        System.out.println("Vehicle Not Found!");        
    }
}
static void deleteVehicle(){
    System.out.println("Enter vehicle ID to delete:");
    int deleteID=sc.nextInt();
    boolean found=false;
    for(int i=0; i<vehicles.size(); i++){
        if(vehicles.get(i).id==deleteID){
            vehicles.remove(i);
               found=true;
               break;
            
        }   
    }
   if (found) {
    System.out.println("Vehicle deleted successfully");
}
else {
    System.out.println("Vehicle not found");
}

}
static void updateVehicleStatus() {

    System.out.println("Enter Vehicle ID:");
    int searchId = sc.nextInt();

    boolean found = false;

    for (int i = 0; i < vehicles.size(); i++) {

        if (vehicles.get(i).id == searchId) {

            System.out.println("1. Under Repair");
            System.out.println("2. Ready for Delivery");
            System.out.println("3. Delivered");

            System.out.println("Enter Choice:");
            int choice = sc.nextInt();

            if (choice == 1) {
                vehicles.get(i).status = "Under Repair";
            }
            else if (choice == 2) {
                vehicles.get(i).status = "Ready for Delivery";
            }
            else if (choice == 3) {
                vehicles.get(i).status = "Delivered";
            }
            else {
                System.out.println("Invalid Choice!");
                return;
            }

            System.out.println("Status Updated!");
            found = true;
            break;
        }
    }

    if (!found) {
        System.out.println("Vehicle Not Found!");
    }
}

 static void addWaitingRequest() {

        if (rear == queue.length - 1) {
            System.out.println("Waiting List is Full!");
            return;
        }

        sc.nextLine();
        System.out.print("Enter Customer Name: ");
        String customerName = sc.nextLine();

        System.out.print("Enter Vehicle Name: ");
        String vehicleName = sc.nextLine();

        WaitingRequest request =
            new WaitingRequest(customerName, vehicleName);

        rear++;
        queue[rear] = request;

        System.out.println("Request Added to Waiting List!");
}
static void displayWaitingList(){
    if(rear==-1){
        System.out.println("Waiting list is empty");
        return;
    }
    else{
        System.out.println("Waiting list");
        for(int i=front; i<=rear; i++){
            queue[i].display();
            System.out.println("-----------------");
        }
        }
    } 
static void processnextrequest(){
    if(rear==-1){
        System.out.println("Waiting list is empty");
        return;
    }
    else{
        System.out.println("Processing request for customer");
        queue[front].display();
        
        for(int i=front; i<rear; i++){
            queue[i]=queue[i+1];
        }
        queue[rear]=null;
        rear--;
        
        System.out.println("Request processed and removed from waiting list");
    }    
}   
public static void main (String[]args){
int choice;

        do {

            System.out.println("\n--- CAR AND BIKE MANAGEMENT SYSTEM ---");

 System.out.println("1. Add Vehicle");
            System.out.println("2. Display Vehicles");
            System.out.println("3. Bubble Sort By Price");
            System.out.println("4. Insertion Sort By Price");
            System.out.println("5. Selection Sort By ID");
            System.out.println("6. Search Vehicle");
            System.out.println("7. Delete Vehicle");
            System.out.println("8. Insert Waiting Request");
            System.out.println("9. Display Waiting List");
            System.out.println("10. Process Next Request");
            System.out.println("11. Update Vehicle Status");
            System.out.println("0. Exit");

            System.out.print("Enter Your Choice: ");

            choice = sc.nextInt();

             switch (choice) {

                case 1:
                    addVehicle();
                    break;

                case 2:
                    displayVehicles();
                    break;

                case 3:
                    bubbleSort();
                    break;


                case 4:
                    insertionSort();
                    break;

                case 5:
                    selectionSort();
                    break;

                case 6:
                    searchVehicle();
                    break;

                case 7:
                    deleteVehicle();
                    break;

                case 8:
                    addWaitingRequest();
                    break;

                case 9:
                    displayWaitingList();
                    break;    
                case 10:
                    processnextrequest();
                    break;    
                case 11:
                    updateVehicleStatus();
                    break;    
                case 0:
                System.out.println("Exiting the program");
                break;
                
                default:
                    System.out.println("Invalid choice");
             }

             } while(choice!=0);

             }  
}  
                   


             


                

