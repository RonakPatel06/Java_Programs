package com.ronak;

public class MyRunnable extends Thread{
	
	public void run() {
		for(int i = 1; i<=5; i++) {
			System.out.println("Runnable Thread Running" + i);
			try {
				Thread.sleep(2000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}

	public static void main(String[] args) {
		MyRunnable RN = new MyRunnable();
		Thread t1 = new Thread(RN);
		t1.start();

	}

}
