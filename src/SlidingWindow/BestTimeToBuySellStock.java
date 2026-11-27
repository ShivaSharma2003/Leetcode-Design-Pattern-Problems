package SlidingWindow;

public class BestTimeToBuySellStock {

    public static int bestTimeToBuySellStock(int[] prices){
        int maxProfit = 0;
        int minPrice = Integer.MAX_VALUE;

        for(int price : prices){
            if(price < minPrice){
                minPrice = price;
            }else{
                int currProfit = price - minPrice;
                maxProfit = Math.max(maxProfit , currProfit);
            }
        }
        return maxProfit;
    }

    public static void main(String[] args){
        int[] arr = {10,1,5,6,7,1};
        System.out.println(bestTimeToBuySellStock(arr));
    }
}
