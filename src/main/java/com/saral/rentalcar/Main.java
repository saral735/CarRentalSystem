package com.saral.rentalcar;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Car{
	
	private String carId;
	
	private String brand;
	
	private String model;
	
	private double basePricePerDay;
	
	private boolean isAvailable;
	
	public Car(String carId,String brand , String model ,double basePricePerDay ) {
		
		this.carId=carId;
		
		this.brand=brand;
		
		this.model=model;
		
		this.basePricePerDay=basePricePerDay;
		
		this.isAvailable=true;
		
	}
	
	public String getcarId() {
		return carId;
	}
	
	public String getbrand() {
		return brand;
	}
	
	public String getmodel() {
		return model;
	}
	
	public double calculationPrice(int rentalDay) {
		return basePricePerDay * rentalDay;
	}
	
	public boolean isAvailable() {
		return isAvailable;
	}
	
	public void rent() {
		isAvailable =false;
	}
	
	public void returncar() {
		isAvailable=true;
	}
	
}

class Customer{
	
	private String name;
	
	private String customerId;
	
	public Customer(String customerId,String name) {
		
		this.customerId=customerId;
		
		this.name=name;
	}
	
	public String getCustomerId() {
		return customerId;
	}
	
	public String getName() {
		return name;
	}
		
}

class Rental{
	
	private Car car;
	
	private Customer customer;
	
	private int days;
	
	public Rental(Car car, Customer customer,int days) {
		
		this.car=car;
		
		this.customer=customer;
		
		this.days=days;
		
	}
	
	public Car getcar() {
		return car;
	}
	
	public Customer getcustomer() {
		return customer;
	}
	
	public int getdays() {
		return days;
	}
}

class CarRentalSystem {
	private List<Car> cars;
	
	private List<Customer> customers;
	
	private List <Rental> rentals;
	
	public CarRentalSystem() {
		cars=new ArrayList<>();
		
		customers=new ArrayList<>();
		
		rentals=new ArrayList<>();
	}
	
	public void addcar(Car car) {
		cars.add(car);
	}
	
	public void addcustomer(Customer customer) {
		customers.add(customer);
	}
	
	public void rentCar(Car car,Customer customer, int days) {
		if(car.isAvailable()) {
			car.rent();
			rentals.add(new Rental(car ,customer,days));
			
		}else {
			System.out.println("Car is not available for rent");
		}
	}
	
	public void returnCar(Car car) {
		car.returncar();
		Rental rentalToRemove=null;
		for(Rental rental : rentals) {
			if(rental.getcar().equals(car)) {
				rentalToRemove =rental;
				break;
		}
	}
	
	if (rentalToRemove != null) {
		rentals.remove(rentalToRemove);
		System.out.println("Car returned successfully.");
	}else {
		System.out.println("Car was not rental.");
	}

}
	public void menu() {
		Scanner scanner =new Scanner(System.in);
		
		while(true) {
			System.out.println("===== Car Rental System =====");
			System.out.println("1. Rent a Car");
			System.out.println("2. return a Car");
			System.out.println("3. exit");
			System.out.println("enter your choice");
			
			
			int choice = scanner.nextInt();
			scanner.nextLine();
			
			if (choice==1) {
				System.out.println("\n== Rent a Car");
				System.out.println("Enter your name");
				String customerName =scanner.nextLine();
				
				System.out.println("\n Available cars:");
				for(Car car : cars) {
					if(car.isAvailable()) {
						System.out.println(car.getcarId() +"===" + car.getbrand() +" "+car.getmodel());
					}
				}
				
				System.out.println("\n Enter the car ID you want to rent: ");
				String carid=scanner.nextLine();
				
				System.out.println("Enter the number of days for rental: ");
				int rentaldays=scanner.nextInt();
				scanner.nextLine();
				
				Customer newCustomer =new Customer( "CUS"+ (customers.size()+1), customerName);
				addcustomer(newCustomer);
				
				Car selectedCar =null;
				for(Car car: cars) {
					if (car.getcarId().equals(carid) && car.isAvailable()) {
						selectedCar =car;
						break;
					}
				}
				
				if(selectedCar !=null) {
					double totalPrice =selectedCar.calculationPrice(rentaldays);
					System.out.println("\n==Rental Information ==\n");
					System.out.println("Customer ID:" + newCustomer.getCustomerId());
					System.out.println("Customer Name: " + newCustomer.getName());
					System.out.println("Car: "+ selectedCar.getbrand()+ " " + selectedCar.getmodel());
					System.out.println("Rental Days: "+ rentaldays);
					System.out.printf("Total Price: $%.2f%n", totalPrice);
					
					System.out.println("\n Confirm rental (Y/N): ");
					String confirm =scanner.nextLine();
					
					if(confirm.equalsIgnoreCase("Y")) {
						rentCar(selectedCar,newCustomer,rentaldays);
						System.out.println("\nCar rented successfully. ");
					}else {
						System.out.println("\nRental cancelled.");
					}
				}
				else {
					System.out.println("\n invalid car selection or car not available for rent");
				}
			}else if(choice==2) {
				System.out.println("\n== Return a Car ==\n");
				System.out.println("Enter the Car ID you want to return: ");
				String carId =scanner.nextLine(); 
				
				Car carToReturn =null;
				for(Car car : cars) {
					if(car.getcarId().equals(carId) && !car.isAvailable()) {
						carToReturn=car;
						break;
					}
				}
				if (carToReturn!=null) {
					Customer customer=null;
					for(Rental rental:rentals) {
						if(rental.getcar()==carToReturn) {
							customer =rental.getcustomer();
							break;
						}
					}
					if(customer!=null) {
						returnCar(carToReturn);
						System.out.println("car returned successfully by" +customer.getName());
					}else {
						System.out.println("car was not rented or rental information is missing. ");
					}
				}else {
					System.out.println("Invalid car ID or car is not rented");
				}
			}else if(choice ==3) {
				break;
			}else {
			System.out.println("invalid choice. Please enter a valid option");
		}
	}
		System.out.println("\n thankyou for using the car rental system");
	}
}

public class Main {

	public static void main(String[] args) {
		CarRentalSystem rentalSystem =new CarRentalSystem();
		
		Car car1=new Car("C001","Toyota","Camry",  60.0);
		Car car2=new Car("C002","Honda","Accord", 70.0);
		Car car3=new Car("C003","Mahindra","Thar",  150.0);
		rentalSystem.addcar(car1);
		rentalSystem.addcar(car2);
		rentalSystem.addcar(car3);
		
		rentalSystem.menu();
	}

}
