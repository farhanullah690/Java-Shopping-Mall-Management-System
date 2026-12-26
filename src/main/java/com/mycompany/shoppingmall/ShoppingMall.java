
package com.mycompany.shoppingmall;
import java.util.*;
import java.io.*;
abstract class MemberModule {
    abstract void select();
    abstract void ShowRecords();
    abstract void ShowDetails();
}

class MemberManagement extends MemberModule {

    Scanner s;
    String[] names = new String[100];
    int[] ids = new int[100];
    int member = 0;

    MemberManagement(Scanner s) {
        this.s = s;
    }

    @Override
    void select() {
        System.out.println("1: Add New Member");
        System.out.println("2: Check Member Records");
        System.out.println("3: Check Member Details");
        System.out.println("Enter Your Choice:");

        int ch = s.nextInt();
        s.nextLine();

        if (ch == 1) {
            addMember();
        }
        else if (ch == 2) {
            ShowRecords();
        }
        else if (ch == 3) {
            ShowDetails();
        }
        else {
            System.out.println("Wrong Choice");
        }
    }

    void addMember() {
        if (member == 100) {
            System.out.println("Member Limit Reached");
            return;
        }

        System.out.println("Enter Member Name:");
        names[member] = s.nextLine();

        System.out.println("Enter Member Id:");
        ids[member] = s.nextInt();

        member++;

        System.out.println("Member Added Successfully");
    }

    @Override
    void ShowRecords() {
        if (member == 0) {
            System.out.println("No Members Found");
        }

        for (int i = 0; i < member; i++) {
            System.out.println("Member Name: " + names[i]);
            System.out.println("Member Id: " + ids[i]);
            System.out.println("------------------");
        }
    }

    @Override
    void ShowDetails() {
        System.out.println("Enter Member Id:");
        int search = s.nextInt();

        for (int i = 0; i < member; i++) {
            if (ids[i] == search) {
                System.out.println("Member Name: " + names[i]);
                System.out.println("Member Id: " + ids[i]);
                return;
            }
        }

        System.out.println("Member Not Found");
    }
}
interface IManageable {
    void showRecords();
    void searchShop();
    void updateShop();
    void shopM();
}

abstract class MallEntity {
    protected int id;
    protected String Name;

    abstract void getInput();
    abstract void Display();
}

class Shop extends MallEntity implements IManageable {

    Scanner s;

    private String shopType;
    private String shopLocation;
    private String ownerName;
    private double shopRent;

    Shop(Scanner s) {
        this.s = s;
    }

    @Override
    public void shopM() {
        System.out.println("1: Add / Update Shop");
        System.out.println("2: Show Shop Records");
        System.out.println("3: Search Shop");
        System.out.println("Enter Your Choice:");

        int ch = s.nextInt();
        s.nextLine();

        if (ch == 1) {
            getInput();
        }
        else if (ch == 2) {
            showRecords();
        }
        else if (ch == 3) {
            searchShop();
        }
        else {
            System.out.println("Wrong Choice");
        }
    }

    @Override
    public void getInput() {
        System.out.println("Enter Shop Id:");
        id = s.nextInt();
        s.nextLine();

        System.out.println("Enter Shop Name:");
        Name = s.nextLine();

        System.out.println("Enter Shop Type:");
        shopType = s.nextLine();

        System.out.println("Enter Shop Location:");
        shopLocation = s.nextLine();

        System.out.println("Enter Owner Name:");
        ownerName = s.nextLine();

        System.out.println("Enter Shop Rent:");
        shopRent = s.nextDouble();
        s.nextLine();

        System.out.println("Shop Added Successfully");
    }

    @Override
    void Display() {
        System.out.println("Shop Id: " + id);
        System.out.println("Shop Name: " + Name);
        System.out.println("Shop Type: " + shopType);
        System.out.println("Shop Location: " + shopLocation);
        System.out.println("Owner Name: " + ownerName);
        System.out.println("Shop Rent: " + shopRent);
    }

    @Override
    public void showRecords() {
        if (Name == null || Name.isEmpty()) {
            System.out.println("No Shop Found");
        }
        else {
            Display();
        }
    }

    @Override
    public void searchShop() {
        System.out.println("Enter Shop Id:");
        int search = s.nextInt();

        if (id == search && Name != null && !Name.isEmpty()) {
            System.out.println("Shop Found");
            Display();
        }
        else {
            System.out.println("Shop Not Found");
        }
    }

