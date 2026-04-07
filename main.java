WEEK 1 ASSIGNMENT
TASK ONE:UNITS OFFERED

public class Units {
    public static void main(String[] args) {
        // Display header
        System.out.println("Units Offered This Semester:");

        // Display list of units
        System.out.println("1. Introduction to Programming");
        System.out.println("2. Data Structures");
        System.out.println("3. Computer Networks");
        System.out.println("4. Database Systems");
        System.out.println("5. Software Engineering");
    }
}

TASK TWO:PROGRAM WITH USER INPUT

import java.util.Scanner;

public class UserInput {
    public static void main(String[] args) {
        // Create Scanner object for input
        Scanner scanner = new Scanner(System.in);

        // Declare variables
        float height;
        double bankBalance;
        String phoneNumber;

        // Prompt user for height
        System.out.print("Enter your height (in meters or centimeters): ");
        height = scanner.nextFloat();

        // Prompt user for bank balance
        System.out.print("Enter your bank balance (in Kenya Shillings): ");
        bankBalance = scanner.nextDouble();

        // Consume leftover newline
        scanner.nextLine();

        // Prompt user for phone number
        System.out.print("Enter your phone number: ");
        phoneNumber = scanner.nextLine();

        // Display the entered information
        System.out.println("\n--- User Details ---");
        System.out.println("Height: " + height);
        System.out.println("Bank Balance: KES " + bankBalance);
        System.out.println("Phone Number: " + phoneNumber);

        // Close scanner
        scanner.close();
    }
}

WEEK 2 ASSIGNMENT
TASK ONE:CYLINDER VOLUME AND SURFACE AREA
import java.util.Scanner;

public class Cylinder {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Declare variables
        double radius, height, volume, surfaceArea;

        // Prompt user input
        System.out.print("Enter the radius of the cylinder: ");
        radius = scanner.nextDouble();

        System.out.print("Enter the height of the cylinder: ");
        height = scanner.nextDouble();

        // Calculate volume
        volume = Math.PI * radius * radius * height;

        // Calculate surface area
        surfaceArea = (2 * Math.PI * radius * radius) + (2 * Math.PI * radius * height);

        // Display results
        System.out.println("\n--- Cylinder Results ---");
        System.out.println("Volume: " + volume);
        System.out.println("Surface Area: " + surfaceArea);

        scanner.close();
    }
}

TASK TWO:BANK LOAN PROGRAM

import java.util.Scanner;

public class BankLoan {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Variables
        int age;
        double income;

        // Input from user
        System.out.print("Enter your age: ");
        age = scanner.nextInt();

        System.out.print("Enter your annual income (in KES): ");
        income = scanner.nextDouble();

        // Decision logic
        if (age >= 21 && income >= 21000) {
            System.out.println("Congratulations, you qualify for a loan.");
        } else {
            System.out.println("Unfortunately, we are unable to offer you a loan at this time.");
        }

        scanner.close();
    }
}

TASK THREE:COMPOUND INTEREST PROGRAM

import java.util.Scanner;

public class CompoundInterest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double principal, rate, time, amount, compoundInterest;

        // Input
        System.out.print("Enter principal amount: ");
        principal = scanner.nextDouble();

        System.out.print("Enter rate (%): ");
        rate = scanner.nextDouble();

        System.out.print("Enter time (years): ");
        time = scanner.nextDouble();

        // Calculate amount
        amount = principal * Math.pow((1 + rate / 100), time);

        // Compound interest
        compoundInterest = amount - principal;

        // Output
        System.out.println("\nCompound Interest: " + compoundInterest);

        scanner.close();
    }
}

WEEK 3 ASSIGNMENT
TASK ONE:EXAM ELIGIBILITY

import java.util.Scanner;

public class ExamEligibility {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double attendance;
        double averageMarks;

        // Input
        System.out.print("Enter attendance percentage: ");
        attendance = scanner.nextDouble();

        System.out.print("Enter average marks: ");
        averageMarks = scanner.nextDouble();

        // Check eligibility
        if (attendance >= 75 && averageMarks >= 40) {
            System.out.println("Eligible for final exams.");
        } else {
            System.out.println("Not eligible.");
        }

        scanner.close();
    }
}

TASK TWO:WATER BILL CALCULATOR

import java.util.Scanner;

public class WaterBill {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int units;
        double bill;

        // Input
        System.out.print("Enter water units consumed: ");
        units = scanner.nextInt();

