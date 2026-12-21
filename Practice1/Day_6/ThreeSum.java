package Day_6;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
public class ThreeSum {
    List<List<Integer>> bruteForce(int []arr){
        Set<List<Integer>> st = new HashSet<>();

        for(int i =0 ;i<arr.length;i++){
            for(int j =i+1 ;j<arr.length;j++){
                for(int k =j+1;k<arr.length;k++){
                    if(arr[i]+arr[j]+arr[k]==0){
                        List<Integer> list = Arrays.asList(
                            arr[i],arr[j],arr[k]
                        );
                        Collections.sort(list);
                        st.add(list);
                    }
                }
            }
        }
        List<List<Integer>> result =new ArrayList<>(st);
        return result;
    }

    List<List<Integer>> advance(int []arr){
        Set<List<Integer>> st = new HashSet<>();
        
        for(int i = 0; i<arr.length; i++){
            HashSet<Integer> hash = new HashSet<>();
            for(int j = i+1;j<arr.length;j++){
                int three = -(arr[i]+arr[j]);
                
                if(hash.contains(three)){
                    List<Integer>li=Arrays.asList(
                        arr[i],arr[j],three
                    );
                    Collections.sort(li);
                    st.add(li);
                }
                hash.add(arr[j]);
            }
        }   
        List<List<Integer>> result =new ArrayList<>(st);     
        return result;
    }

    List<List<Integer>> optimize(int []arr){
        int n=arr.length;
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
        
        Set<List<Integer>> st = new HashSet<>();
        for(int i = 0;i<arr.length;i++){
            if(i>0 && arr[i]==arr[i-1]) continue;
            int j = i+1;
            int k = arr.length-1;

            while(j<k){
                int three= arr[i]+arr[j]+arr[k];
                if(three>0)
                    k--;
                else if(three<0)
                    j++;
                else{
                    List<Integer> li =Arrays.asList(
                        arr[i],arr[j],arr[k]
                    );
                    st.add(li);
                    j++;
                    k--;
                    while(j<k && arr[j]==arr[j-1]) j++;
                    while(j<k && arr[k]==arr[k+1]) k--;
                }

                    
            }
        }
        List<List<Integer>> result =new ArrayList<>(st);

        return result;
    }
    
    public static void main(String[] args) {
        ThreeSum obj=new ThreeSum();
        int []arr={-1, 0, 1, 2, -1, -4};
        for(List<Integer> ls : obj.optimize(arr)){
            System.out.println(ls);
        }
    }
}