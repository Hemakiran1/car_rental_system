import java.util.*;

class Car{
    private String carId;
    private String brand;
    private String model;
    private double pricePerday;
    private boolean isAvailable;

    Car(String carId, String brand, String model, double pricePerday){
        this.carId=carId;
        this.brand=brand;
        this.model=model;
        this.pricePerday=pricePerday;
        isAvailable=true;       //to make initially every car is available
    }
    public String getCarId(){
        return carId;
    }
    public String getBrand(){
        return brand;
    }
    public String getModel(){
        return model;
    }
    public double getPricePerday(){
        return pricePerday;
    }
    public double calculatePrice(int days){
        return pricePerday*days;
    }
    public boolean isAvailable(){
        return isAvailable;
    }
    public void rent(){
        isAvailable=false;
    }
    public void returnCar(){
        isAvailable=true;
    }
}

class Customer{
    private String customerId;
    private String customerName;
    private String customerNumber;

    public Customer(String customerId, String customerName, String customerNumber) {
        this.customerId=customerId;
        this.customerName=customerName;
        this.customerNumber=customerNumber;
    }

    public String getCustomerId(){
        return customerId;
    }
    public String getCustomerName(){
        return customerName;
    }
    public String getCustomerNumber(){
        return customerNumber;
    }  
}
class Rental{
    private Car car;
    private Customer customer;
    private int days;

    Rental(Car car, Customer customer, int days){
        this.car=car;
        this.customer=customer;
        this.days=days;
    }

    public Car getCar(){
        return car;
    }
    public Customer getCustomer(){
        return customer;
    }
}
class RentalDup{
    private Car car;
    private Customer customer;
    private int days;
    public RentalDup(Car car, Customer customer, int day){
        this.car=car;
        this.customer=customer;
        this.days=day;
    }

    public Car getCar(){
        return car;
    }
    public Customer getCustomer(){
        return customer;
    }
}

class User {
    private String username;
    private String password;
    private String role;
    private String customerName;
    private String customerNumber;

    public User(String username, String password, String role, String customerName, String customerNumber) {
        this.username = username;
        this.password = password;
        this.role = role;
        this.customerName = customerName;
        this.customerNumber = customerNumber;
    }

    public String getUsername(){
        return username; 
    }
    public String getPassword(){ 
        return password;
    }
    public String getRole() {
        return role; 
    }
    public String getCustomerName() { 
        return customerName; 
    }
    public String getCustomerNumber() { 
        return customerNumber; 
    }
}

class CarRentalSystem{
    ArrayList<User> users = new ArrayList<>();
    User currentUser = null;

    private boolean isValidCustomerNumber(String number) {
        return number.matches("[6-9][0-9]{9}");
    }

    ArrayList<Car> cars=new ArrayList<>();          //arraylist for storing cars objects
    ArrayList<Customer> customers=new ArrayList<>();//arraylist for storing customers object
    ArrayList<Rental> rentals=new ArrayList<>();    //arraylist for the combination of both cars and customers object
    ArrayList<RentalDup> rentalsdup=new ArrayList<>();
    Scanner sc=new Scanner(System.in);
    // Text Colors
    final String RESET = "\u001B[0m";
    final String RED = "\u001B[31m";
    final String GREEN = "\u001B[32m";
    final String YELLOW = "\u001B[33m";
    final String BLUE = "\u001B[34m";
    final String PURPLE = "\u001B[35m";
    final String CYAN = "\u001B[36m";
    final String WHITE = "\u001B[37m";
    final String BOLD = "\u001B[1m";
    public void addCar(Car car){        //
        cars.add(car);      //add()  method used to add the car objects into the cars arraylist
    }

    public int getIntegerInput(String message){
        while (true) {
            try {
                System.out.print(YELLOW + message + RESET);
                int n = sc.nextInt();
                return n;
            } catch (InputMismatchException e) {
                System.out.println(RED + BOLD + "\nPlease enter Integer Values Only!!!!!" + RESET);
                sc.next(); // remove the invalid input so the user can try again
            }
        }
    }

