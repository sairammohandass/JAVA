package org.example;

public class BinarySearch {
    public static void main(String[] args) {

        int[] arr={2,3,4,6,86,96,105,160}; //
        int target = 105;
        System.out.println(binary(arr,target));
    }

    public static int binary(int[] arr, int target){
            int start = 0;
            int end = arr.length - 1;
            //3
//        System.out.println(mid);
        while (start<=end) {//
            int mid = (start + end) / 2;
            if (arr[mid]>target){//
                end=mid-1;
            }else if (arr[mid]<target){//

                start = mid+1;
            }else{
                if (arr[mid]==target){
                    return  mid;
                }
            }
        }
        return -1;


    }
}
