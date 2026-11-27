class Employee {
    String name, address, jobTitle;
    double salary;

    Employee(String name, String address, double salary, String jobTitle) {
        this.name = name;
        this.address = address;
        this.salary = salary;
        this.jobTitle = jobTitle;
    }

    double calculateBonus() {
        return salary * 0.10;
    }

    void generatePerformanceReport() {
        System.out.println("Performance Report of " + name);
    }

    void manageProject() {
        System.out.println(name + " is managing project");
    }
}

class Manager extends Employee {
    Manager(String name, String address, double salary) {
        super(name, address, salary, "Manager");
    }

    double calculateBonus() {
        return salary * 0.20;
    }

    void generatePerformanceReport() {
        System.out.println("Manager Performance Report");
    }

    void manageProject() {
        System.out.println("Manager manages the project");
    }
}

class Developer extends Employee {
    Developer(String name, String address, double salary) {
        super(name, address, salary, "Developer");
    }

    double calculateBonus() {
        return salary * 0.15;
    }

    void generatePerformanceReport() {
        System.out.println("Developer Performance Report");
    }

    void manageProject() {
        System.out.println("Developer develops the project");
    }
}

class Programmer extends Employee {
    Programmer(String name, String address, double salary) {
        super(name, address, salary, "Programmer");
    }

    double calculateBonus() {
        return salary * 0.10;
    }

    void generatePerformanceReport() {
        System.out.println("Programmer Performance Report");
    }

    void manageProject() {
        System.out.println("Programmer writes code");
    }
}

public class Inheritance_Java {
    public static void main(String[] args) {

        Employee m = new Manager("Aniket", "Pune", 90000);
        Employee d = new Developer("Saransh", "Mumbai", 75000);
        Employee p = new Programmer("Rohan", "Delhi", 60000);

        Employee[] staff = {m, d, p};

        for (Employee emp : staff) {
            System.out.println(emp.jobTitle + " Bonus: " + emp.calculateBonus());
            emp.generatePerformanceReport();
            emp.manageProject();
            System.out.println();
        }
    }
}