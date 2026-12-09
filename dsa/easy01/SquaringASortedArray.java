package dsa.easy01;

import java.util.Arrays;

public class SquaringASortedArray {

    static void main() {

        int[] arr = {-2, -1, 0, 2, 3};


        int[] squaresArray = makeSquares(arr);

        System.out.println("Squares of a given arr: "+ Arrays.toString(arr)+" is : "+Arrays.toString(squaresArray));

    }

    private static int[] makeSquares(int[] arr) {

        int[] squares = new int[arr.length];
        int i = 0;
        for (int num : arr){
            int result = num*num;
            squares[i++] = result;
        }

        Arrays.sort(squares);

        return squares;
    }

}