        // Calculate bill
        if (units <= 30) {
            bill = units * 20;
        } else if (units <= 60) {
            bill = units * 25;
        } else {
            bill = units * 30;
        }

        // Output with 2 decimal places
        System.out.printf("Total water bill: %.2f KES\n", bill);

        scanner.close();
    }
}

TASK THREE:MOBILE DATA BUNDLE PURCHASE

import java.util.Scanner;

public class DataBundle {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int choice;

        // Display menu
        System.out.println("Select data bundle:");
        System.out.println("1. 100MB @ 50 KES");
        System.out.println("2. 500MB @ 200 KES");
        System.out.println("3. 1GB @ 350 KES");
        System.out.println("4. 2GB @ 600 KES");

        // Input
        System.out.print("Enter your choice (1-4): ");
        choice = scanner.nextInt();

        // Switch logic
        switch (choice) {
            case 1:
                System.out.println("You selected 100MB. Cost = 50 KES");
                break;
            case 2:
                System.out.println("You selected 500MB. Cost = 200 KES");
                break;
            case 3:
                System.out.println("You selected 1GB. Cost = 350 KES");
                break;
            case 4:
                System.out.println("You selected 2GB. Cost = 600 KES");
                break;
            default:
                System.out.println("Invalid choice");
        }

        scanner.close();
    }
}

WEEK FOUR ASSIGNMENT
TASK ONE:FOR LOOP(100 TO 50)

public class ForLoopNumbers {
    public static void main(String[] args) {

        // Loop from 100 down to 50
        for (int i = 100; i >= 50; i--) {
            System.out.println(i);
        }
    }
}

TASK TWO:ATM WITHDRAWAL

import java.util.Scanner;

public class ATMWithdrawal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double balance;

        // Initial balance
        System.out.print("Enter initial account balance: ");
        balance = scanner.nextDouble();

        // Loop while balance > 0
        while (balance > 0) {
            System.out.print("Enter amount to withdraw: ");
            double withdrawal = scanner.nextDouble();

            balance -= withdrawal;

            System.out.println("Remaining balance: " + balance);
        }

        System.out.println("Account balance is zero or negative. No more withdrawals allowed.");

        scanner.close();
    }
}

TASK THREE: NUMBER GUESSING GAME

import java.util.Scanner;
import java.util.Random;

public class GuessingGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int secretNumber = random.nextInt(20) + 1; // 1 to 20
        int guess = 0;
        int attempts = 0;

        // Loop until correct guess
        while (guess != secretNumber) {
            System.out.print("Enter your guess (1-20): ");
            guess = scanner.nextInt();
            attempts++;

            if (guess > secretNumber) {
                System.out.println("Too high!");
            } else if (guess < secretNumber) {
                System.out.println("Too low!");
            } else {
                System.out.println("Congratulations!");
            }
        }

        // Show attempts
        System.out.println("You guessed the number in " + attempts + " attempts.");

        scanner.close();
    }
}

TASK FOUR:PASSWORD SYSTEM

import java.util.Scanner;

public class PasswordSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String password;

        // Do-while ensures at least one attempt
        do {
            System.out.print("Enter password: ");
            password = scanner.nextLine();

            if (!password.equals("1234")) {
                System.out.println("Incorrect password. Try again.");
            }

        } while (!password.equals("1234"));

        System.out.println("Access Granted");

        scanner.close();
    }
}

WEEK FIVE ASSIGNMENT
TASK ONE:ELECTRICBILL

import java.util.Scanner;

public class ElectricBill {

    public static double calculateElectricBill(int units) {
        double bill;

        if (units <= 100) {
            bill = units * 10;
        } else if (units <= 200) {
            bill = (100 * 10) + ((units - 100) * 15);
        } else {
            bill = (100 * 10) + (100 * 15) + ((units - 200) * 20);
        }

        return bill;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter units consumed: ");
        int units = scanner.nextInt();

        double total = calculateElectricBill(units);
        System.out.println("Total Bill: KSh. " + total);

        scanner.close();
    }
}

TASK TWO:FARE CALCULATOR

import java.util.Scanner;

public class FareCalculator {

    public static double calculateFare(double distance) {
        return distance * 50;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter distance (km): ");
        double distance = scanner.nextDouble();

        System.out.println("Total Fare: KSh. " + calculateFare(distance));

        scanner.close();
    }
}

TASK THREE:TEMPARATURE CONVERTER

import java.util.Scanner;

public class FareCalculator {