    @Override
    public void updateShop() {
        getInput();
    }
}
class Product {

    int id;
    String name;
    String category;
    double price;
    int quantity;

    Product(int id, String name, String category,
            double price, int quantity) {

        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
    }

    void Display() {
        System.out.println("Product Id: " + id);
        System.out.println("Product Name: " + name);
        System.out.println("Category: " + category);
        System.out.println("Price: " + price);
        System.out.println("Quantity: " + quantity);
    }
}

class ProductManagement {

    Scanner s;
    ArrayList<Product> products = new ArrayList<>();

    ProductManagement(Scanner s) {
        this.s = s;
    }

    void productM() {
        System.out.println("1: Add New Product");
        System.out.println("2: Show Product Records");
        System.out.println("3: Search Product");
        System.out.println("4: Update Product");
        System.out.println("Enter Your Choice:");

        int ch = s.nextInt();
        s.nextLine();

        if (ch == 1) {
            addProduct();
        }
        else if (ch == 2) {
            showRecords();
        }
        else if (ch == 3) {
            searchProduct();
        }
        else if (ch == 4) {
            updateProduct();
        }
        else {
            System.out.println("Wrong Choice");
        }
    }

    void addProduct() {
        System.out.println("Enter Product Id:");
        int id = s.nextInt();
        s.nextLine();

        System.out.println("Enter Product Name:");
        String name = s.nextLine();

        System.out.println("Enter Category:");
        String category = s.nextLine();

        System.out.println("Enter Price:");
        double price = s.nextDouble();

        System.out.println("Enter Quantity:");
        int quantity = s.nextInt();

        Product p = new Product(id, name, category, price, quantity);

        products.add(p);

        System.out.println("Product Added Successfully");
    }

    void showRecords() {
        if (products.isEmpty()) {
            System.out.println("No Products Found");
        }

        for (Product p : products) {
            p.Display();
            System.out.println("------------------");
        }
    }

    Product findProduct(int id) {
        for (Product p : products) {
            if (p.id == id) {
                return p;
            }
        }

        return null;
    }

    void searchProduct() {
        System.out.println("Enter Product Id:");
        int id = s.nextInt();

        Product p = findProduct(id);

        if (p != null) {
            p.Display();
        }
        else {
            System.out.println("Product Not Found");
        }
    }

    void updateProduct() {
        System.out.println("Enter Product Id to Update:");
        int id = s.nextInt();
        s.nextLine();

        Product p = findProduct(id);

        if (p == null) {
            System.out.println("Product Not Found");
            return;
        }

        System.out.println("Enter New Product Name:");
        p.name = s.nextLine();

        System.out.println("Enter New Category:");
        p.category = s.nextLine();

        System.out.println("Enter New Price:");
        p.price = s.nextDouble();

        System.out.println("Enter New Quantity:");
        p.quantity = s.nextInt();

        System.out.println("Product Updated Successfully");
    }
}
class ShoppingManagement {

    Scanner s;
    String file = "PurchaseRecords.txt";

    ShoppingManagement(Scanner s) {
        this.s = s;
    }

    void shoppingM() {
        System.out.println("1: Make New Purchase");
        System.out.println("2: Show Purchase Records");
        System.out.println("Enter Your Choice:");

        int ch = s.nextInt();
        s.nextLine();

        if (ch == 1) {
            purchase();
        }
        else if (ch == 2) {
            showRecords();
        }
        else {
            System.out.println("Wrong Choice");
        }
    }

    void purchase() {
        try {
            System.out.println("Enter Member Id:");
            int memberId = s.nextInt();

            System.out.println("Enter Product Id:");
            int productId = s.nextInt();

            s.nextLine();

            System.out.println("Enter Product Name:");
            String name = s.nextLine();

            System.out.println("Enter Quantity:");
            int quantity = s.nextInt();

            System.out.println("Enter Price:");
            double price = s.nextDouble();

            double total = quantity * price;

            FileWriter fw = new FileWriter(file, true);
            BufferedWriter bw = new BufferedWriter(fw);

            bw.write("Member Id: " + memberId);
            bw.newLine();

            bw.write("Product Id: " + productId);
            bw.newLine();

            bw.write("Product Name: " + name);
            bw.newLine();

            bw.write("Quantity: " + quantity);
            bw.newLine();

            bw.write("Price: " + price);
            bw.newLine();

            bw.write("Total: " + total);
            bw.newLine();

            bw.write("---------------------");
            bw.newLine();

            bw.close();

            System.out.println("Purchase Saved Successfully");
            System.out.println("Total Bill: " + total);
        }
        catch (IOException e) {
            System.out.println("File Error: " + e.getMessage());
        }
    }

