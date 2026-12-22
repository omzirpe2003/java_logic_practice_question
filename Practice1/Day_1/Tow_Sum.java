
class Pro1{
    public static void main(String[] args) {
        int arr[]= {3,2,4};
        int target= 6;
        // for(int i=0;i<arr.length;i++){
        //     for(int j =i+1;j<arr.length;j++){
        //         int sum = arr[i] + arr[j];
        //         if(sum ==target){
        //             System.out.println("Index at : "+i+" and "+j);
        //         }
        //     }
        // }
        int i =0 ;
        int j = arr.length - 1;
        while(i<=j){
            int sum =arr[i]+arr[j];
            if(sum == target){
                System.out.println("["+i+", "+j+"]");
                break;
            }else if(target>sum){
                i++;
            }else{
                j--;
            }
        }

    }
}
