public class TreeSolution 
{
    public static void main(String[] args)
    {
        TreeNode root = creteBinaryTree();

        System.out.println("\n PriOder");
        PriOderPrintTree(root);

        System.out.println("\n PostOder");
        PostOderPrintTree(root);

        System.out.println("\n InOder");
        InOderPrintTree(root);

        System.out.println();

        System.out.println("CountNodeInTree: "+CountNodeInTree(root));

        System.out.println(isKeyFound(root,100));

    }

    public static boolean isKeyFound(TreeNode root,int key)
    {
        
        if(root == null)
        {
            return false;
        }

        if(root.data == key)
        {
            return true;
        }

        boolean left = isKeyFound(root.left,key);
        boolean right = isKeyFound(root.right,key);

        boolean found = left || right;
        return found;  
 
    }

    // public static int getmaxValue(TreeNode root)
    // {
        
    //     if(root == null)
    //     {
    //         return 0;
    //     }

    //     int max = root.data;

    //     if(root.data)
    //     getmaxValue(root.left);



    // }

    

    public static int CountNodeInTree(TreeNode root)
    {
        if(root == null)
        {
            return 0 ;
        }

        int left = CountNodeInTree(root.left);
        int right = CountNodeInTree(root.right);

        int myNode = 1;

        int value = myNode + left + right;
        return value;


    }

    public static TreeNode creteBinaryTree()
    {
        TreeNode root = new TreeNode(10);
        // TreeNode leftChild = new TreeNode(20);
        // TreeNode rightChild = new TreeNode(30);

        //Childer of root -- 1st generation - 1st level
        root.left = new TreeNode(20);
        root.right = new TreeNode(30);

       //childern of first left child of root -- 2nd generation
       root.left.left = new TreeNode(40);
       root.left.right = new TreeNode(60);

       //childern of first right child of root
       root.right.left = new TreeNode(90);
       root.right.right = new TreeNode(100);

       return root;
    }

    public static void PrintTreeBadCode(TreeNode root)
    {
        

        System.out.println(root.data);

        System.out.println(root.left.data);
        System.out.println(root.right.data);

        System.out.println(root.left.left.data);
        System.out.println(root.left.right.data);

        System.out.println(root.right.left.data);
        System.out.println(root.right.right.data);
        
  
    }

    public static void PriOderPrintTree(TreeNode root)
    {
        if(root == null)
        {
            return;
        }
        
        System.out.print(" "+root.data);
        PriOderPrintTree(root.left);
        PriOderPrintTree(root.right);


         
    }
    

    public static void PostOderPrintTree(TreeNode root)
    {
        if(root == null)
        {
            return;
        }
        
        PostOderPrintTree(root.left);
        PostOderPrintTree(root.right);
        System.out.print(" "+root.data);

         
    }

    public static void InOderPrintTree(TreeNode root)
    {
        if(root == null)
        {
            return;
        }
        
        InOderPrintTree(root.left);
        System.out.print(" "+root.data);
        InOderPrintTree(root.right);
   
    }

    




    
}
