public class prog5 {
    public static void main(String[] args)
    {
        int price[] = {7,8,9,2,1};
        System.out.print("price of share for this week are");
        for(int i=0;i<price.length;i++)
        {
            System.out.print(" "+price[i]);
        }
    System.out.print("\nMax profit are" + getMaxProfit(price));
    }
    static int getMaxProfit(int[] price)
    { 
        int buy_price = Integer.MAX_VALUE, Max_profit = 0;
        for(int i=0;i<price.length;i++)
        {
            if(price[i] == 0)
                continue;
            if(price[i] < buy_price && i != price.length - 1)
            {
                buy_price = price[i];
            }
            else if(price[i] - buy_price > Max_profit)
            {
                Max_profit = price[i] - buy_price;
            }
} 
System.out.println("\nbuy price is " + buy_price +" sell price is " +(Max_profit + buy_price));
    return Max_profit;
}
}