package com.codegnan.Methods;

import java.util.Scanner;

public class PackageWeight {
	public static int totalWeight(int[] arr) {
        int sum = 0;
        for (int x : arr) sum += x;
        if (sum > 10000) sum = 10000;
        return sum;
    }

    public int adjustWeight(int[] arr, int index, String type) {
        double weight = arr[index];

        if (type.equalsIgnoreCase("standard")) {
            weight *= 1.5;
        } else if (type.equalsIgnoreCase("heavy")) {
            weight *= 2;
        }

        if (weight >= 10000) return 0;
        return (int) weight;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0;i<n;i++) arr[i] = sc.nextInt();
        int index = sc.nextInt();
        String type = sc.next();

        int total = PackageWeight.totalWeight(arr);

        PackageWeight obj = new PackageWeight();
        int updated = obj.adjustWeight(arr, index, type);

        System.out.println(total + " " + updated);
        sc.close();
    }
}