    public double getDoubleInput(String message) {
        while (true) {
            try {
                System.out.print(YELLOW + message + RESET);
                double value = sc.nextDouble();
                if (value > 0) {
                    return value;
                }
                System.out.println(RED + "Price must be greater than zero. Try again." + RESET);
            } catch (InputMismatchException e) {
                System.out.println(RED + "Please enter numeric values only!" + RESET);
                sc.next(); // clear invalid input before asking again
            }
        }
    }

    private boolean isValidPassword(String password) {
        return password.matches("^(?=.*[A-Z])(?=.*[a-z])(?=.*[0-9])(?=.*[@#$!%*?&]).{8,}$");
    }
    
    public void rentCar() {
        while(true){
            String company="";
            while(company.equals("")){
                System.out.println("+==================================+");
                System.out.println("|        " + YELLOW + BOLD + "SELECT CAR COMPANY" + RESET + "        |");
                System.out.println("+==================================+");
                System.out.println("|       [1] MERCEDES               |");
                System.out.println("|       [2] BMW                    |");
                System.out.println("|       [3] TOYOTA                 |");
                System.out.println("|       [4] MAHINDRA               |");
                System.out.println("|       [5] HYUNDAI                |");
                System.out.println("+==================================+");

                int choice=getIntegerInput("\nSelect Company: ");
        
                if(choice==1){
                    company="Mercedes";
                }
                else if(choice==2){
                    company="BMW";
                }
                else if(choice==3){
                    company="Toyota";
                }
                else if(choice==4){
                    company="Mahindra";
                }
                else if(choice==5){
                    company="Hyundai";
                }
                else{
                    System.out.println(RED+"\nWrong option! Please select company again."+RESET);
                }
            }
           
            System.out.println(YELLOW + BOLD + "\n========== AVAILABLE CAR MODELS ==========" + RESET);
            System.out.println(YELLOW+"\nCARID "+ " MODEL "+ "   PRICE/DAY"+RESET);
            boolean hasCars=false;
            for(int i=0;i<cars.size();i++){
                Car c=cars.get(i);
                if(c.getBrand().equalsIgnoreCase(company) && c.isAvailable()){
                    System.out.println(c.getCarId() + " - "+c.getModel()+" - "+ c.getPricePerday());
                    hasCars=true;
                }
            }
            if(!hasCars){
                System.out.println(RED+"No available cars in this company. Select another company."+RESET);
                continue;
            }
            
            boolean chooseAnotherCompany=false;
            while(true){
                System.out.println("\n+---------------------------+");
                System.out.println("1. Select a Car");
                System.out.println("2. Choose Another Company");
                System.out.println("+---------------------------+");
                int choice=getIntegerInput("\nEnter your choice: ");
                if(choice==1){
                    break;
                }
                else if(choice==2){
                    chooseAnotherCompany=true;
                    break;
                }
                else{
                    System.out.println(RED+"\nInvalid option.Please choose from the menu..."+RESET);
                }
            }
            if(chooseAnotherCompany){
                continue;
            }
            
            Car selectedCar=null;    // created to store the Car object like ------>int a=0; or String s=null;
            while(selectedCar==null){
                System.out.print("\nEnter the CarId: ");
                String carId=sc.next();
                
                //finding the selected car from the cars arraylist
                for(int i=0;i<cars.size();i++){     // here size() indicates teh number of elements
                    Car c=cars.get(i);      //using get method to retrieve the data from the arraylsit
                    if(c.getCarId().equalsIgnoreCase(carId) && c.isAvailable() && c.getBrand().equalsIgnoreCase(company)){
                        selectedCar=c;      //stroing the car object int Car class datatype
                        break;
                    }
                }
                if(selectedCar==null){
                    System.out.println(RED+"Wrong Car ID! Enter the Car ID again."+RESET);
                }
            }
            
            if (currentUser == null || !currentUser.getRole().equals("USER")) {
                System.out.println(RED + "Please login with a user account before renting." + RESET);
                return;
            }
            String customerName = currentUser.getCustomerName();
            String customerNumber = currentUser.getCustomerNumber();
            System.out.println(GREEN+"NOTE: If Rental days are 5 or more, there is a 10% discount"+RESET);
            int days=0;
            while(days<=0){
                days=getIntegerInput("Enter the Rental Days: ");
                if(days<=0){
                    System.out.println(RED+"Enter valid rental Days ------>days must be greater than 0"+RESET);
                }
            }
            Customer customer =new Customer("CUS"+ (customers.size()+1), customerName, customerNumber);//creating customer object
            //and dynamically the customer id is creating using the customer arraylist size.
            double initialAmount=selectedCar.calculatePrice(days); // calls the calculateprice method in Car class to and returns amount
            double discount=0;
            if(days>=5){
                discount =initialAmount/10;
            }
            double finalAmount=initialAmount-discount;
            while (true) { 
                
                System.out.print(YELLOW+"Confirm Rental (Y/N): "+RESET);
                String confirm=sc.next();
                if(confirm.equalsIgnoreCase("Y")){      //if yentered small or capital,doesn't matters
                    System.out.println("\n============"+YELLOW+BOLD+" RENTAL BILL "+RESET+"===========");
                    System.out.println("Customer ID    : "+ customer.getCustomerId());
                    System.out.println("Customer Name  : "+ customer.getCustomerName());
                    System.out.println("Customer Number: "+ customer.getCustomerNumber());
                    System.out.println("Company        : "+ selectedCar.getBrand());
                    System.out.println("Car ID         : "+ selectedCar.getCarId());
                    System.out.println("Car Model      : "+ selectedCar.getModel());
                    System.out.println("Price Per Day  : Rs."+selectedCar.getPricePerday());
                    System.out.println("Rental Days    : "+ days);
                    System.out.println(WHITE+"------------------------------------"+RESET);
                    if(days>=5){
                        System.out.printf(YELLOW+"Initial Amount : Rs.%.2f\n"+RESET, initialAmount);
                        System.out.printf(YELLOW+"Discount Amount: Rs.%.2f\n"+RESET, discount);
                        System.out.printf(GREEN+BOLD+"Total Amount   : Rs.%.2f\n"+RESET, finalAmount);
                    }
                    else{
                        System.out.printf(GREEN+BOLD+"Total Amount: Rs.%.2f\n", finalAmount);
                    }
                    System.out.println("------------------------------------");
                    selectedCar.rent();     //it goes into the rent method in Car class to make the car unavailable for other customers
                    customers.add(customer);    //adding the cutomer object into the customer arraylist
                    Rental rental =new Rental(selectedCar, customer, days);//creating rental object with user selected Car object and Customer object
                    //along wiht days,all these combines and becomes a single object
        
                    rentals.add(rental);    //adding the rental object into the rentals arraylist
                    RentalDup rentaldup=new RentalDup(selectedCar, customer, days);
                    rentalsdup.add(rentaldup);
                    System.out.println(GREEN+BOLD+"\nCar Rented Successfully......"+RESET);
                    return;
                }
                else if(confirm.equalsIgnoreCase("N")){
                    System.out.println(RED+"\n.......Rental Cancelled......."+RESET);
                    return;
                }
                else{
                    System.out.println(RED+"Enter Y or N"+RESET);
                }
            }
        }
    }

