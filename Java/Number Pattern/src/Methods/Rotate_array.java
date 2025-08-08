package Methods;

import java.util.Scanner;

public class Rotate_array {
    public static void subarray(int[] array) {
        int sum=0;
        for(int s=0;s<array.length;s++){
            for(int e=s;e<=array.length;e++){
                for(int i=s;i<e;i++){
                    sum=sum+array[i];
                }
            }
        }
        System.out.println(sum);
    }

    public static void main(String[] args) {
        int[] array = {1,2,3};
        subarray(array);
    }
}
