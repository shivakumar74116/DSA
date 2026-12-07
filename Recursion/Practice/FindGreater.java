public class FindGreater 
{
    public static void main(String[] args)
    {
        int num = 58321;
        int greater = 0;
        System.out.println(findGreat(num,greater));
    }
    
    static int findGreat(int num,int greater)
    {
        if(num == 0)
        {
            return greater;
        }

        int digit = num % 10;
        if(digit > greater)
        {
            greater = digit;
        }

        return findGreat(num / 10, greater);

    }
}
