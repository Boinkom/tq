package org.example;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {

//        List<Integer> list = new ArrayList<>(Arrays.asList(1,1,1, 2,2,2, 3,3,3));
//
//        List<Integer> newList =  list.stream()
//        .distinct()
//        .collect(Collectors.toList());
//
//        System.out.println(newList);

        int[] nums = {1,1,1, 2,2,2, 3,3,3};

        int newLength = removeDuplicate(nums);

        int[] result = Arrays.copyOf(nums, newLength);
        System.out.println(Arrays.toString(result));
    }

    public static int removeDuplicate(int[] nums) {
        if(nums.length == 0 ) return 0;

        int j = 1;

        for (int i = 1; i < nums.length; i++) {
            if (nums[i] != nums[i - 1]) {
                nums[j] = nums[i];
                j++;
            }
        }
        return j;
    }
}