    public void returnCar(){
    
        System.out.println("\n=========="+YELLOW+BOLD+" RENTED CARS "+RESET+"=========="+RESET);
        if (rentals.size() == 0) {
            System.out.println(RED+"No cars are currently rented!"+RESET);
            return;
        }
        System.out.printf(WHITE + BOLD +"%-12s | %-12s | %-15s%n", "CAR ID", "BRAND", "MODEL" + RESET);
        for (int i = 0; i < rentals.size(); i++) {
            Rental r = rentals.get(i);
            Car car = r.getCar();
           System.out.printf("%-12s | %-12s | %-15s%n",car.getCarId(),car.getBrand(),car.getModel());
        }

        System.out.println("==================================");
        while (true) { 
            System.out.print(YELLOW+"\nEnter the car ID to return: "+RESET);
            String carId=sc.next();

            // Car carToReturn=null;
            // for(int i=0;i<cars.size();i++){
            //     Car c=cars.get(i);
            //     if(c.getCarId().equals(carId) && !c.isAvailable()){
            //         carToReturn=c;
            //         break;
            //     }
            // }

            Rental carToReturn=null;
            for(int i=0;i<rentals.size();i++){
                Rental r=rentals.get(i);
                Car carObject =r.getCar();  //retrieving the car object to get the car id,by using objct reference like obj...
                if(carObject.getCarId().equalsIgnoreCase(carId)){ //to identify the the car based on its id and storing the object of the rental car
                    carToReturn=r;      //it stores the rental object,that which car has rented
                    break;
                }
            }
            if(carToReturn!=null){      //to verify that the car for rented is there or not
                Car selectedCar=carToReturn.getCar();   //to get the car object to make that available
                Customer customer=carToReturn.getCustomer();    //to get the customer name
                selectedCar.returnCar();    //to make car available again changees to true
                System.out.println(GREEN+BOLD+"Car Returned Successfully by "+RESET);
                System.out.println("------------------------------");
                System.out.println("Customer ID    : "+customer.getCustomerId());
                System.out.println("Customer Name  : "+customer.getCustomerName());
                System.out.println("Customer Number: "+customer.getCustomerNumber());
                System.out.println("Customer Id    : "+customer.getCustomerId());
                System.out.println("Car ID         : "+selectedCar.getCarId());
                System.out.println("Car Model      : "+selectedCar.getModel());
                System.out.println("=========="+GREEN+BOLD+"THANK YOU=========="+RESET);
                rentals.remove(carToReturn);    //removes the rental object from the arraylist of rentals
                break;
            }
            else{
                System.out.println(RED+"Invalid Car Id or Car is not rented"+RESET);
            }
        }

    }
    public void rentHistory(){
        System.out.println("\n>>>>>>>>>"+YELLOW+BOLD+"Rented Cars History"+RESET+"<<<<<<<<<");
        RentalDup rentaldup=null;
        int c=0;
        for(int i=0;i<rentalsdup.size();i++){
            c++;
            rentaldup=rentalsdup.get(i);
            if(rentaldup!=null){
                Car car=rentaldup.getCar();
                Customer customer=rentaldup.getCustomer();
                System.out.println("\n-------------------------------");
                System.out.println("Customer Name  : "+customer.getCustomerName());
                System.out.println("Customer Id    : "+customer.getCustomerId());
                System.out.println("Customer Number: "+ customer.getCustomerNumber());
                System.out.println("Car ID         : "+car.getCarId());
                System.out.println("Car Model      : "+car.getModel()+RESET);
                boolean isavailable=car.isAvailable();
                if(isavailable){
                    System.out.println("Car Status     :"+GREEN+" Car Returned"+RESET);
                }
                else{
                    System.out.println("Car Status     :"+RED+" Car is Rented"+RESET);
                }
                System.out.println("-------------------------------");
            }
            else{
                System.out.println(RED+"\nNo Cars are Rented"+RESET);
                System.out.println();
                break;
            }
        }
        if(c==0){
            System.out.println(RED+"\nNo Cars are not Rented"+RESET);
            System.out.println();
        }
    }

