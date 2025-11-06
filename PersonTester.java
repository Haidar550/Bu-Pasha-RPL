package KerjaKelompokBuPasha;

public class PersonTester {
     public static void main (String[] args){
    Person Fatih = new Person();
    Fatih.display();
    
    System.out.println("----------------------------------");

    Person Budi = new Person("Budi", 25, 'M');
    Budi.display();

    System.out.println("----------------------------------");
    
    Person Siti = new Person("Siti", 22, 'F');
    Siti.display();

    System.out.println("----------------------------------");

    Passenger Andre = new Passenger("Andre", 22, 'M', 10, 3, 15000);
    Andre.displayPassanger();

    System.out.println("----------------------------------");

    Employee Andi = new Employee("Andi", 32, 'M', 3162, "Conductor", 5000000);
    Andi.displayEmployee();

    System.out.println("----------------------------------");

    Economy Dhoho = new Economy("Rama", 16, 'M', 4, 2, 15000, 19.46, 6);
    Dhoho.displayEconomy();
    
    System.out.println("----------------------------------");

    Executive Majapahit = new Executive("Ifa", 32, 'F', 5, 6, 150000, 10, 5)    ;
    Majapahit.displayExecutive();
    }
} 