    public static double calculateFare(double distance) {
        return distance * 50;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter distance (km): ");
        double distance = scanner.nextDouble();

        System.out.println("Total Fare: KSh. " + calculateFare(distance));

        scanner.close();
    }
}

WEEK SIX ASSIGNMENT
TASK ONE:HOTEL SYSTEMS

import java.util.Scanner;
import java.util.Random;

public class HotelSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        // -------- 1D ARRAY --------
        double[] revenue = new double[7];
        double total = 0;

        System.out.println("Enter revenue for 7 days:");
        for (int i = 0; i < 7; i++) {
            revenue[i] = scanner.nextDouble();
            total += revenue[i];
        }

        System.out.println("Total Weekly Revenue: " + total);
        System.out.println("Average Daily Revenue: " + (total / 7));

        // -------- 2D ARRAY --------
        int[][] occupancy = new int[5][10];

        System.out.println("\nRoom Occupancy Per Floor:");
        for (int i = 0; i < 5; i++) {
            int occupied = 0;

            for (int j = 0; j < 10; j++) {
                occupancy[i][j] = random.nextInt(2);
                if (occupancy[i][j] == 1) occupied++;
            }

            System.out.println("Floor " + (i + 1) + 
                " → Occupied: " + occupied + 
                ", Vacant: " + (10 - occupied));
        }

        // -------- 3D ARRAY --------
        int[][][] chain = new int[3][5][10];
        int totalOccupied = 0;

        for (int b = 0; b < 3; b++) {
            for (int f = 0; f < 5; f++) {
                for (int r = 0; r < 10; r++) {
                    chain[b][f][r] = random.nextInt(2);
                    if (chain[b][f][r] == 1) totalOccupied++;
                }
            }
        }

        System.out.println("\nTotal occupied rooms across all branches: " + totalOccupied);

        scanner.close();
    }
}

WEEK SEVEN ASSIGNMENT
TASK ONE:BORROWED BOOKS

import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class BorrowedBooks {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter book title: ");
        String title = scanner.nextLine();

        try {
            FileWriter writer = new FileWriter("borrowed_books.txt", true);
            writer.write(title + "\n");
            writer.close();

            System.out.println("Book title saved successfully.");
        } catch (IOException e) {
            System.out.println("Error writing to file.");
        }

        scanner.close();
    }
}

TASK TWO:STUDENT RESULTS

import java.io.*;

class Student implements Serializable {
    String name;
    String regNo;
    double marks;

    public Student(String name, String regNo, double marks) {
        this.name = name;
        this.regNo = regNo;
        this.marks = marks;
    }
}

public class StudentResults {
    public static void main(String[] args) {
        try {
            ObjectInputStream in = new ObjectInputStream(new FileInputStream("results.dat"));

            while (true) {
                Student s = (Student) in.readObject();
                System.out.println(s.name + " - " + s.marks);
            }

        } catch (EOFException e) {
            System.out.println("End of file reached.");
        } catch (Exception e) {
            System.out.println("Error reading file.");
        }
    }
}

TASK THREE:  SALES CALCULATOR 

import java.io.*;
import java.util.Scanner;

public class SalesCalculator {
    public static void main(String[] args) {
        double total = 0;

        try {
            Scanner file = new Scanner(new File("sales.txt"));

            while (file.hasNextDouble()) {
                total += file.nextDouble();
            }

            file.close();
            System.out.println("Total Sales: " + total);

        } catch (Exception e) {
            System.out.println("Error reading file.");
        }
    }
}