    public void register() {
        System.out.println("\n-------------"+YELLOW+"Create new Account"+RESET+"-------------");

        int roleChoice;
        while (true) {
            System.out.println("\n----------------------------------------");
            System.out.println("|  1. Register as User                  |");
            System.out.println("|  2. Register as Admin                 |" );
            System.out.println("----------------------------------------");
            roleChoice = getIntegerInput("Choose account type: ");
            if (roleChoice == 1 || roleChoice == 2) break;
            System.out.println(RED + "Please choose 1 or 2." + RESET);
        }

        String role = roleChoice == 1 ? "USER" : "ADMIN";
        String username;
        while (true) {
            System.out.print("Create Username: ");
            username = sc.next().trim();
            if (username.isEmpty()) {
                System.out.println(RED + "Username cannot be empty." + RESET);
                continue;
            }
            boolean exists = false;
            for (User user : users) {
                if (user.getUsername().equalsIgnoreCase(username)) {
                    exists = true;
                    break;
                }
            }
            if (!exists) break;
            System.out.println(RED + "Username already exists. Choose another." + RESET);
        }

        String password;

        while (true) {
            System.out.print("Create Password: ");
            password = sc.next();
            // Check password validation
            if (!isValidPassword(password)) {
                System.out.println(RED + "Invalid Password!" + RESET);
                System.out.println(RED + "Password must contain minimum 8 characters," + RESET);
                System.out.println(RED + "uppercase, lowercase, number and special character." + RESET);
                continue;
            }
            // Ask for confirmation only if password is valid
            System.out.print("Confirm Password: ");
            String confirmPassword = sc.next();
            //checking that both passwords are matched or not
            if (password.equals(confirmPassword)) {
                break;
            }
            System.out.println(RED + "Passwords do not match. Enter again." + RESET);
        }

        String customerName = username;
        String customerNumber = "";
        if (role.equals("USER")) {
            sc.nextLine();
            while (true) {
                System.out.print("Enter Your Full Name: ");
                customerName = sc.nextLine().trim();
                if (customerName.matches("[A-Za-z][A-Za-z .'-]{1,49}")) break;
                System.out.println(RED + "Enter a valid name (letters and spaces only)." + RESET);
            }
            while (true) {
                System.out.print("Enter Your Mobile Number: ");
                customerNumber = sc.next().trim();
                if (isValidCustomerNumber(customerNumber)) break;
                System.out.println(RED + "Invalid number. Enter exactly 10 digits starting with 6-9." + RESET);
            }
        }

        users.add(new User(username, password, role, customerName, customerNumber));
        System.out.println("-------------"+YELLOW+"Account Created Successfully"+RESET+"-------------");
        System.out.println("Please login using your new credentials.");
    }

