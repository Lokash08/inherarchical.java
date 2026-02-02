// ================= QUESTION 1 =================
class Employee {
    void work() {
        System.out.println("Employee is working");
    }
}

interface Developer {
    void develop();
}

interface Tester {
    void test();
}

class TeamLead extends Employee implements Developer, Tester {
    public void develop() {
        System.out.println("TeamLead develops the application");
    }

    public void test() {
        System.out.println("TeamLead tests the application");
    }
}


// ================= QUESTION 2 =================
class Account {
    void accountDetails() {
        System.out.println("Displaying account details");
    }
}

interface Savings {
    void calculateInterest();
}

interface Current {
    void overdraftLimit();
}

class PremiumAccount extends Account implements Savings, Current {
    public void calculateInterest() {
        System.out.println("Interest calculated: 5% per year");
    }

    public void overdraftLimit() {
        System.out.println("Overdraft limit is Rs. 50,000");
    }
}


// ================= QUESTION 3 =================
class OrgUser {
    void login() {
        System.out.println("User logged in");
    }
}

class AdminUser extends OrgUser {
    void manageUsers() {
        System.out.println("Admin manages users");
    }
}

class Manager extends OrgUser {
    void manageTeam() {
        System.out.println("Manager manages team");
    }
}

class CustomerUser extends OrgUser {
    void placeOrder() {
        System.out.println("Customer places order");
    }
}


// ================= QUESTION 4 =================
class Notification {
    void send() {
        System.out.println("Sending notification");
    }
}

class EmailNotification extends Notification {
    void send() {
        System.out.println("Sending Email Notification");
    }
}

class SMSNotification extends Notification {
    void send() {
        System.out.println("Sending SMS Notification");
    }
}


// ================= QUESTION 5 (E-Commerce Hybrid) =================
class User {
    void accessLevel() {
        System.out.println("General user access");
    }
}

class Seller extends User {
    void addProduct() {
        System.out.println("Seller adds a product");
    }
}

class Customer extends User {
    void buyProduct() {
        System.out.println("Customer buys a product");
    }
}

class Admin extends Seller {   // Multilevel
    void manageSystem() {
        System.out.println("Admin manages the system");
    }
}


// ================= MAIN CLASS =================
public class Assignment6 {
    public static void main(String[] args) {

        System.out.println("----- Question 1 -----");
        TeamLead tl = new TeamLead();
        tl.work();
        tl.develop();
        tl.test();

        System.out.println("\n----- Question 2 -----");
        PremiumAccount pa = new PremiumAccount();
        pa.accountDetails();
        pa.calculateInterest();
        pa.overdraftLimit();

        System.out.println("\n----- Question 3 -----");
        AdminUser a = new AdminUser();
        Manager m = new Manager();
        CustomerUser c = new CustomerUser();

        a.login(); a.manageUsers();
        m.login(); m.manageTeam();
        c.login(); c.placeOrder();

        System.out.println("\n----- Question 4 (Polymorphism) -----");
        Notification n;
        n = new EmailNotification();
        n.send();
        n = new SMSNotification();
        n.send();

        System.out.println("\n----- Question 5 (E-Commerce) -----");
        Admin admin = new Admin();
        admin.accessLevel();
        admin.addProduct();
        admin.manageSystem();

        Customer cust = new Customer();
        cust.accessLevel();
        cust.buyProduct();
    }
}
