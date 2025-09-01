public class PrintArray{
    public void printArray(int []array){
        int n=array.length;
        for (int i=0;i<n;i++){
            System.out.print(array[i]+" ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        PrintArray arr=new PrintArray();
        arr.printArray(new int []{1,2,3,4,5});

    }
}