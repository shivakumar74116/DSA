public class Array2D 
{
    public static void main(String[] args)
    {
        int[][] arr = {{3,5,9},
                        {7,6,2},
                        {4,8,7}};

        

        //print arr
        System.out.println("Print All Elements");
        printTwoDArray(arr);
        System.out.println();
        

        //1 Sum
        System.out.println("Sum of Elements");
        System.out.println(getSumOfarrElements(arr));
        System.out.println();

        //2 Find Max
        System.out.println("Max Element In Array");
        int result2 = getmaxValue(arr);
        System.out.println(result2);
        System.out.println();

        //3 Find min
        System.out.println("Min Element In Array");
        int result3 = getminValue(arr);
        System.out.println(result3);
        System.out.println(); 

        //4 EvenCount And OddCount
        System.out.println("Count Of Even And Odd Ele");
        int[] count = getEvenCountAndOddCount(arr);
        System.out.print("even Count: " + count[0] + "  Odd Count: " + count[1]);
        System.out.println();
        System.out.println();

        //5 search Element
        int key = 2;
        System.out.println("key is found in array");
        boolean result5 = isKeyFound(arr,key);
        System.out.println(result5);
        System.out.println();
        System.out.println();

        //6 Scalar
        System.out.println("Scalar Matrix: "); 
        int scalar = 2;
        int[][]result = scalarMultiplication(arr,scalar);
        for(int row = 0; row < result.length; row++)
        {
            for(int col = 0; col < result[row].length; col++)
            {
                System.out.print(result[row][col] + " ");
            }
            System.out.println();
        }
        System.out.println();
        System.out.println();

        //7 main Daigonal
        System.out.println("Main Daigonal");
        printMainDaigonal(arr);
        System.out.println();
        System.out.println();

        //8 Right Daigonal
        System.out.println("Main Daigonal");
        printSecDaigonal(arr);
        System.out.println();
        System.out.println();


        //9 Find Sum of all even Elements
        int result9 = getSumOfEvenElements(arr);
        System.out.println(" Sum of Even Elements: " + result9);
        System.out.println();
        System.out.println();

        //10 Find Sum of each row
        System.out.println("Sum Of Each Row");
        int[] result10 = getSumOfEachRow(arr);
        for(int i = 0; i < result10.length; i++)
        {
            System.out.println(result10[i]);
        }
        System.out.println();
        System.out.println();

        //11 Find Sum Each Columns
        System.out.println("Sum Of Each Columns");
        int[] result11 = getSumOfColumns(arr);
        for(int i = 0; i < result11.length; i++)
        {
            System.out.print(result11[i] + " ");
        }
        System.out.println();
        System.out.println();

        //12 Find Sum Of Elements greater then 50
        int num = 50;
        int result12 = getSumOfElementsGreaterThan50(arr,num);
        System.out.println("Sum Of Elements Greater Than 50: " + result12);
        System.out.println();
        System.out.println();


        //13 Find Max in every row
        System.out.println("Maximum Element In Every Row");
        int[] result13 = getMaxInEveryRow(arr);
        for(int i = 0; i < result13.length; i++)
        {
            System.out.println(result13[i]);
        }
        System.out.println();
        System.out.println();

        //14 find min Even
        int result14 = getMinEvenEle(arr);
        System.out.println("Min Even Value: " + result14);
        System.out.println();
        System.out.println();

        //15 multiply only the main Daigonal by 10
        System.out.println("multiply only the main Daigonal by 10");
        getMainDaigonalMultiplyBy10(arr);
        System.out.println();
        System.out.println();

        //16 count how many time an elements occurs
        int ele = 5;
        int result16 = getCountOfElementsOccur(arr,ele);
        System.out.println("Element" + ele + "occurs: " + result16 + " times");
        System.out.println();
        System.out.println();

        //17 Search Elements only in main Daigonal
        int element = 3;  
        boolean result17 = isElementFound(arr,element);
        System.out.println("Element is Found: "+ result17 );
        System.out.println();
        System.out.println();

        //18 Print X
        System.out.println("Print X");
        printX(arr);
        System.out.println();
        System.out.println();

        //19 leetCode 1572 -- Matrix Daigonal Sum
        int resullt19 = getSumOfMatrixDaigonal(arr);
        System.out.println("Matrix Daigonal Sum: "+ resullt19);
        System.out.println();
        System.out.println();

        //20 leetCode 867 Transpose Matrix
        System.out.println("Transpose Matrix");
        int [][] result20 = transpose(arr);
        for(int row = 0; row < result20.length; row++)
        {
            for(int col = 0; col < result20[row].length; col++)
            {
                System.out.print(result20[row][col] + " ");
            }
            System.out.println();
            
        }
        System.out.println();
        System.out.println();

        //21 leetCode 566 -- Reshape The Matrix
        /* 
        int r = 1;
        int c = 4;
        int[][] result21 = matrixReshape(arr,r,c);
        for(int row = 0; row < result21.length; row++)
        {
            for(int col = 0; col < result21[row].length; col++)
            {
                System.out.print(arr[row][col]+ " ");
            }
            System.out.println();
        }
            */
         
    }
    /* 
    static int[][] matrixReshape(int[][]arr,int r, int c)
    {
        if(arr.length * arr[0].length != r*c)
        {
            return new int[][]{{0,0},{0,0}};
        }
        int [][] result = new int[r][c];
        for(int row = 0; row < arr.length; row++)
        {
            for(int col = 0; col < arr[row].length; col++)
            {
                result[row][col] = arr[row][col];
            }
        }
        return result;
    }
        */

    static int[][] transpose(int[][]arr)
    {
        int [][]result = new int[arr[0].length][arr.length];
        for(int col = 0; col < arr[0].length; col++)
        {
            for(int row = 0; row < arr.length; row++)
            {
                result[col][row] = arr[row][col];

            }
        }
        return result;
    }

    static int getSumOfMatrixDaigonal(int[][]arr)
    {
        int sum = 0;
        for(int row = 0; row < arr.length; row++)
        {
            for(int col = 0; col < arr[row].length; col++)
            {
                if(row == col || row + col == arr.length - 1)
                {
                    sum = sum + arr[row][col];
                }
                
            }
            
        }
        return sum;
    }
    
    static void printX(int[][]arr)
    {
        for(int row = 0; row < arr.length; row++)
        {
            for(int col = 0; col < arr[row].length; col++)
            {
                if(row == col)
                {
                    System.out.print(arr[row][col]);
                }
                
                if(row + col == arr.length - 1 )
                {
                    if(row != col)
                    {
                        System.out.print(arr[row][col]);
                    }
                    
                }

                System.out.print(" ");
            }
            System.out.println();
        }
    }
    
    static boolean isElementFound(int[][]arr, int element)
    {
        boolean found = false;
        for(int row = 0; row < arr.length; row++)
        {
            for(int col = 0; col < arr[row].length; col++)
            {
                if(row == col)
                {
                    if(element == arr[row][col])
                    {
                        found = true;
                    }
                }
            }
        }
        return found;
    }

    static int getCountOfElementsOccur(int[][]arr, int ele)
    {
        int count = 0;
        for(int row = 0; row < arr.length; row++)
        {
            for(int col = 0; col < arr[row].length; col++)
            {
                if(arr[row][col] == ele)
                {
                    count++;
                }
            }
        }
        return count;
    }

    static void getMainDaigonalMultiplyBy10(int[][]arr)
    {
        int [][]result = new int[arr.length][arr[0].length];
        for(int row = 0; row < arr.length; row++)
        {
            for(int col = 0; col < arr[row].length; col++)
            {
                if(row == col)
                {
                    result[row][col] = arr[row][col] * 10;
                    System.out.print(result[row][col]);

                }
                else
                {
                    System.out.print(" ");
                }
                
            }
            System.out.println();
        }
        
    }

    static int getMinEvenEle(int[][]arr)
    {
        int min = Integer.MAX_VALUE;
        for(int row = 0; row < arr.length; row++)
        {
            for(int col = 0; col < arr[row].length; col++)
            {
                if(arr[row][col] % 2 == 0)
                {
                    if(arr[row][col] < min)
                    {
                        min = arr[row][col];
                    }
                }
            }
        }
        return min;
    }

    static int[] getMaxInEveryRow(int[][]arr)
    {
        int[] result = new int[arr.length];
        int k = 0;

        for(int row = 0; row < arr.length; row++)
        {
            int max = arr[row][0];
            for(int col = 1; col < arr[row].length; col++)
            {
                if(arr[row][col] > max)
                {
                    max = arr[row][col];
                }
            }
            result[k] = max;
            k++;

        }
        return result;

    }

    static int getSumOfElementsGreaterThan50(int[][]arr,int num)
    {
        int sum = 0;
        for(int row = 0; row < arr.length; row++)
        {
            for(int col = 0; col < arr[row].length; col++)
            {
                if(arr[row][col] > num)
                {
                    sum = sum + arr[row][col];
                }
            }
        }
        return sum;
    }

    static int[] getSumOfColumns(int[][]arr)
    {
        int[] result = new int[arr[0].length];
        int k = 0;
        for(int col = 0; col < arr[0].length; col++)
        {
            int colSum = 0; 
            for(int row = 0; row < arr.length; row++)
            {
                colSum = colSum + arr[row][col];
            }
            
            result[k] = colSum;
            k++;

        }
        return result;
    }

    static int[] getSumOfEachRow(int[][]arr)
    {
        int[]result = new int[arr.length];
        int k = 0;
        
        
        for(int row = 0; row < arr.length; row++)
        {
            int rowSum = 0;
            for(int col = 0; col < arr[row].length; col++)
            {
                rowSum = rowSum + arr[row][col];

            }
            result[k] = rowSum;
            k++;
        }
        return result;
    }

    static int getSumOfEvenElements(int[][]arr)
    {
        int evenSum = 0;
        for(int row = 0; row < arr.length; row++)
        {
            for(int col = 0; col < arr[row].length; col++)
            {
                if(arr[row][col] % 2 == 0)
                {
                    evenSum = evenSum + arr[row][col];
                }
                
            }
        }
        return evenSum;
    }

    static void printSecDaigonal(int[][] arr)
    {
        for(int row = 0; row < arr.length; row++ )
        {
            for(int col = 0; col < arr[row].length; col++)
            {
                if(row + col == arr.length - 1)
                {
                    System.out.print(arr[row][col]);
                }
                System.out.print(" ");
            }
            System.out.println();
        }
    }

    static  void printMainDaigonal(int[][]arr)
    {
        for(int row = 0; row < arr.length; row++)
        {
            for(int col = 0; col < arr[row].length; col++)
            {
                if(row == col)
                {
                    System.out.print(arr[row][col]);
                }
                System.out.print(" ");

            }
            System.out.println();
            
        }
    }

    static boolean isKeyFound(int[][]arr,int key)
    {
        boolean found = false;

        for(int row = 0; row < arr.length; row++)
        {
            for(int col = 0; col < arr[row].length; col++)
            {
                if(arr[row][col] == key)
                {
                    found = true;
                    break;
                }
            }
        }
        return found;
    }

    static int[] getEvenCountAndOddCount(int[][]arr)
    {
        int evenCount = 0;
        int oddCount = 0;

        for(int row = 0; row < arr.length; row++)
        {
            for(int col = 0; col < arr[row].length; col++)
            {
                if(arr[row][col] % 2 == 0)
                {
                    evenCount++;
                }
                else
                {
                    oddCount++;
                }
                

            }
        }
        return new int[]{evenCount, oddCount};
    }

    static int getminValue(int[][]arr)
    {
        int min = Integer.MAX_VALUE;
        for(int i = 0; i < arr.length; i++)
        {
            for(int j = 0; j < arr[i].length; j++)
            {
                if(min > arr[i][j])
                {
                    min = arr[i][j];
                }

            }
        }
        return min;
    }
    

    static int getmaxValue(int[][] arr)
    {
        int max = Integer.MIN_VALUE;
        for(int i = 0; i < arr.length; i++)
        {
            for(int j = 0; j < arr[i].length; j++)
            {
                if(max < arr[i][j])
                {
                    max = arr[i][j];
                }

            }
        }
        return max;
    }

    static void printTwoDArray(int[][] arr)
    {
        for(int row = 0; row < arr.length; row++)
        {
            for(int col = 0; col < arr[row].length; col++)
            {
                System.out.print(arr[row][col] + " ");
            }
            System.out.println();
        }
        
    }


    static int getSumOfarrElements(int[][] arr)
    {
        int sum = 0;
        for(int row = 0; row < arr.length; row++)
        {
            for(int col = 0; col < arr[row].length; col++)
            {
                sum = sum + arr[row][col];
            }
            
        }
        return sum;
    }


    static int [][] scalarMultiplication(int[][]arr, int scalar)
    {
        int [][]result = new int[arr.length][arr.length];
        for(int row = 0; row < arr.length; row++)
        {
            for(int col = 0; col < arr[row].length; col++)
            {
                result[row][col] = arr[row][col]*scalar;
            }
        }
        return result;

    }
    
    
}


