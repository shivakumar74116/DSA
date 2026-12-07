public class Q7_Password 
{
    public static void main(String[] args)
    {
        char[] password = {'!','@','#','$','%','^','&','*'};
        boolean result = isPasswordCorrect(password);
        if(result == true)
        {
            System.out.println("Password is Valid");
        }
        else
        {
            System.out.println("password is InValid");
        }
    }
    static boolean isPasswordCorrect(char[] password)
    {
        if(password == null || password.length == 0)
        {
            System.out.println("Check password");
            return false;
        }
        else
        {
            boolean isUpperCase = false;
            boolean isLowerCase = false;
            boolean isDigit = false;
            boolean isSpecialChar = false;
            boolean passwordSize = false;

            for(int i = 0; i < password.length; i++)
            {
             if(password[i] >= 'A' && password[i] <= 'Z')
                {
                    isUpperCase = true;
                }
                if(password[i] >= 'a' && password[i] <='z')
                {
                    isLowerCase = true;
                }
                if(password[i] >= '0' && password[i] <= '9')
                {
                    isDigit = true;
                }
                if(password[i] >= (char)33 && password[i] <= (char)47 ||
                    password[i] >= (char)58 && password[i] <= (char)64 ||
                    password[i] >= (char)91 && password[i] <= (char)96 ||
                    password[i] >= (char)123 && password[i] <= (char)126)
                {
                    isSpecialChar = true;
                }
                if(password.length >= 8)
                {
                    passwordSize = true;
                }
            }
            if(isUpperCase == false)
            {
             System.out.println("Password shold be at least one UpperCase ");
            }
            if(isLowerCase == false)
            {
               System.out.println("Password shold be at least one LowerCase ");
            }
            if(isDigit == false)
            {
                System.out.println("Password shold be at least one Digit ");
            }
            if(isSpecialChar == false)
            {
                System.out.println("Password shold be at least use one SpecialChar ");
            }
            if(passwordSize == false)
            {
                System.out.println("password should be at least 8 charter");
            }
            if(isUpperCase == true && isLowerCase == true && isDigit == true && isSpecialChar == true && passwordSize == true  )
            {
             return true;
            }
            return false;

        }
        

        
        
    }
    
}
