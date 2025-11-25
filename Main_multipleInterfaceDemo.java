package com.codegnan.oop.interfaces;

public class Main_multipleInterfaceDemo {

	public static void main(String[] args) {
		Human human=new Human("mani");
		Robot robot=new Robot("R@V4");
		System.out.println("====Human Daily Routine=====");
		human.showStatus();//initial status
		human.work();
		human.work();
		human.takebreak();
		human.eat();
		human.digest();
		human.work();
		human.sleep();
		human.wakeUp();
		human.showStatus();
		
		//robot operations
		System.out.println("=====Robot operations======");
		robot.work();
		robot.work();
		robot.work();
		robot.work();
		robot.work();
		robot.work();
		robot.takebreak();
		robot.charge();
		
	}

}
