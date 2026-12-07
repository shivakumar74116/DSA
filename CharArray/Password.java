public class Password 
{
    static boolean isValidPassword(char[] password) 
    {
        if (password == null || password.length == 0) 
        {
            return false;
        }


        boolean isUpper = false;
        boolean isLower = false;
        boolean isDigit = false;
        boolean isSpecial = false;

        for (int i = 0; i < password.length; i++) 
        {
            char ch = password[i];
            if (ch >= 'A' && ch <= 'Z') 
            {
                isUpper = true;
            } 
            else if (ch >= 'a' && ch <= 'z') 
            {
                isLower = true;
            } 
            else if (ch >= 0 && ch <= '9') 
            {
                isDigit = true;
            } 
            else 
            {
                isSpecial = true;
            }

        }

        if (!isUpper) {
            System.out.println("upper case is not there");
        }
        if (isLower == false) {
            System.out.println("Lower case is not there");
        }
        if (isDigit == false) {
            System.out.println("Number is not there");
        }
        if (isSpecial == false) {
            System.out.println("Special case is not there");
        }

        if (password.length < 8) {
            System.out.println("PassWord length should be 8");
        }

        if (isUpper == true && isLower == true && isDigit == true && isSpecial == true) 
            return true;
        return false;
    

        // return isUpper && isLower && isDigit  && isSpecial;

    }

    public static void main(String[] args) {
        char[] password = { 'S', 'h', 'i', 'v', 'u' };
        boolean result = isValidPassword(password);

        if (result == true) {
            System.out.println("password is Valid");
        }
        else
        {
            System.out.println("password is InValid");
        }
    }

}
