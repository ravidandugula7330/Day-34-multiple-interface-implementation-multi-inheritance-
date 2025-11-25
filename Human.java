package com.codegnan.oop.interfaces;

public class Human implements Workable,Eatable,Sleepable {

	private String name;
	private boolean isAwake;
	private boolean isWorking;
	private int energyLevel;
	
	//constructor
	public Human(String name) {
		this.name=name;
		this.isAwake=true;
		this.isWorking=false;
		this.energyLevel=100;
	}
	
	
	//seeeplabe interface method
	@Override
	public void sleep() {
		isAwake=false;
		isWorking=false;
		energyLevel=100;
		System.out.println(name+" is sleeping. Energy restored to :"+energyLevel);
	}

	@Override
	public void wakeUp() {
		isAwake=true;
		System.out.println(name+"wakeup refreshed1!");
		
	}
	//eatable interface methods
	@Override
	public void eat() {
		energyLevel +=30;
		if(energyLevel>100) {
			//cap to 100
			energyLevel=100;
			System.out.println(name+" is Eating . Energy level :"+energyLevel);
		}
		
	}

	@Override
	public void digest() {
		System.out.println(name+" is digesting food");
		
	}
	//workable interface methods
	@Override
	public void work() {
		if(isAwake&&energyLevel>20) {
			isWorking=true;
			//working reduces energy
			energyLevel-=20;
			System.out.println(name+"is working.energy level :"+energyLevel);
		}else {
			System.out.println(name+ "is too tired to work");
		}
		
	}

	@Override
	public void takebreak() {
		//taking a break restores a small amount of energy
		if(isWorking) {
			//he is not working
			isWorking=false;
			energyLevel +=10;
			System.out.println(name+" is taking a break. energy level :"+energyLevel);
		}
	}
	//method to absorve status
	public void showStatus() {
	
	System.out.println("====================="+name+"==============");
	System.out.println("awake ;"+isAwake);
	System.out.println("working :"+isWorking);
	System.out.println("Energy level :"+energyLevel);
}
}
