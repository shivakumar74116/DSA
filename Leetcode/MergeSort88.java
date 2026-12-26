public class MergeSort88 
{
    public static void main(String[] args)
    {
        int[] num1 = {1,2,3,0,0,0};
        int m = 3;

        int[] num2 = {2,5,6};
        int n = 3;

        int[] result = merge(num1,m,num2,n);
        for(int i = 0; i < result.length; i++)
        {
            System.out.println(result[i]);
        }
        
    }

    public static int[] merge(int[]num1,int m,int[]num2,int n)
    {
        int[] result = new int[m+n];
        int k = 0;

        int left = 0;
        int right = 0;

        while(left < m && right < n)
        {
            if(num1[left] < num2[right])
            {
                result[k] = num1[left];
                k++;
                left++;
            }
            else
            {
                
                result[k] = num2[right];
                k++;
                right++;
                
            }
        }

        while(left < m)
        {
            result[k] = num1[left];
            k++;
            left++;
        }

        while(right < n)
        {
            result[k] = num2[right];
            k++;
            right++;
        }
        

        return result;

        
    }
    
}