import java.util.HashMap;
import java.util.HashSet;

class Sub_Array{
    void printSubArray(int[] arr){
        int sum=Integer.MIN_VALUE;
        for(int i =0;i<arr.length;i++){
            int tempSum = 0;
            for(int j =i;j<arr.length;j++){
                tempSum+=arr[j];
                if(sum<tempSum)
                    sum=tempSum;
            }
            
        }
        System.out.println(sum);
    }

    int subArraySum(int[] arr){
        int sum = Integer.MIN_VALUE;
        int temp=0;
        int start=-1;
        int end=-1;
        int st=0;
        for(int i = 0 ;i<arr.length;i++){
            if(temp==0)
                st=i;
            temp+=arr[i];
            
            if(sum<temp){
                sum=temp;
                start=st;
                end=i;

            }
            
            if(temp<0){
                temp=0;
            }
        }
        for(int i = start;i<=end;i++){
            System.out.print(arr[i]+"\t");
        }
        System.out.println(" ");
        System.out.println(sum);
        return sum>0?sum:0;
    }

    double subArray(int []arr,int k){
        int l=0;
        int r = k;
        int maxSum= Integer.MIN_VALUE;
        while(r<=arr.length){
            int sum = 0;
            for(int i =l;i<r;i++){
                sum+=arr[i];
                System.out.print(arr[i]+"\t");
            }
            System.out.println("Sum is: "+sum);
            if(maxSum<sum)
                maxSum=sum;
            System.out.println(" ");
            l++;
            r++;
            
        }
        System.out.println("Max Sum is: "+maxSum);
        return (double) maxSum/k;
    }


    double sumArray(int []arr,int k){
        int sum = 0;
        for(int i =0;i<k;i++){
            sum+=arr[i];
        }

        int maxSum = sum ;
        for(int i =k;i<arr.length;i++){
            int max = (sum + arr[i]) - arr[i-k];
            maxSum= maxSum<max?max:maxSum;
        }

        return (double) maxSum/k;
    }

    public boolean isVowel(char ch) {
        return ch == 'a' || ch == 'e' ||
               ch == 'i' || ch == 'o' ||
               ch == 'u';
    }
    int vovelInArray(char []arr,int k){
        int count = 0;
        for(int i =0;i<k;i++){
            if(isVowel(arr[i]))
                count++;
        }

        int maxCount = count ;
        for(int i =k;i<arr.length;i++){
            if(isVowel(arr[i]))
                count++;
            if(isVowel(arr[i-k]))
                count--;
            if(maxCount<count)
                maxCount=count;
        }
        String str="";
        

        return maxCount;
    }


    public static void main(String[] args) {
        Sub_Array obj =new Sub_Array();
        int arr[]={1,12,-5,-6,50,3};
        char arr2[]= {'a','b','c','i','i','i','d','e','f'};
        System.out.println(obj.vovelInArray(arr2,4));
    }
}
