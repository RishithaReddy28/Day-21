package com.codegnan.Methods;

import java.util.Scanner;

public class GamePoints {

		// TODO Auto-generated method stub
		public static int totalPoints(int totalGames) {
	        if (totalGames < 0) return 0;
	        int points = totalGames * 10;
	        if (points > 10000) points = 10000;
	        return points;
	    }

	    public int gameTypePoints(int games, String type) {
	        if (games < 0) return 0;
	        int points = 0;

	        if (type.equalsIgnoreCase("puzzle")) {
	            points = games * 15;
	        } else if (type.equalsIgnoreCase("action")) {
	            points = games * 20;
	        }

	        if (points > 10000) points = 10000;
	        return points;
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        int totalGames = sc.nextInt();
	        int games = sc.nextInt();
	        String type = sc.next();

	        int staticPoints = GamePoints.totalPoints(totalGames);

	        GamePoints obj = new GamePoints();
	        int instancePoints = obj.gameTypePoints(games, type);

	        System.out.println(staticPoints + " " + instancePoints);
	        sc.close();
	    }
}