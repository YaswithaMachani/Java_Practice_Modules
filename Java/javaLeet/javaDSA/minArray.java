public class minArray {
    public static void printArray(int a[]){
        for(int i=0;i<a.length;i++){
            System.out.println(a[i]+" ");
        }
    }
    public static int displayMinArray(int a[]){
        int min=a[0];
        for(int i=1;i<a.length;i++){
            if(a[i]<min){
                min=a[i];
            }
        }
        System.out.println();
        return min;
    }
    public static int displayMaxArray(int a[]){
        int max=a[0];
        for(int i=1;i<a.length;i++){
            if(a[i]>max){
                max=a[i];
            }
        }
        System.out.println();
        return max;
    }
    public static void main(String[] args) {
        int[]a={7,4,8,3,8};
        printArray(a);
        int min=displayMinArray(a);
        System.out.println("Minimun value is"+min);
        int max=displayMaxArray(a);
        System.out.println("Minimun value is"+max);
   
    }
}