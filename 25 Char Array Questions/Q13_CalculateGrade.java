public class Q13_CalculateGrade 
{
    static int getNumberOfStudentsGotAGrade(char[] grade)
    {
        if(grade == null || grade.length == 0)
        {
            System.out.println("Array is null or empty");
            return -1;

        }
        int count = 0;
        for(int i = 0; i < grade.length; i++)
        {
            if(grade[i] == 'a' || grade[i] == 'A')
            {
                count++;
            }
        }
        return count;
    }
    public static void main(String[] args)
    {
        char[] grade = {};
        System.out.println(getNumberOfStudentsGotAGrade(grade));
    }
    
}
