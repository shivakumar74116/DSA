public class StockMarketProfilt 
{
    public static void main(String[] args)
    {
        double[] price = {1.2,1.5,6.4,3.2,0.5,5.7};
        System.out.println(getMaxProfit(price));
        
    }
    static double getMaxProfit(double[] price)
    {
        // double max_Profit = Integer.MIN_VALUE;
        // for(int buy = 0; buy < price.length; buy++)
        // {
        //     for(int sell = buy+1; sell < price.length; sell++)
        //     {
        //         double current_Profit = price[sell] - price[buy ];
        //         if(max_Profit <= current_Profit)
        //         {
        //             max_Profit = current_Profit;
        //         }
        //     }
        // }
        // return max_Profit;

        double max_Profit = Integer.MIN_VALUE;
        double min_Buy = price[0];

        for(int j = 1; j < price.length; j++)
        {
            double current_Profit = price[j] - min_Buy;
            if(max_Profit <= current_Profit)
            {
                max_Profit = current_Profit;
            }

            if(price[j] <= min_Buy)
            {
                min_Buy = price[j];
            }
        }
        return max_Profit;
    }
    
}
 