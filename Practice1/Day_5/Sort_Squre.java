class Demo{
    int[] sortAndSqure(int[] arr){
        int n = arr.length;
        for(int i =0 ;i<n;i++){
            arr[i]=arr[i]*arr[i];
        }
        for(int i =0;i<n;i++){
            int min= i;
            for(int j = i ;j<n;j++){
                if(arr[j]<arr[min])
                    min = j;
            }
            int temp =arr[i];
            arr[i]=arr[min];
            arr[min]=temp;
            
        }
        for(int x:arr)
            System.out.print(x+"\t");
        System.out.println(" ");
        return arr;
    }

    public static void main(String[] args) {
        Demo obj=new Demo();
        int []arr={-4,-1,0,3,10};
        obj.sortAndSqure(arr);
    }
}