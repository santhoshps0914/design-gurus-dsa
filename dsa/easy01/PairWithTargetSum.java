package dsa.easy01;

import java.util.Arrays;

public class PairWithTargetSum {

    static void main() {

        int[] arr = {1, 2, 3, 4, 6};

        int targetSum = 11;

       int[] answer =  searchPairWithTwoPointers(arr,targetSum);

        System.out.println(Arrays.toString(answer));

    }

    private static int[] searchPair(int[] arr, int targetSum) {
        int first = -1;
        int second = -1;
        for (int i = 0 ; i<arr.length;i++){
            int diff = targetSum - arr[i];
            for (int j = i+1; j < arr.length; j++) {
                if (diff==arr[j]){
                    first = i;
                    second = j;
                    break;
                }
            }
        }


        return new int[] {first,second};
    }

    private static int[] searchPairWithTwoPointers(int[] arr, int targetSum) {

        int left = 0; int right = arr.length-1;
        int first = -1, second = -1;
        while (left<right){
            int sum =arr[left]+ arr[right];
            if (sum==targetSum){
                first = left;
                second = right;
                break;
            }
            else if(sum<targetSum){
                left++;
            }else{
                right--;
            }
        }
        return new int[] {first,second};
    }


}
