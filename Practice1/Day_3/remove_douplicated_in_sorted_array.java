package Day_3;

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
    
    public static void main(String[] args) {
        int arr[]={3,2,2,3};
        remove_douplicated_in_sorted_array obj=new remove_douplicated_in_sorted_array();
        int result = obj.removeElement(arr,3);
        System.out.println("Size is: "+result);
    }
}
