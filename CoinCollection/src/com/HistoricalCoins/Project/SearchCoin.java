package com.HistoricalCoins.Project;

import java.util.HashSet;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.Set;

public class SearchCoin {
	
	Scanner sc=new Scanner(System.in);
	Set<Coin>coin=new HashSet<>();
	
   public void searchByCountry() {
		
/*     System.out.println("Enter Country you want to search: ");
	   String country = sc.next();
	   
	   boolean coinFound=false;
	   for(Coin c:coin)
	   {
		   if(c.getCountry().equalsIgnoreCase(country))
		   {
			   c.display();
			   coinFound=true;
		   }
	   }
	   if(!coinFound) {
		   System.out.println("Coin not Found");
	   }
	   
*/
	    String ch = null;
		Boolean check=false;
		
		do {
			try {
				   System.out.println("Enter Country you want to search: ");
				   String country = sc.next();
				
				   int count=0;
				
				   for (Coin c : coin) {
					  if (c.getCountry().equalsIgnoreCase(country)) {
					    	c.display();
					   }
				   }
				   if(count==0) {
					  System.out.println("Coin not found");
				   }else{
					  System.out.println("Coin found");
				   }
				
				  //Asking User to try again
				  System.out.println("Do you want to try again: Yes=Y,No=N");
				  ch=sc.next();
				  check=ch.equalsIgnoreCase("Y");
				}catch(InputMismatchException e){
				      System.out.println("Input mismatch...! please enter valid choice");
				      sc.nextLine();
				 }
			}while(check);
				 
	}
   
   /*
					do {
						try {
							if (ch.equalsIgnoreCase("Y")) {
							    check = true;
							} else if (ch.equalsIgnoreCase("N")) {
							    check = false;
							} else {
							    System.out.println("Invalid choice, please enter 'Y' or 'N'.");
							}
						} catch (InputMismatchException e) {
							System.out.println("Input mismatch...! please enter valid choice");
							sc.nextLine();
							continue;
						}
					}while(check);
				}
				else {
					for(Coin c:coin) {
						System.out.println("Coin found");
						if (c.getCountry().contains(country)) {
							c.display();
						}
					}
				}
			}catch(InputMismatchException e) {
				System.out.println("Input mismatch...! please enter valid choice");
				sc.nextLine();
				continue;
			}
			
		}while(ch.equalsIgnoreCase("Y"));	
		
	}		
		
*/	
	public void searchByYearOfMinting()
	{
		System.out.println("Enter year of  minting:");
		int year =sc.nextInt();

		int count=0;
		for(Coin c:coin) {
			if(c.getYearOfMinting()==year) {
				count++;
				c.display();
		}
		}
		if(count!=0)
		{
			System.out.println("Coin found");
		}
		else
		{
			System.out.println("Coin not found");
		}

	}

	public void searchByCurrentValue()
	{
		System.out.println("Enter coin current value:");
		double current=sc.nextDouble();

		int count=0;
		for(Coin c:coin) {
			if(c.getCurrentValue()==current) {
				count++;
				c.display();
		}
	}
		if(count!=0)
		{
			System.out.println("Coin found");
		}
		else
		{
			System.out.println("Coin not found");
		}

	}
	
/*	public void sortByCurrentValue()
	{
		List<Coin> cn=coin.stream().sorted(Comparator.comparingDouble(Coin::getCurrentValue)).collect(Collectors.toList());
	
		if(cn.isEmpty())
		{
			System.out.println("No Data Found");
		}
		else
		{
			for(Coin c:cn)
			{
				System.out.println(c);
			}
		}
	}
	*/

	public void searchByCountry_Denomination()
	{
		System.out.println("Enter country:");
		String country=sc.next();
		System.out.println("Enter denomination:");
		String deno=sc.next();

		for (Coin coint : coin) {
			if(coint.getCountry().contains(country) && coint.getDenomination().contains(deno))
			{
				coint.display();
			}
			else
			{
				System.out.println("coin not found");
			}
		}
	}

	public void searchByCountry_YearOfMinting()
	{
		System.out.println("Enter country:");
		String country=sc.next();
		System.out.println("Enter year of minting:");
		int year=sc.nextInt();

		for (Coin co : coin) {
			if(co.getCountry().contains(country) && co.getYearOfMinting()==year)
			{
				co.display();
			}
			else
			{
				System.out.println("coin not found");
			}
		}
	}

	public void searchByCountry_Denomination_YearOfMinting()
	{
		System.out.println("Enter country:");
		String country=sc.next();
		sc.nextLine();
		System.out.println("Enter denomination");
		String denom=sc.nextLine();
		System.out.println("Enter year of minting:");
		int year=sc.nextInt();

		for (Coin c : coin) {
			if(c.getCountry().contains(country) && c.getDenomination().contains(denom) && c.getYearOfMinting()==year)
			{
				c.display();
			}
			else
			{
				System.out.println("coin not found");
			}
		}
	}	
	
	public void searchByCountry_AquiredYear()
	{
		System.out.println("Enter country:");
		String country=sc.next();
		System.out.println("Enter aquired year:");
		int year=sc.nextInt();
		
		for(Coin c:coin)
		{
			if(c.getCountry().contains(country) && c.getAquiredYear()==year)
			{
				c.display();
			}
			else
			{
				System.out.println("coin not found");
			}
		}
		
	}
	
	

}
