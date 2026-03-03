package bi_weekly_test_three;

import java.util.Scanner;

public class BuyStocks {
	
	public static int maxProfit(int[] price) {
		int minPrice=price[0];
		int maxProfit=0;
		for(int p:price) {
			if(p<minPrice)
				minPrice=p;
			else if(p-minPrice>maxProfit){
                maxProfit=p-minPrice;
            }
		}
		
		return maxProfit;
	}

	public static void main(String[] args) {

		int[] prices= {7,1,5,3,6,4,7,8}; //7,6,4,3,1
		
		int profit=maxProfit(prices);
		
		System.out.println("Maximum Profit is: "+ profit);

	}

}
