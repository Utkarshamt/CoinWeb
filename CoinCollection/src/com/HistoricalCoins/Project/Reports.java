package com.HistoricalCoins.Project;

import java.util.HashSet;

import java.util.Scanner;
import java.util.Set;

public class Reports {
	
	Scanner sc=new Scanner(System.in);
	CoinCollection cc=new CoinCollection();
	Set<Coin> refcoin=new HashSet<>();

	public void generateReportByDenomination() {
		String denom;
		System.out.println("Enter denomination of coin:");
		denom=sc.next();
		for(Coin c:refcoin)
		{
			if(c.getDenomination().equalsIgnoreCase(denom))
			{
				c.display();
			}
		}
		
	}

	public void generateReportByYear() {
		int yearOfMint;
		System.out.println("Enter Year of Minting of coin:");
		yearOfMint=sc.nextInt();
		for(Coin c:refcoin)
		{
			if(c.getYearOfMinting()==yearOfMint)
			{
				c.display();
			}
		}
	}

	public void generateReportByCountry() {
		String country;
		System.out.println("Enter Country of Coin:");
		country=sc.next();
		for(Coin c:refcoin)
		{
			if(c.getCountry().equalsIgnoreCase(country))
			{
				c.display();
			}
		}
		
	}

	public void displayCollection() {
		System.out.println("------All Coins-----");
		cc.displayCoin();
		
		
	}

}
