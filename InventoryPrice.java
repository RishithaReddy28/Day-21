package com.codegnan.Methods;

import java.util.Scanner;

public class InventoryPrice {
	public static int totalPrice(int[] arr) {
        int sum = 0;
        for (int x : arr) sum += x;
        if (sum > 10000) return 0; 
        return sum;
    }

    public int updatePrice(int[] arr, int index, String category) {
        double price = arr[index];

        if (category.equalsIgnoreCase("electronics")) {
            price *= 1.1;
        } else if (category.equalsIgnoreCase("appliances")) {
            price *= 1.2;
        }

        if (price > 10000) return 0;
        return (int) price;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0;i<n;i++) arr[i] = sc.nextInt();
        int index = sc.nextInt();
        String category = sc.next();

        int total = InventoryPrice.totalPrice(arr);

        InventoryPrice obj = new InventoryPrice();
        int updated = obj.updatePrice(arr, index, category);

        System.out.println(total + " " + updated);
        sc.close();

	}

}
