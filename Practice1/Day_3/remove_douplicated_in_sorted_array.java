package Day_3;

import java.util.Arrays;

public class remove_douplicated_in_sorted_array {
    public int removeDuplicates(int[] nums) {
        int k=0;
        int i=0;
        int j=i+1;
        while(j<=nums.length-1){
            if(nums[i]!=nums[j]){
                nums[i+1]=nums[j];
                i++;
                j++;
                ++k;
            }else{
                j++;
            }
        }


        return k+1;   
    }


    public int removeElement(int[] nums, int val) {
        int i =0;
        int j=0;
        while(j<=nums.length-1){
            if(nums[j]!=val){
                System.out.println("value of j "+nums[j]);
                System.out.println("value of i "+nums[i]);
                nums[i]=nums[j];
                i++;
            }
            j++;
            
        }
        for(int x:nums){
            System.out.print(x+"\t");
        }
        return i;   
    }

    // public void moveZeroes(int[] nums) {
    //     int index=0;
    //     int zeros=0;
    //     for(int i=0;i<nums.length;i++){
    //         if(nums[i]==0){
    //             zeros++;
    //         }
    //     }
    //     for(int i=0;i<nums.length;i++){
    //         if(nums[i]!=0){
    //             nums[index++]=nums[i];
    //         }
    //     }

    //     for(int i=zeros+1;i<nums.length;i++){
    //         nums[i]=0;
    //     }
    //     for(int i=0;i<nums.length;i++){
    //         System.out.print(nums[i]+"\t");
    //     }
    //     System.out.println("");
    // }

    public void moveZeroes(int[] nums) {
        int i =0;
        int j= 0;
        while (j<nums.length){
            if(nums[j]!=0){
                int temp=nums[i];
                nums[i]=nums[j];
                nums[j]=temp;
                i++;
            }
            j++;
           
        }
        for(int x:nums){
            System.out.print(x+"\t");
        }
        System.out.println(" ");
    }

    // public void merge(int[] nums1, int m, int[] nums2, int n) {
    //     int arr []=new int[m+n];
    //     int i=0;
    //     int j=0;
    //     int index=0;
    //     while(i<m && j<n){
    //         if(nums1[i]<=nums2[j]){
    //             arr[index++]=nums1[i++];

    //         }else{
    //             arr[index++]=nums2[j++];
    //         }
    //     }
    //     while(i<m){
    //         arr[index++]=nums1[i++];
    //     }
    //     while(j<n){
    //         arr[index++]=nums2[j++];
    //     }
    //     for(int x:arr){
    //         System.out.print(x+"\t");
    //     }
    //     System.out.println(" ");

    // }
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int i =m-1;
        int j=0;


        while(i>=0 & j<n){
            if(nums1[i]>nums2[j]){
                int temp=nums1[i];
                nums1[i]=nums2[j];
                nums2[j]=temp;
                i--;
                j++;
            }else{
                break;
            }
        }   
        
        for(int ii = 0 ;ii<m;ii++){
            int min = ii;
            for(int jj = ii+1 ;jj<m;jj++){
                if(nums1[min]>nums1[jj])
                    min=jj;
            }

            int temp= nums1[min];
            nums1[min]=nums1[ii];
            nums1[ii]=temp;
        }
        Arrays.sort(nums2);
        
        for(int x:nums1){
            System.out.print(x+"\t");
        }
        System.out.println(" ");

        for(int x:nums2){
            System.out.print(x+"\t");
        }
        System.out.println(" ");
    }
    
    public static void main(String[] args) {
        int arr1[]={1,2,3};
        int arr2[]={2,5,6};
        remove_douplicated_in_sorted_array obj=new remove_douplicated_in_sorted_array();
        // int result = obj.removeElement(arr,3);
        // System.out.println("Size is: "+result);


        obj.merge(arr1,3,arr2,3);
    }
}
