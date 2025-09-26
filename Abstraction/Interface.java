package Abstraction;
interface Drivable{
	int a =30;
	void start();
	void drive();
	void stop();
	
}
class Carrr implements Drivable{
	@Override
	public void start() {
		System.out.println("Car is starting");
	}
@Override 
public void drive() {
	System.out.println("Car is driving");
}
public void stop() {
	System.out.println("Car has stopped");
	System.out.println("the value of a "+ a);
}
}
public class Interface {

	public static void main(String[] args) {
		Drivable mycar=new Carrr();
		mycar.start();
		mycar.stop();
		mycar.stop();

	}

}