    void showRecords() {
        try {
            File f = new File(file);

            if (!f.exists()) {
                System.out.println("No Purchase Records Found");
                return;
            }

            Scanner fs = new Scanner(f);

            while (fs.hasNextLine()) {
                System.out.println(fs.nextLine());
            }

            fs.close();
        }
        catch (IOException e) {
            System.out.println("File Error");
        }
    }
}
class EmployeeManagement {

    Scanner s;

    int[] ids = new int[100];
    String[] names = new String[100];
    String[] positions = new String[100];
    double[] salaries = new double[100];

    int employee = 0;

    EmployeeManagement(Scanner s) {
        this.s = s;
    }

    void employeeM() {
        System.out.println("1: Add New Employee");
        System.out.println("2: Show Employee Records");
        System.out.println("3: Search Employee");
        System.out.println("4: Update Employee");
        System.out.println("Enter Your Choice:");

        int ch = s.nextInt();
        s.nextLine();

        if (ch == 1) {
            addEmployee();
        }
        else if (ch == 2) {
            showRecords();
        }
        else if (ch == 3) {
            searchEmployee();
        }
        else if (ch == 4) {
            updateEmployee();
        }
        else {
            System.out.println("Wrong Choice");
        }
    }

    void addEmployee() {
        if (employee == 100) {
            System.out.println("Employee Limit Reached");
            return;
        }

        System.out.println("Enter Employee Id:");
        ids[employee] = s.nextInt();
        s.nextLine();

        System.out.println("Enter Employee Name:");
        names[employee] = s.nextLine();

        System.out.println("Enter Position:");
        positions[employee] = s.nextLine();

        System.out.println("Enter Salary:");
        salaries[employee] = s.nextDouble();

        employee++;

        System.out.println("Employee Added Successfully");
    }

    void showRecords() {
        if (employee == 0) {
            System.out.println("No Employees Found");
        }

        for (int i = 0; i < employee; i++) {
            System.out.println("Employee Id: " + ids[i]);
            System.out.println("Name: " + names[i]);
            System.out.println("Position: " + positions[i]);
            System.out.println("Salary: " + salaries[i]);
            System.out.println("------------------");
        }
    }

    void searchEmployee() {
        System.out.println("Enter Employee Id:");
        int search = s.nextInt();

        for (int i = 0; i < employee; i++) {
            if (ids[i] == search) {
                System.out.println("Employee Name: " + names[i]);
                System.out.println("Position: " + positions[i]);
                System.out.println("Salary: " + salaries[i]);
                return;
            }
        }

        System.out.println("Employee Not Found");
    }

    void updateEmployee() {
        System.out.println("Enter Employee Id to Update:");
        int search = s.nextInt();
        s.nextLine();

        for (int i = 0; i < employee; i++) {
            if (ids[i] == search) {
                System.out.println("Enter New Name:");
                names[i] = s.nextLine();

                System.out.println("Enter New Position:");
                positions[i] = s.nextLine();

                System.out.println("Enter New Salary:");
                salaries[i] = s.nextDouble();

                System.out.println("Employee Updated Successfully");
                return;
            }
        }

        System.out.println("Employee Not Found");
    }
}
class BillManagement {

    Scanner s;

    int[] billIds = new int[100];
    int[] memberIds = new int[100];
    double[] amounts = new double[100];
    String[] paymentMethods = new String[100];

    int bill = 0;

    BillManagement(Scanner s) {
        this.s = s;
    }

    void billM() {
        System.out.println("1: Generate New Bill");
        System.out.println("2: Show Bill Records");
        System.out.println("3: Search Bill");
        System.out.println("4: Update Payment Method");
        System.out.println("Enter Your Choice:");

        int ch = s.nextInt();
        s.nextLine();

        if (ch == 1) {
            generateBill();
        }
        else if (ch == 2) {
            showRecords();
        }
        else if (ch == 3) {
            searchBill();
        }
        else if (ch == 4) {
            updatePayment();
        }
        else {
            System.out.println("Wrong Choice");
        }
    }

