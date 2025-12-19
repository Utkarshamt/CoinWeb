package com.HistoricalCoins.Project;

import java.util.UUID;

public class Coin {
	UUID coinId;  //unique coin id   //Universally Unique Identifier - A UUID Class belongs to java - It assigns a Random value to every object
	String country;   //belonging of coin
	String denomination;  //value of coin(1rs,2rs)
	int yearOfMinting;  //in which year the coin is made
	double currentValue;  //current value of coin in present year
	int aquiredYear;  //when the collector get the coin
	
	public Coin() {
		this.coinId=UUID.randomUUID();   //Generating a unique identifier
		this.country="not given";
		this.denomination="not given";
		this.yearOfMinting=0;
		this.currentValue=0;
		this.aquiredYear=0;
	}
	public Coin(String country, String denomination, int yearOfMinting, double coinCurrentValue, int aquiredYear) {
		this.coinId=UUID.randomUUID();   //Generating a unique identifier
		this.country = country;
		this.denomination = denomination;
		this.yearOfMinting = yearOfMinting;
		this.currentValue = coinCurrentValue;
		this.aquiredYear = aquiredYear;
	}
	
	public UUID getCoinId() {
		return coinId;
	}
	public void setCoinId(UUID coinId) {
		this.coinId = coinId;
	}
	public String getCountry() {
		return country;
	}
	public void setCountry(String country) {
		this.country = country;
	}
	public String getDenomination() {
		return denomination;
	}
	public void setDenomination(String denomination) {
		this.denomination = denomination;
	}
	public int getYearOfMinting() {
		return yearOfMinting;
	}
	public void setYearOfMinting(int yearOfMinting) {
		this.yearOfMinting = yearOfMinting;
	}
	public double getCurrentValue() {
		return currentValue;
	}
	public void setCurrentValue(double currentValue) {
		this.currentValue = currentValue;
	}
	public int getAquiredYear() {
		return aquiredYear;
	}
	public void setAquiredYear(int aquiredYear) {
		this.aquiredYear = aquiredYear;
	}
	
	public void display()
	{
		System.out.println("\n--------Historical Coin Details------------");
		System.out.println("Unique Coin Id: "+this.coinId);
		System.out.println("Country: "+this.country);
		System.out.println("Denomination: "+this.denomination);
		System.out.println("Year of Minting: "+this.yearOfMinting);
		System.out.println("Current value of Coin: "+this.currentValue);
		System.out.println("Aquired Year: "+this.aquiredYear);
	}
	
	@Override
	public String toString()
	{
		return "Unique Coin Id: "+this.coinId+
				"Country: "+this.country+
				"Denomination: "+this.denomination+
				"Year of Minting: "+this.yearOfMinting+
				"Current value of Coin: "+this.currentValue+
				"Aquired Year: "+this.aquiredYear;
		
		
	}
	
	

}
