import java.sql.SQLOutput;
import java.util.Arrays;

public class MergeSortedArrays {

    public static void main(String[] args) {
        int[] nums1 = {1,2,3,0,0,0};
        int[] nums2 = {2,5,6};
        int m = 3, n =3;
        for(int num :merge(nums1,m, nums2, n))
        {
            System.out.print( num +" ,");
        }

    }

    public static int[] merge(int[] nums1, int m, int[] nums2, int n) {

        int r1 = m-1 , r2 = n-1;

        for(int w = m + n -1; w >=0 ; w --)
        {
            if(r1 >= 0 && r2 >= 0)
            {
                nums1[w] = nums1[r1] > nums2[r2] ? nums1[r1--] : nums2[r2--];
            }else if(r1 >=0 )
            {
                nums1[w] = nums1[r1--];
            } else if(r2 >=0 )
            {
                nums1[w] = nums2[r2--];
            }
        }
        return nums1;
    }
}
