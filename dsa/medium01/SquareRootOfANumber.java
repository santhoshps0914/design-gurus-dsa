package dsa.medium01;

public class SquareRootOfANumber {

    static void main() {

        int n = 2147395600;

        int answer = findSquareRootOfANumberByBinarySearch(n);

        System.out.println("square root of a num: "+n+" is "+answer);

    }

    private static int findSquareRootOfANumber(int n) {

        int ans = 0;

        for (int i = 1; i<=n; ++i){

            if (i * i <= n){
                ans = i;
            }

        }
        return ans;
    }

    private static int findSquareRootOfANumberByBinarySearch(int n) {

        int low = 1;
        int high = n;
        int ans = 1;

        if (n == 0 || n == 1) {
            return n;
        }

        while(low<=high){

            int mid = low + (high-low)/2;

            if (mid<=n/mid){
                ans = mid;
                low = mid+1;
            }else {
                high = mid-1;
            }

        }

        return ans;


    }


}
