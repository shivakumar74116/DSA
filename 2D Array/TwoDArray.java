public class TwoDArray 
{
    public static void main(String[] args)
    {
        int[][]data = {{11,12,13},
                      {21,22,23,24},
                      {31,32,33,34,35},
                      {41,42},
                      {51}
                    };
        // printTwoArray(data);
        // System.out.println();
        // System.out.println();

        // int rowNumber = 3; 
        // printRow(data,rowNumber);
        // System.out.println();
        // System.out.println();
  
        // int colNumber = 3;
        // printCol(data,colNumber);

        // printDaigonal(data);
        // printDaigonal2(data);
        printRightDaigonal(data);
        //printRightDaigonal2(data);
        // printLastElementsOfJaggedArray(data);
    }

    static void printLastElementsOfJaggedArray(int[][]data)
    {
        for(int row = 0; row < data.length; row++)
        {
            int col = data[row].length - 1;
            System.out.println(data[row][col]);
            
        }
    }

    static void printRightDaigonal2(int[][]data)
    {
        for(int row = 0; row < data.length; row++)
        {
            for(int col = 0; col < data[row].length; col++)
            {
                int col1 = data[row].length -1 - row;
                if(col == col1)
                {
                    System.out.print(data[row][col]);
                }
                else
                {
                    System.out.print(" ");
                }
                
            }
            System.out.println();
        }
    }
    static void printRightDaigonal(int[][]data)
    {
        for(int row = 0; row < data.length; row++)
        {
           int col = data.length - 1;
           System.out.println(data[row][col - row]);
        }
    }

    static void printDaigonal2(int[][]data)
    {
        if(data == null)
        {
            return;
        }
        
        
        for(int row = 0; row < data.length; row++)
        {
            for(int col = 0; col < data[row].length; col++)
            {
                if(row == col)
                {
                    System.out.print(data[row][col]);
                }
                System.out.print(" ");
            }
            System.out.println();
        }
    }

    static void printDaigonal(int[][]data)
    {
        for(int row = 0; row < data.length; row++)
        {
            for(int col = row; col <= row; col++)
            {
                System.out.println(data[row][col]);
            }
        
        }
        
    }

    static void printCol(int[][]data, int colNumber)
    {
        int colIndex = colNumber - 1;

        if(data == null)
        {
            return;
        }

        if(colIndex <= 0 || colIndex > data.length)
        {
            return;
        }

        for(int row = 0; row < data.length; row++)
        {
            if(data[row].length < colIndex)
            {
                System.out.println("No Element");
                continue;
            }
            System.out.println(data[row][colIndex] + " ");
        }
    }

    static void printTwoArray(int[][]data)
    {
        for(int row = 0; row < data.length; row++)
        {
            for(int clo = 0; clo < data[row].length;  clo++)
            {
                System.out.print(data[row][clo] + " ");
            }
            System.out.println();
        }
    }

    static void printRow(int[][]data, int rowNumber)
    {
        // if(data == null || data.length == 0)
        // {
        //     return;
        // }
        // if(rowNumber > 0 && rowNumber < data.length)
        // {
        //     for(int row = rowNumber - 1; row < data.length; row++ )
        //     {
        //         for(int col = 0; col < data[row].length; col++)
        //         {
        //             System.out.print(data[row][col] + " ");
        //         }
        //         System.out.println();
        //         break;
            
        //     }
        // }
        // return;
        
        
        if(data == null)
        {
            return;
        }

        if(rowNumber <= 0 || rowNumber > data.length)
        { 
            return;
        }

        for(int col = 0; col < data[rowNumber - 1].length; col++)
        {
            System.out.print(data[rowNumber-1][col] + " ");
        }
        
        
        
    }

    
    
}

