package com.HistoricalCoins.Project;

import java.util.HashSet;

import java.util.InputMismatchException;
import java.util.Iterator;
import java.util.Scanner;
import java.util.Set;
import java.util.UUID;

public class CoinCollection {

	Scanner sc=new Scanner(System.in);
	Set<Coin>coin=new HashSet<>();
	SearchCoin search=new SearchCoin();
	Reports report=new Reports();
	
	public void addCoin() //add coin 
	{	String country;
		String denomination;
		int yearOfMinting;
		double currentValue;
		int aquiredYear;
		
		System.out.println("Enter Country: ");
		country=sc.next();
		System.out.println("Enter Denomination: ");
		denomination=sc.next();
		System.out.println("Year of Minting: ");
		yearOfMinting=sc.nextInt();
		System.out.println("Current Value: ");
		currentValue=sc.nextDouble();
		System.out.println("Aquired year: ");
		aquiredYear=sc.nextInt();
		
		//coin.add(new Coin(country,denomination,yearOfMinting,currentValue,aquiredYear));
		
		Coin newcoin=new Coin(country,denomination,yearOfMinting,currentValue,aquiredYear);
		coin.add(newcoin);
		
		//UUID as the Unique idntifier
		System.out.println("Unique CoinId: "+newcoin.getCoinId());
		
	}
	
	public void displayCoin()
	{
		Iterator<Coin>itr=coin.iterator();
		if(!coin.isEmpty())
		{
		   while(itr.hasNext())
		   {
			  System.out.println("\t\t\t\t\t-------------Coin Collection--------------");
		      System.out.println("\n\tCountry\t\tDenomination\t\tYear of Minting\t\tCurrent value\t\tAquired date\t\tCoin Id");
			  itr.next().display();
		   }
		}
		else
		{
			System.out.println("No coins to show");
		}
	}
	
	public void searchCoin()
	{
		int choice=0;
		do {
			try {
				System.out.println("\nEnter your choice:"+
			                                              "\n1.Search by country:"+
						                                  "\n2.Search by Year of minting"+
			                                              "\n3.Search by Current value"+
						                                  "\n4.Search by Country and Denomination"+
				                                          "\n5.Search by Country and Year of Minting"+
						                                  "\n6.Search by Country,Denomination and Year of minting"+
				                                          "\n7.Search by Aquired date");
				choice=sc.nextInt();
				sc.nextLine();
			} catch (InputMismatchException e) {
				sc.nextLine();
				System.out.println("Input mismatch...! Please enter valid choice");
				continue;
			}
			switch(choice)
			{
			case 1:
				search.searchByCountry();
				break;
			case 2:
				search.searchByYearOfMinting();
				break;
			case 3:
				search.searchByCurrentValue();
				break;
			case 4:
				search.searchByCountry_Denomination();
				break;
			case 5:
				search.searchByCountry_YearOfMinting();
				break;
			case 6:
				search.searchByCountry_Denomination_YearOfMinting();
				break;
			case 7:
				search.searchByCountry_AquiredYear();
				break;
			default :
				System.out.println("Enter valid choice");
				break;
			}
			
		}while(choice!=8);
		
	}
	
	public void generateReport()
	{
		try {
			System.out.println("------------Generating Reports------------");
			System.out.println("1.Collection Overview");
			System.out.println("2.Generating Reports on Coin's Country");
			System.out.println("3.Generating Reports on Coin's Year");
			System.out.println("4.Generating reports on Country's Denomination");
			System.out.println("5.Exit");
			
			Scanner sc=new Scanner(System.in);
			System.out.println("Choose Report Option:");
			int reportChoice=sc.nextInt();
			
			switch(reportChoice)
			{
			case 1:
				report.displayCollection();
				break;
			case 2:
				report.generateReportByCountry();
				break;
			case 3:
				report.generateReportByYear();
				break;
			case 4:
				report.generateReportByDenomination();
				break;
			case 5:
				System.out.println("Exiting Reports Menu");
				break;
			default:
				System.out.println("Invalid Choice! Please Try Again.......");
				break;	
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	public void createWishlist()
	{
		WishList wishlist=new WishList();
		wishlist.displayWishlist();
		 
		UUID coinId;
		System.out.println("Enter Unique id of coin you want to add in WishList:");
		
		
		coinId=UUID.fromString(null); //                                      
		
		
		wishlist.addCoinToWishList(coinId);
		
	}

	
}

