package com.codegnan.Methods;

import java.util.Scanner;

public class TicketDiscount {
	public static int totalDiscount(int[] arr) {
		 int sum = 0;
	        for (int x : arr) {
	            sum += x;
	        }

	        int discount = (int) (sum * 0.10);  // 10% discount
	        if (discount > 1000) {              // cap at 1000
	            discount = 1000;
	        }
	        return discount;
	    }

	    public int discountTicket(int[] arr, int index, String type) {
	        double price = arr[index];
	        double discount = 0;

	        if (type.equalsIgnoreCase("early")) {
	            discount = price * 0.20; // 20%
	        } else if (type.equalsIgnoreCase("regular")) {
	            discount = price * 0.05; // 5%
	        }

	        if (discount > 1000) { // cap at 1000
	            discount = 1000;
	        }
	        return (int) discount; // round down
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        int n = sc.nextInt();
	        int[] arr = new int[n];

	        for (int i = 0; i < n; i++) {
	            arr[i] = sc.nextInt();
	        }

	        int index = sc.nextInt();
	        String type = sc.next();

	        int total = TicketDiscount.totalDiscount(arr);

	        TicketDiscount obj = new TicketDiscount();
	        int discount = obj.discountTicket(arr, index, type);

	        System.out.println(total + " " + discount);
        sc.close();

	}

}
