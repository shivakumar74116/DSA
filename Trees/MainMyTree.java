public class MainMyTree 
{
    public static void main(String[] args)
    {
        //create tree
        MyTree root = createOneBinaryTree();

        //print
        //InOder
        InOderPrint(root);
    }

    public static void InOderPrint(MyTree root)
    {
        if(root == null)
        {
            return;
        }
        
    }

    public static MyTree createOneBinaryTree()
    {
        MyTree root = new MyTree(10);

        root.left = new MyTree(20);
        root.right = new MyTree(30);

        root.left.left = new MyTree(30);
        root.left.right = new MyTree(50);

        root.right.left = new MyTree(60);
        root.right.right = new MyTree(70);

        return root;

    }


    
}