    void generateBill() {
        if (bill == 100) {
            System.out.println("Bill Limit Reached");
            return;
        }

        System.out.println("Enter Bill Id:");
        billIds[bill] = s.nextInt();

        System.out.println("Enter Member Id:");
        memberIds[bill] = s.nextInt();

        System.out.println("Enter Total Amount:");
        amounts[bill] = s.nextDouble();
        s.nextLine();

        System.out.println("Enter Payment Method:");
        paymentMethods[bill] = s.nextLine();

        System.out.println("Bill Generated Successfully");

        DisplayBill(bill);

        bill++;
    }

    void DisplayBill(int i) {
        System.out.println("Bill Id: " + billIds[i]);
        System.out.println("Member Id: " + memberIds[i]);
        System.out.println("Total Amount: " + amounts[i]);
        System.out.println("Payment Method: " + paymentMethods[i]);
    }

    void showRecords() {
        if (bill == 0) {
            System.out.println("No Bills Found");
        }

        for (int i = 0; i < bill; i++) {
            DisplayBill(i);
            System.out.println("------------------");
        }
    }

    void searchBill() {
        System.out.println("Enter Bill Id:");
        int search = s.nextInt();

        for (int i = 0; i < bill; i++) {
            if (billIds[i] == search) {
                DisplayBill(i);
                return;
            }
        }

        System.out.println("Bill Not Found");
    }

    void updatePayment() {
        System.out.println("Enter Bill Id:");
        int search = s.nextInt();
        s.nextLine();

        for (int i = 0; i < bill; i++) {
            if (billIds[i] == search) {
                System.out.println("Enter New Payment Method:");
                paymentMethods[i] = s.nextLine();

                System.out.println("Payment Method Updated");
                return;
            }
        }
       System.out.println("Bill Not Found");
    }
}
public class ShoppingMall {

    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);

        MemberModule member = new MemberManagement(s);
        IManageable shop = new Shop(s);

        ProductManagement product = new ProductManagement(s);
        ShoppingManagement shopping = new ShoppingManagement(s);
        EmployeeManagement employee = new EmployeeManagement(s);
        BillManagement bill = new BillManagement(s);

        int key = 1;

        while (key != 0) {

            System.out.println("\n====== SHOPPING MALL MANAGEMENT SYSTEM ======");
            System.out.println("1. Member Management");
            System.out.println("2. Shop Management");
            System.out.println("3. Product Management");
            System.out.println("4. Shopping / Purchase");
            System.out.println("5. Employee Management");
            System.out.println("6. Bill / Payment Management");
            System.out.println("0. Exit");
            System.out.println("Enter Your Choice:");

            int choice = s.nextInt();

            if (choice == 1) {
                int c = 1;

                while (c != 0) {
                    member.select();

                    System.out.println("Press 0 for Exit Module");
                    System.out.println("Press any other number for Menu Again");

                    c = s.nextInt();
                }
            }
            else if (choice == 2) {
                int c = 1;

                while (c != 0) {
                    shop.shopM();

                    System.out.println("Press 0 for Exit Module");
                    System.out.println("Press any other number for Menu Again");

                    c = s.nextInt();
                }
            }
            else if (choice == 3) {
                int c = 1;

                while (c != 0) {
                    product.productM();

                    System.out.println("Press 0 for Exit Module");
                    System.out.println("Press any other number for Menu Again");

                    c = s.nextInt();
                }
            }
            else if (choice == 4) {
                int c = 1;

                while (c != 0) {
                    shopping.shoppingM();

                    System.out.println("Press 0 for Exit Module");
                    System.out.println("Press any other number for Menu Again");

                    c = s.nextInt();
                }
            }
            else if (choice == 5) {
                int c = 1;

                while (c != 0) {
                    employee.employeeM();

                    System.out.println("Press 0 for Exit Module");
                    System.out.println("Press any other number for Menu Again");

                    c = s.nextInt();
                }
            }
            else if (choice == 6) {
                int c = 1;

                while (c != 0) {
                    bill.billM();

                    System.out.println("Press 0 for Exit Module");
                    System.out.println("Press any other number for Menu Again");

                    c = s.nextInt();
                }
            }
            else if (choice == 0) {
                System.out.println("Program Exited Successfully");
                break;
            }
            else {
                System.out.println("You Entered a Wrong Number");
            }

            System.out.println("Press 0 for Exit Program");
            System.out.println("Press any other number for Main Menu");

            key = s.nextInt();
        }

        s.close();
    }
}
