package com.HistoricalCoins.Project;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.UUID;

public class WishList {
	
	Set <Coin>coins=new HashSet<>();   //coins = reference of coin set
	
	public void addCoinToWishList(UUID coinId)
	{
		boolean coinExists=false;
		
		for(Coin c:coins)
		{
			if(c.getCoinId().equals(coinId))
			{
				coinExists=true;
				break;
				//Coin.add(c);
				//System.out.println("Coin is Successfully added to WishList");
			}
		}
		if(coinExists) {
			System.out.println("Coin is Successfully added to WishList");
		}
		else {
			System.out.println("Coin id"+coinId+" not found in coin collection");
		}
		
	}
	
	public void displayWishlist()
	{
		System.out.println("-----------WishList-----------");
		if (coins.isEmpty()) {
			System.out.println("No Coins to Display");
			} 
			else {
				for (Coin coin : coins)   //Coin=class //coin=for each reference //coins=set reference
				{
					System.out.println("-------Coin---------");
					System.out.println("Coin Id: "+coin.getCoinId());
					System.out.println("Country: "+coin.getCountry());
					System.out.println("Denomination: "+coin.getDenomination());
					System.out.println("Year of Minting: "+coin.getYearOfMinting());
					System.out.println("Current value of Coin: "+coin.getCurrentValue());
					System.out.println("Aquired Year: "+coin.getAquiredYear());
			}
		}
	}
	
	
}