    public User login() {
        System.out.println("\n+======================================+");
        System.out.println("|                "+YELLOW+"LOGIN"+RESET+"                 |");
        System.out.println("+======================================+");
        if (users.isEmpty()) {
            System.out.println(RED + "No accounts registered yet. Please register first." + RESET);
            return null;
        }

        while (true) {
            System.out.print("Enter Username (0 to go back): ");
            String username = sc.next();
            if (username.equals("0")){
                return null;
            }
            System.out.print("Enter Password: ");
            String password = sc.next();

            for (User user : users) {
                if (user.getUsername().equalsIgnoreCase(username) && user.getPassword().equals(password)) {
                    System.out.println("-------------"+GREEN+"Login Successfully"+RESET+"-------------");
                    System.out.println("Welcome, " + user.getUsername() + "!");
                    return user;
                }
            }
            System.out.println(RED + BOLD + "Invalid username or password. Please try again." + RESET);
        }
    }

    public void start() {
        while (true) {
            System.out.println("\n+======================================+");
            System.out.println("|          "+YELLOW+BOLD+"CAR RENTAL SYSTEM"+RESET+"           |");
            System.out.println("|          "+YELLOW+BOLD+"DRIVE YOUR JOURNEY"+RESET+"          |");
            System.out.println("+======================================+");
            System.out.println("|  1. Register                         |");
            System.out.println("|  2. Login                            |");
            System.out.println("|  3. Exit                             |");
            System.out.println("+======================================+");
            int choice = getIntegerInput("Enter your choice: ");

            if (choice == 1) register();
            else if (choice == 2) {
                User loggedInUser = login();
                if (loggedInUser != null) {
                    currentUser = loggedInUser;
                    if (loggedInUser.getRole().equals("ADMIN")) adminMenu();
                    else userMenu();
                    currentUser = null;
                }
            } else if (choice == 3) {
                System.out.println(GREEN + BOLD + "\nThank you for using our Car Rental System!" + RESET);
                return;
            } else System.out.println(RED + "Invalid option. Select 1 to 3." + RESET);
        }
    }

