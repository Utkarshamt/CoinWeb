package com.HistoricalCoins.Project;

import java.util.InputMismatchException;
import java.util.Scanner;

public class MainApp {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		CoinCollection cc=new CoinCollection();
		int choice = 0;
		
		do
		{
			try {
				System.out.println("Enter your Choice:\n1.Add Coin\n2.Search Coin\n3.Display\n4.Generate Report\n5.Create Wishlist\n6.Exit");
				choice=sc.nextInt();
				sc.nextLine();
			}catch (InputMismatchException e) {
				sc.nextLine();
				System.out.println("Input mismatch...! please enter valid choice");
				continue;
			}
				
			switch(choice)
			{
			case 1:
				cc.addCoin();
				break;
			case 2:
				cc.searchCoin();
				break;
			case 3:
				cc.displayCoin();
				break;
			case 4:
				cc.generateReport();
				break;
			case 5:
				cc.createWishlist();
				break;
			case 6:
				System.out.println("Exit");
				break;
			default:
				System.out.println("Enter valid choice");
				break;
				
			}
		}while(choice!=6);
		
		sc.close();

	}

}