TASK FOUR:STUDENT REGESTRATION

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class StudentRegistration extends JFrame implements ActionListener {

    JTextField id, name, course, year;
    JComboBox<String> dept;
    JRadioButton male, female, other;
    JCheckBox hostel;
    JTextArea output;

    public StudentRegistration() {
        setTitle("Student Registration");
        setSize(400, 500);
        setLayout(new GridLayout(10,2));

        id = new JTextField();
        name = new JTextField();
        course = new JTextField();
        year = new JTextField();

        dept = new JComboBox<>(new String[]{"IT","Business","Engineering","Science"});

        male = new JRadioButton("Male");
        female = new JRadioButton("Female");
        other = new JRadioButton("Other");

        ButtonGroup bg = new ButtonGroup();
        bg.add(male); bg.add(female); bg.add(other);

        hostel = new JCheckBox("Hostel Required");

        JButton register = new JButton("Register");
        JButton clear = new JButton("Clear");

        output = new JTextArea();

        register.addActionListener(this);
        clear.addActionListener(this);

        add(new JLabel("ID")); add(id);
        add(new JLabel("Name")); add(name);
        add(new JLabel("Course")); add(course);
        add(new JLabel("Year")); add(year);
        add(new JLabel("Department")); add(dept);
        add(male); add(female);
        add(other); add(hostel);
        add(register); add(clear);
        add(new JScrollPane(output));

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getActionCommand().equals("Register")) {
            if (id.getText().isEmpty() || name.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Fill all fields!");
                return;
            }

            String gender = male.isSelected() ? "Male" :
                            female.isSelected() ? "Female" : "Other";

            output.setText("ID: " + id.getText() +
                    "\nName: " + name.getText() +
                    "\nCourse: " + course.getText() +
                    "\nYear: " + year.getText() +
                    "\nDept: " + dept.getSelectedItem() +
                    "\nGender: " + gender +
                    "\nHostel: " + (hostel.isSelected() ? "Yes":"No"));
        } else {
            id.setText(""); name.setText(""); output.setText("");
        }
    }

    public static void main(String[] args) {
        new StudentRegistration();
    }
}

TASK FIVE:CALCULATOR APP

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CalculatorApp extends JFrame implements ActionListener {

    JTextField display;
    double num1 = 0;
    String operator = "";

    public CalculatorApp() {
        setTitle("Calculator");
        setSize(300,400);
        setLayout(new BorderLayout());

        display = new JTextField();
        add(display, BorderLayout.NORTH);

        JPanel panel = new JPanel(new GridLayout(4,4));

        String[] buttons = {
            "7","8","9","/",
            "4","5","6","*",
            "1","2","3","-",
            "0",".","=","+"
        };

        for(String b : buttons){
            JButton btn = new JButton(b);
            btn.addActionListener(this);
            panel.add(btn);
        }

        JButton clear = new JButton("C");
        clear.addActionListener(e -> display.setText(""));

        add(panel, BorderLayout.CENTER);
        add(clear, BorderLayout.SOUTH);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();

        if ("+-*/".contains(cmd)) {
            num1 = Double.parseDouble(display.getText());
            operator = cmd;
            display.setText("");
        } else if (cmd.equals("=")) {
            double num2 = Double.parseDouble(display.getText());
            double result = 0;

            switch(operator){
                case "+": result = num1+num2; break;
                case "-": result = num1-num2; break;
                case "*": result = num1*num2; break;
                case "/":
                    if(num2==0){
                        display.setText("Error");
                        return;
                    }
                    result = num1/num2;
            }

            display.setText(String.valueOf(result));
        } else {
            display.setText(display.getText()+cmd);
        }
    }

    public static void main(String[] args) {
        new CalculatorApp();
    }
}

TASK SIX:BANK ACCOUNT

class BankAccount {
    private String accountNumber;
    private String accountHolder;
    private double balance;

    public BankAccount(String acc, String holder, double bal) {
        accountNumber = acc;
        accountHolder = holder;
        balance = bal;
    }

    public void deposit(double amount){ balance += amount; }
    public void withdraw(double amount){
        if(balance>=amount) balance-=amount;
    }
    public double checkBalance(){ return balance; }

    public void displayAccountInfo(){
        System.out.println(accountHolder+" - "+balance);
    }
}

public class MainBank {
    public static void main(String[] args) {
        BankAccount a = new BankAccount("1","John",1000);
        BankAccount b = new BankAccount("2","Jane",2000);

        a.deposit(500); a.withdraw(200);
        b.deposit(300); b.withdraw(100);

        a.displayAccountInfo();
        b.displayAccountInfo();
    }
}

TASK EIGHT:STUDENT SYSTEM

class Student {
    String id,name;
    int[] marks;

    public Student(String id,String name,int[] marks){
        this.id=id; this.name=name; this.marks=marks;
    }

    int total(){
        int sum=0;
        for(int m:marks) sum+=m;
        return sum;
    }

    double avg(){ return total()/5.0; }

    char grade(){
        double a=avg();
        if(a>=80) return 'A';
        if(a>=60) return 'B';
        if(a>=50) return 'C';
        return 'F';
    }
}

public class StudentSystem{
    public static void main(String[] args){
        Student s1=new Student("1","A",new int[]{80,70,90,85,88});
        Student s2=new Student("2","B",new int[]{60,50,55,65,70});
        Student s3=new Student("3","C",new int[]{40,45,50,35,30});

        Student[] arr={s1,s2,s3};

        Student best=s1;

        for(Student s:arr){
            System.out.println(s.name+" Avg:"+s.avg()+" Grade:"+s.grade());
            if(s.avg()>best.avg()) best=s;
        }

        System.out.println("Top Student: "+best.name);
    }
}

