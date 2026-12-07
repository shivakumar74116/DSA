public class Q10_FullnameInitial 
{
    static char[] getInitialOfFullName(char[] name)
    {
        int count = 0;
        

        for(int i = 0; i < name.length; i++)
        {
            if(name[i] != ' ' && (i == 0 || name[i - 1] == ' '))
            {
                count++;
            }
        }

        char[] result = new char[count];
        int rightIndex = 0;

        for(int i = 0; i < name.length; i++)
        {
            if(name[i] != ' ' &&(i == 0 || name[i - 1] == ' '))
            {
                if(name[i] >= 'a' && name[i] <= 'z')
                {
                    result[rightIndex] = (char)(name[i] - 32);
                    rightIndex++;
                }
                else
                {
                    result[rightIndex] = name[i];
                    rightIndex++;

                }
                         
            }
            
        }
        return result;
    }
        
            
        

    public static void main(String[] args)
    {
        char[] name = {'r','a','h','u','l',' ','d','r','a','v','i','d'};
        char[] finalResult = getInitialOfFullName(name);
        for(int i = 0; i < finalResult.length; i++)
        {
            System.out.print(finalResult[i] + " ");
        }
    }
}
    

