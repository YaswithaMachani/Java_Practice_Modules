import java.util.HashSet;
import java.util.LinkedHashSet;

public class FDSTEST {
    public static void main(String[] args) {
        int arr[]={1,5,8,6,3,4,9};
        LinkedHashSet<Integer>hSet=new LinkedHashSet<>();
        for(int i=0;i<arr.length;i++){
            hSet.add(i);
        }
        System.out.println(hSet);
    }
}
