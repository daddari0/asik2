IT-2510 Assignment 2




Task 1 – Abstract class Vehicle and subclasses (10 points)
Create an abstract class Vehicle that represents a generic vehicle.
Fields (protected or private):
• int id;
• static int idGen;
• String model;
• int year;
• double basePrice;
Constructors:
1. Protected or public constructor with parameters (String model, int year, double
basePrice):
 • assigns id using idGen and increments idGen;
Course name: Object Orientated Programming (Java)
Course instructor: Traxel Xeniya Alexandrovna
Course trimester/Course year: 2/1
Assignment number: 2
Assignment name: Data Abstraction (Inheritance and
Polymorphism)
Assignment Form Submission and defense of written reports
 • sets model, year and basePrice using setters.
Methods in Vehicle:
• Getters and setters for all fields (except idGen).
 o Validation in setters: model must not be null or empty; year must be in a reasonable
range; basePrice must be > 0.
• public int getAge(int currentYear) – returns how old the vehicle is.
• public abstract double calculateInsuranceFee() – abstract method that will be
implemented in subclasses.
• Override toString() to include id, model, year and basePrice.
Create two concrete subclasses:
• class Car extends Vehicle with an additional field int numberOfDoors;
• class Bus extends Vehicle with an additional field int passengerCapacity;
and implement their constructors and override calculateInsuranceFee(), using different
formulas for Car and Bus (for example, based on basePrice and age of the vehicle).
Task 2 – Interfaces and polymorphic behaviour (20 points)
Create an interface Servicable which describes objects that can be serviced.
Interface Servicable:
• Methods (implicitly public and abstract):
 o void performService();
 o int getServiceIntervalKm();
Update your classes so that:
• Vehicle implements Servicable or
• Car and Bus implement Servicable directly (choose a design and be ready to explain it at
the defense).
Requirements:
• provide different implementations of performService() in Car and Bus (for example, print
different service messages);
• provide different service intervals for Car and Bus in getServiceIntervalKm();
• in at least one place in your code, use a polymorphic reference, for example:
 Servicable s = new Car(...);
 s.performService();
so that the correct implementation is chosen at runtime.
Task 3 – Console application FleetApp (30 points)
Create a console application to manage a list of vehicles.
Requirements:
• Create a class FleetApp with:
 o a field ArrayList<Vehicle> vehicles (or List<Vehicle>);
 o a Scanner for console input.
• Implement a method:
 public void run()
which:
 • shows a text menu in a loop;
 • reads the user’s choice;
 • calls the corresponding methods using switch / case.
Menu example:
Fleet Management System
1. Print all vehicles
2. Add new car
3. Add new bus
4. Show total yearly insurance fees
5. Show vehicles older than N years
6. Perform service for all vehicles
7. Quit
Functionality:
• Print all vehicles
 o if the list is empty, print: No vehicles in the fleet;
 o otherwise print all vehicles using toString().
• Add new car / add new bus
 o ask the user for model, year, basePrice and specific fields (numberOfDoors or
passengerCapacity);
 o create the appropriate object (Car or Bus) and add it to the list.
• Show total yearly insurance fees
 o iterate over the list and sum up calculateInsuranceFee() for each vehicle;
 o print the total value.
• Show vehicles older than N years
 o ask the user for the current year and N;
 o print only vehicles where getAge(currentYear) > N.
• Perform service for all vehicles
 o for each vehicle that is Servicable, call performService();
 o this must use polymorphism (the correct implementation of performService() is called
for each subclass).
• Quit
 o exit the application.