TASK NINE:LIBRARY BOOK SEARCH SYSTEM

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class LibrarySearch extends JFrame {
    JTextField searchField;
    JTable table;
    DefaultTableModel model;
    DefaultListModel<String> historyModel;

    String[][] books = {
        {"Java Basics","John","111","Available"},
        {"Data Structures","Mary","222","Issued"},
        {"Networks","Tom","333","Available"},
        {"DBMS","Ann","444","Available"},
        {"AI","Bob","555","Issued"},
        {"ML","Ken","666","Available"},
        {"OS","Lee","777","Available"},
        {"Security","Kim","888","Issued"},
        {"Web Dev","Max","999","Available"},
        {"Cloud","Sam","101","Available"}
    };

    public LibrarySearch() {
        setTitle("Library Search");
        setSize(600,400);
        setLayout(new BorderLayout());

        searchField = new JTextField();
        JButton searchBtn = new JButton("Search");

        JPanel top = new JPanel();
        top.add(searchField);
        top.add(searchBtn);

        add(top, BorderLayout.NORTH);

        model = new DefaultTableModel(new String[]{"Title","Author","ISBN","Status"},0);
        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        historyModel = new DefaultListModel<>();
        JList<String> history = new JList<>(historyModel);
        add(new JScrollPane(history), BorderLayout.EAST);

        searchBtn.addActionListener(e -> search());

        setVisible(true);
    }

    void search(){
        String query = searchField.getText().toLowerCase();
        model.setRowCount(0);
        historyModel.addElement(query);

        for(String[] b: books){
            if(b[0].toLowerCase().contains(query)){
                model.addRow(b);
            }
        }
    }

    public static void main(String[] args) {
        new LibrarySearch();
    }
}

TASK TEN:HOTEL BOOKING SYSTEM

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class HotelBooking extends JFrame {
    JTable table;
    String[][] rooms = new String[5][2];

    public HotelBooking(){
        setTitle("Hotel Booking System");
        setSize(600,400);

        JTabbedPane tabs = new JTabbedPane();

        // Booking Panel
        JPanel booking = new JPanel();
        booking.add(new JLabel("Name"));
        JTextField name = new JTextField(10);
        booking.add(name);

        JButton book = new JButton("Book Now");
        booking.add(book);

        tabs.add("Booking", booking);

        // Rooms Panel
        for(int i=0;i<5;i++){
            rooms[i][0]="Room "+(i+1);
            rooms[i][1]="Available";
        }

        table = new JTable(rooms,new String[]{"Room","Status"});
        tabs.add("Rooms", new JScrollPane(table));

        book.addActionListener(e->{
            rooms[0][1]="Booked";
            table.repaint();
            JOptionPane.showMessageDialog(this,"Booked!");
        });

        add(tabs);
        setVisible(true);
    }

    public static void main(String[] args) {
        new HotelBooking();
    }
}

TASK ELEVEN:QUIZ APP TIMER

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class QuizApp extends JFrame {
    int q=0, score=0, time=60;
    JLabel question, timer;
    JRadioButton[] options = new JRadioButton[4];
    ButtonGroup bg = new ButtonGroup();

    String[][] quiz = {
        {"2+2?","1","2","3","4","4"},
        {"Capital of Kenya?","Nairobi","Mombasa","Kisumu","Eldoret","Nairobi"},
        {"Java is?","Language","Animal","Car","Food","Language"},
        {"5*5?","10","20","25","30","25"},
        {"Sun rises from?","West","North","East","South","East"}
    };

    Timer t;

    public QuizApp(){
        setTitle("Quiz");
        setSize(400,300);
        setLayout(new GridLayout(7,1));

        question = new JLabel();
        timer = new JLabel("Time: 60");

        add(timer);
        add(question);

        for(int i=0;i<4;i++){
            options[i]=new JRadioButton();
            bg.add(options[i]);
            add(options[i]);
        }

        JButton next = new JButton("Next");
        add(next);

        next.addActionListener(e->nextQ());

        loadQ();

        t = new Timer(1000,e->{
            time--;
            timer.setText("Time: "+time);
            if(time==0) endQuiz();
        });
        t.start();

        setVisible(true);
    }

    void loadQ(){
        question.setText(quiz[q][0]);
        for(int i=0;i<4;i++){
            options[i].setText(quiz[q][i+1]);
        }
    }

    void nextQ(){
        for(JRadioButton b:options){
            if(b.isSelected() && b.getText().equals(quiz[q][5])){
                score++;
            }
        }
        bg.clearSelection();
        q++;

        if(q<quiz.length){
            loadQ();
        } else {
            endQuiz();
        }
    }

    void endQuiz(){
        t.stop();
        JOptionPane.showMessageDialog(this,"Score: "+score);
        System.exit(0);
    }

    public static void main(String[] args) {
        new QuizApp();
    }
}

