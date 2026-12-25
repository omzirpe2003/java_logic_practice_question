package Day_9;

import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedList;

public class sliding_window {
    void minSumArraySum(int arr[]){
        int sum = 0;
        for(int i =0;i<arr.length;i++){
            int min= Integer.MAX_VALUE;
            for(int j =i;j<arr.length;j++){
                if(min>arr[j]){
                    min=arr[j];
                }
                sum+=min;
            }
            
        }
        System.out.println(sum);
    }


    void findMaxInWindow(int arr[],int k){
        int n =arr.length;
        for(int i=0;i<=n-k;i++){
            int max=arr[i];
            for(int j=i;j<i+k;j++){
                if(max<arr[j])
                    max=arr[j];
            }
            System.out.println(max);
        }
    }

    public int[] maxSlidingWindow(int[] nums, int k) {
        int result[]=new int[nums.length-k+1];
        Deque<Integer> dp =new LinkedList<>();

        for(int i =0;i<nums.length;i++){
            if(!dp.isEmpty() && dp.peekFirst()<=i-k){
                dp.pollFirst();
            }
            while(!dp.isEmpty() && nums[dp.peekLast()]<=nums[i]){
                dp.pollLast();
            }
            dp.add(i);

            if(i>=k-1){
                result[i-k+1]=nums[dp.peekFirst()];
            }
        }
        return result;
    }

    // Minimum Size Subarray Sum

    public int minSubArrayLen(int target, int[] nums) {
        int min =Integer.MAX_VALUE;
        int l = 0;
        int h =0;
        int currentSum=0;
        while (h<nums.length){
            currentSum+=nums[h];
            
            while(currentSum>=target){
                min=h-l+1;
                currentSum -= nums[l];
                l++;
            }
            h++;
        }
        return min == Integer.MAX_VALUE ? 0 : min;  
    }

    public static void main(String[] args) {
        sliding_window obj= new sliding_window();
        int arr[]={2, 1, 5, 1, 3, 2};
        for(int i :obj.maxSlidingWindow(arr,3)){
            System.out.println(i);
        }
    }
}