    public void adminMenu() {
        while (true) {
            System.out.println("\n+======================================+");
            System.out.println("|              "+YELLOW+BOLD+"ADMIN MENU"+RESET+"              |");
            System.out.println("+======================================+" + RESET);
            System.out.println("|  1. Add a Car                        |");
            System.out.println("|  2. View All Cars                    |");
            System.out.println("|  3. View Rental History              |");
            System.out.println("|  4. Return a Car                     |");
            System.out.println("|  5. Logout                           |");
            System.out.println("+======================================+");
            int choice = getIntegerInput("Enter your choice: ");
            if (choice == 1) addNewCar();
            else if (choice == 2) viewAllCars();
            else if (choice == 3) rentHistory();
            else if (choice == 4) returnCar();
            else if (choice == 5) {
                System.out.println(YELLOW + "Admin logged out successfully." + RESET);
                break;
            } else System.out.println(RED + "Invalid option. Select 1 to 5." + RESET);
        }
    }

    public void userMenu() {
        while (true) {
            System.out.println("\n+======================================+");
            System.out.println("|               "+YELLOW+BOLD+"USER MENU"+RESET+"              |");
            System.out.println("+======================================+");
            System.out.println("|  1. Rent a Car                       |");
            System.out.println("|  2. Return a Car                     |");
            System.out.println("|  3. View Available Cars              |");
            System.out.println("|  4. Logout                           |" );
            System.out.println("+======================================+");
            int choice = getIntegerInput("Enter your choice: ");
            if (choice == 1) rentCar();
            else if (choice == 2) returnCar();
            else if (choice == 3) viewAllCars();
            else if (choice == 4) {
                System.out.println(YELLOW + "User logged out successfully." + RESET);
                break;
            } 
            else {
                System.out.println(RED + "Invalid option. Select 1 to 4." + RESET);
            }
        }
    }

    public void addNewCar() {
        System.out.println("\n+======================================+");
        System.out.println("|               "+YELLOW+BOLD+"ADD CAR"+RESET+"                |");
        System.out.println("+======================================+");
        String carId;
        while (true) {
            System.out.print("Enter Car ID: ");
            carId = sc.next().trim();
            boolean exists = false;
            for (Car car : cars) {
                if (car.getCarId().equalsIgnoreCase(carId)) {
                    exists = true;
                    break;
                }
            }
            if (!carId.isEmpty() && !exists) break;
            System.out.println(RED + (exists ? "Car ID already exists." : "Car ID cannot be empty.") + " Try again." + RESET);
        }

        String brand;
        while (true) {
            System.out.print("Enter Brand: ");
            brand = sc.next().trim();
            if (brand.matches("[A-Za-z][A-Za-z ]*")) break;
            System.out.println(RED + "Enter a valid brand name." + RESET);
        }
        System.out.print("Enter Model: ");
        String model = sc.next().trim();
        double price = getDoubleInput("Enter Price Per Day: ");

        addCar(new Car(carId, brand, model, price));
        System.out.println(GREEN + BOLD + "Car added successfully!" + RESET);
    }

    public void viewAllCars() {
        System.out.println("\n=========="+YELLOW+BOLD+" CAR INVENTORY "+RESET+"==========");
        System.out.printf("%-10s %-15s %-18s %-12s %-12s%n","CAR ID", "BRAND", "MODEL", "PRICE/DAY", "STATUS"+RESET);
        for (Car car : cars) {
            String status = car.isAvailable() ? "Available" : "Rented";
            System.out.printf("%-10s %-15s %-18s Rs.%-9.2f %-12s%n",
                    car.getCarId(), car.getBrand(), car.getModel(), car.getPricePerday(), status);
        }
    }

