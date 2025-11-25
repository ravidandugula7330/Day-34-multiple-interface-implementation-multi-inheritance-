package com.codegnan.oop.interfaces;

public class Robot implements Workable {

	private String model;
	private int batteryLevel;
	private boolean isWorking;
	
	//constructor
	public Robot(String model) {
		this.model=model;
		this.batteryLevel=batteryLevel;
		this.isWorking=isWorking;
	}
	
	@Override
	public void work() {
		if(batteryLevel>100) {
			isWorking=true;
			batteryLevel -=15;
			System.out.println("Robot"+model+"is working.bettrry"+batteryLevel+"%");
		}else {
			System.out.println("Robot :"+model+"needs charging!");
		}
		
	}

	@Override
	public void takebreak() {
		isWorking =false;
		System.out.println("Robot :"+model+"is standby model");
		
	}
	//method
	public void charge() {
		batteryLevel=100;
		System.out.println("Robot"+model+ "is fully charged");
	}
	
}