TASK TWELVE:LIBRARY MANAGEMENT

class Book {
    String title, author, isbn;
    boolean issued;

    Book(String t,String a,String i){
        title=t; author=a; isbn=i; issued=false;
    }

    void issueBook(){ issued=true; }
    void returnBook(){ issued=false; }

    void display(){
        System.out.println(title+" "+(issued?"Issued":"Available"));
    }
}

class Library {
    Book[] books = new Book[10];
    int count=0;

    void addBook(Book b){ books[count++]=b; }

    void issueBook(String isbn){
        for(Book b:books){
            if(b!=null && b.isbn.equals(isbn)) b.issueBook();
        }
    }

    void returnBook(String isbn){
        for(Book b:books){
            if(b!=null && b.isbn.equals(isbn)) b.returnBook();
        }
    }

    void listAvailable(){
        for(Book b:books){
            if(b!=null && !b.issued) b.display();
        }
    }
}

public class LibrarySystem{
    public static void main(String[] args){
        Library lib=new Library();

        Book b1=new Book("Java","A","1");
        Book b2=new Book("DB","B","2");
        Book b3=new Book("OS","C","3");

        lib.addBook(b1); lib.addBook(b2); lib.addBook(b3);

        lib.issueBook("1");
        lib.returnBook("2");

        lib.listAvailable();
    }
}

TASK THIRTEEN:E-COMMERCE STORE
class Product {
    String id,name;
    double price;
    int qty;

    Product(String i,String n,double p,int q){
        id=i; name=n; price=p; qty=q;
    }

    void sell(int q){ if(qty>=q) qty-=q; }
    void restock(int q){ qty+=q; }

    void display(){
        System.out.println(name+" Qty:"+qty);
    }
}

class Store{
    Product[] p=new Product[10];
    int count=0;

    void add(Product pr){ p[count++]=pr; }

    void sell(String id,int q){
        for(Product pr:p){
            if(pr!=null && pr.id.equals(id)) pr.sell(q);
        }
    }

    void lowStock(){
        for(Product pr:p){
            if(pr!=null && pr.qty<10) pr.display();
        }
    }
}

public class StoreSystem{
    public static void main(String[] args){
        Store s=new Store();

        s.add(new Product("1","Phone",500,20));
        s.add(new Product("2","Laptop",1000,5));
        s.add(new Product("3","Mouse",20,8));
        s.add(new Product("4","Keyboard",30,15));

        s.sell("1",5);
        s.sell("2",2);

        s.lowStock();
    }
}

TASKFORTEEN:HOSPITAL SYSTEM
class Patient {
    String id,name,diagnosis;
    int age;
    boolean admitted;

    Patient(String i,String n,int a,String d){
        id=i; name=n; age=a; diagnosis=d; admitted=false;
    }

    void admit(){ admitted=true; }
    void discharge(){ admitted=false; }

    void updateDiagnosis(String d){ diagnosis=d; }

    void display(){
        if(admitted)
            System.out.println(name+" "+diagnosis);
    }
}

class Ward{
    Patient[] p=new Patient[20];
    int count=0;

    void admit(Patient pa){
        pa.admit();
        p[count++]=pa;
    }

    void discharge(String id){
        for(Patient pa:p){
            if(pa!=null && pa.id.equals(id)) pa.discharge();
        }
    }

    void list(){
        for(Patient pa:p){
            if(pa!=null) pa.display();
        }
    }
}

public class HospitalSystem{
    public static void main(String[] args){
        Ward w=new Ward();

        Patient p1=new Patient("1","John",30,"Flu");
        Patient p2=new Patient("2","Jane",25,"Malaria");
        Patient p3=new Patient("3","Tom",40,"Injury");
        Patient p4=new Patient("4","Ann",35,"Cold");

        w.admit(p1); w.admit(p2); w.admit(p3);

        w.discharge("2");
        p3.updateDiagnosis("Recovered");

        w.list();
    }
}




