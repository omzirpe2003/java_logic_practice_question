public class reverse_vovel {
    String reverseVovel(String str){
        int i =0 ;
        int j= str.length()-1;
        char []arr=str.toCharArray();
        System.out.println(str);
        while(i<j){
            
            
            if(!isVoval(arr[i])){
                i++;
                continue;
            }
            if(!isVoval(arr[j])){
                j--;
                continue;
            }


            char ch=arr[i];
            arr[i]=arr[j];
            arr[j]=ch;
            i++;
            j--;


        }
        return new String(arr);
    }

    boolean isVoval(char ch){
        return ch=='a' || ch =='e' || ch =='i' || ch =='o' || ch =='u' || ch =='A' || ch =='E' || ch =='I' || ch =='O' || ch =='U'; 
    }

    public static void main(String[] args) {
        reverse_vovel obj=new reverse_vovel();
        String str = obj.reverseVovel("icecream");
        System.out.println(str);
    }
}