    public void menu(){
        while(true){
            System.out.println(RED + "\n+" + RESET + "--------------------------------------" + RED + "+" + RESET);
            System.out.println("|    " + YELLOW + BOLD + "      CAR RENTAL SYSTEM" + RESET + "           |");
            System.out.println("|     "+ YELLOW + BOLD +"     DRIVE YOUR JOURNEY "+RESET+"         |");
            System.out.println(RED + "+" + RESET + "--------------------------------------" + RED + "+" + RESET);
            System.out.println("|    [1]  Rent a Car                   |");
            System.out.println("|    [2]  Return a Car                 |");
            System.out.println("|    [3]  Display Rent History         |");
            System.out.println("|    [4]  Exit                         |");
            System.out.println(RED + "+" + RESET + "--------------------------------------" + RED + "+" + RESET);
            int choice=getIntegerInput("\nEnter Your Choice: ");
            if(choice==1){
                rentCar();
            }
            else if(choice==2){
                returnCar();
            }
            else if(choice==3){
                rentHistory();
            }
            else if(choice==4){
                System.out.println(GREEN+BOLD+"\n=== THANK YOU FOR USING OUR CAR RENTAL SYSTEM ==="+RESET);
                return;
            }
            else{
                System.out.println(RED+"\nInvalid option please enter the option from the menu"+RESET);
            }
        }
    }
}
public class Main {
    public static void main(String[] args) {
        CarRentalSystem carRentalSystem=new CarRentalSystem();

        // MERCEDES
        //here addCar() method used to send the car object into the carrentalsystem class to add the car objects into the arraylist
        carRentalSystem.addCar(new Car("ME101", "Mercedes", "C-Class", 6000));
        carRentalSystem.addCar(new Car("ME102", "Mercedes", "E-Class", 8000));
        carRentalSystem.addCar(new Car("ME103", "Mercedes", "S-Class", 12000));
        carRentalSystem.addCar(new Car("ME104", "Mercedes", "GLA    ", 5500));
        carRentalSystem.addCar(new Car("ME105", "Mercedes", "G-Wagon", 9000));

        // BMW
        carRentalSystem.addCar(new Car("B101", "BMW", "X1      ", 4000));
        carRentalSystem.addCar(new Car("B102", "BMW", "X3      ", 5000));
        carRentalSystem.addCar(new Car("B103", "BMW", "X5      ", 6500));
        carRentalSystem.addCar(new Car("B104", "BMW", "3 Series", 4500));
        carRentalSystem.addCar(new Car("B105", "BMW", "5 Series", 6000));

        // TOYOTA
        carRentalSystem.addCar(new Car("T101", "Toyota", "Innova       ", 2500));
        carRentalSystem.addCar(new Car("T102", "Toyota", "Fortuner     ", 3500));
        carRentalSystem.addCar(new Car("T103", "Toyota", "Camry        ", 3000));
        carRentalSystem.addCar(new Car("T104", "Toyota", "Glanza       ", 1800));
        carRentalSystem.addCar(new Car("T105", "Toyota", "Urban Cruiser", 2200));

        //MAHINDRA
        carRentalSystem.addCar(new Car("M101", "Mahindra", "Thar   ", 3000));
        carRentalSystem.addCar(new Car("M102", "Mahindra", "XUV700 ", 3500));
        carRentalSystem.addCar(new Car("M103", "Mahindra", "Scorpio", 2800));
        carRentalSystem.addCar(new Car("M104", "Mahindra", "XUV300 ", 2000));
        carRentalSystem.addCar(new Car("M105", "Mahindra", "Bolero ", 1800));

        // Hyundai
        carRentalSystem.addCar(new Car("HY101", "Hyundai", "Creta ", 2200));
        carRentalSystem.addCar(new Car("HY102", "Hyundai", "Venue ", 1800));
        carRentalSystem.addCar(new Car("HY103", "Hyundai", "i20   ", 1500));
        carRentalSystem.addCar(new Car("HY104", "Hyundai", "Verna 1", 2000));
        carRentalSystem.addCar(new Car("HY105", "Hyundai", "Tucson", 3500));
        carRentalSystem.start();
       
    }
    
}