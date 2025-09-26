package Abstraction;
abstract class Vehicle{
	abstract void move();
	void start() {
		System.out.println("Vehicle is starting");
	}
}

class Bicycle extends Vehicle{
	@Override
	void move() {
		System.out.println("Bicycle pedals forword");
	}
	void stop() {
		System.out.println("Bicycle stopped");
	}
}
class Carr extends Vehicle{
	void move() {
		System.out.println("Car move forward");
	}
	
	
}
public class Abstractions {

	public static void main(String[] args) {
       Vehicle bike =new Bicycle();
       bike.move();
       bike.start();
       
       Vehicle car=new Carr();
       car.move();
       
	}

}
