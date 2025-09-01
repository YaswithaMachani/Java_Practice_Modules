import java.util.*;
public class RemoveDuplicates {
    public void removeduplicate(int[] a,int size){
        for(int i=0;i<a.length;i++){
            for(int j=0;j<a.length;j++){
                if(a[i]==a[j]){
                    for(int k=j;k<a.length-1;k++){
                        a[k+1]=a[k];
                    }
                    size--;
                    j--;
                }
            }
        }
        for(int i=0;i<size;i++){
            System.out.println(a[i]);
        }
    }
    public static void main(String[] a){
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[] arr = new int[size];
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        RemoveDuplicates rd = new RemoveDuplicates();
        rd.removeduplicate(arr, size);
    }
}
/*
 import java.util.Arrays;

class RemoveDuplicates {
    public int removeDuplicates(int[] nums) {
        if (nums.length == 0) return 0;

        int i = 0; // pointer for the position of the last unique element

        for (int j = 1; j < nums.length; j++) {
            if (nums[j] != nums[i]) {
                i++; // move i forward to the next unique position
                nums[i] = nums[j]; // copy the next unique element
            }
        }

        // Return the number of unique elements
        return i + 1;
    }

    public static void main(String[] args) {
        RemoveDuplicates rd = new RemoveDuplicates();

        int[] nums1 = {1, 1, 2};
        int k1 = rd.removeDuplicates(nums1);
        System.out.println("Output: " + k1 + ", nums = " + Arrays.toString(Arrays.copyOf(nums1, k1)) + ", remaining: " + Arrays.toString(Arrays.copyOfRange(nums1, k1, nums1.length)));

        int[] nums2 = {0, 0, 1, 1, 1, 2, 2, 3, 3, 4};
        int k2 = rd.removeDuplicates(nums2);
        System.out.println("Output: " + k2 + ", nums = " + Arrays.toString(Arrays.copyOf(nums2, k2)) + ", remaining: " + Arrays.toString(Arrays.copyOfRange(nums2, k2, nums2.length)));
    }
}

 */
