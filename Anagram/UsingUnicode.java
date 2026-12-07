public class UsingUnicode 
{
    public static void main(String[] args)
    {
        char[] arr1 = {'L', 'i', 's', 't', 'e', 'n'};
        char[] arr2 = {'S', 'i', 'l', 'e', 'n', 't'};
        System.out.println(isAnagram(arr1,arr2));
    }

    public static boolean isAnagram(char[] arr1, char[] arr2)
    {
        if(arr1.length != arr2.length)
        {
            return false;

        }

        int[] hash = new int[65536];

        for(int i = 0; i < arr1.length; i++)
        {
            char ch1 = Character.toLowerCase(arr1[i]);
            char ch2 = Character.toLowerCase(arr2[i]);

            hash[ch1]++;
            hash[ch2]--;
        }

        for(int i = 0; i < 65536; i++)
        {
            if(hash[i] != 0)
            {
                return false;
            }
        }
        return true;
    }
    
}
