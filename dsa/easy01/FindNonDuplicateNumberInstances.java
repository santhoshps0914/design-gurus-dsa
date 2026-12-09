package dsa.easy01;

import java.util.HashSet;
import java.util.Set;

public class FindNonDuplicateNumberInstances {

    static void main() {

        int[] arr= {2,2,2,1,1};
                //{2, 3, 3, 3, 6, 9, 9};

        int nonDuplicateInstances = getNonDuplicateInstances(arr);

        System.out.println("no of non duplicate instances are : "+nonDuplicateInstances);

    }

    private static int getNonDuplicateInstances(int[] arr) {

        Set<Integer> set = new HashSet<>();

        for (Integer num : arr){
            set.add(num);
        }
        return set.size();
    }


}
