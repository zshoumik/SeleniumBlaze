package com.products;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Products {
		
	public void AllProducts() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		driver.navigate().to("https://www.demoblaze.com/");
		
		List<WebElement> productName = driver.findElements(By.xpath("//*[@class='col-lg-9']//h4"));

		List<WebElement> productPrice = driver.findElements(By.xpath("//*[@class='col-lg-9']//h5"));
			
		for(int i=0;i<productName.size();i++) {
			System.out.println("Product Name = "+productName.get(i).getText());
		}
		List<Integer> allPrice = new ArrayList<>();
		
		for(int i=0;i<productPrice.size();i++) {
			System.out.println("Product price = "+productPrice.get(i).getText());
			allPrice.add(Integer.parseInt(productPrice.get(i).getText().replace("$", "")));
		}
	
	Collections.sort(allPrice);
	int max =  allPrice.get(0);
	int secondmax =  allPrice.get(0);
	int thirdmax =  allPrice.get(0);
	for(int i=0;i<allPrice.size();i++) {
		if(allPrice.get(i)>max) {
			thirdmax=secondmax;
			secondmax=max;
			max=allPrice.get(i);
		}
			
	}
	
	System.out.println("Max ="+max);
	System.out.println("2nd max = "+secondmax);
	System.out.println("3rd max = "+thirdmax);
	
	Collections.reverse(allPrice);
	int min =  allPrice.get(0);
	int secondmin =  allPrice.get(0);
	int thirdmin =  allPrice.get(0);
	for(int i=0;i<allPrice.size();i++) {
		if(allPrice.get(i)<min) {
			thirdmin=secondmin;
			secondmin=min;
			min=allPrice.get(i);
			}
				
		}
		
		System.out.println("Min ="+min);
		System.out.println("2nd min = "+secondmin);
		System.out.println("3rd min = "+thirdmin);
		
		driver.quit();
	}

}
