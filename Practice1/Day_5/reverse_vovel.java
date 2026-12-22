public class reverse_vovel {
    public int maxArea(int[] height) {
        int cap=0;
        for(int i=0 ;i<height.length;i++){
            for(int j = i+1;j<height.length;j++){
                int w= j-i;
                int h = height[j]>height[i]?height[i]:height[j];
                int a= w*h;
                cap = cap<a?a:cap;
            }
        }
        return cap;
    }

    public int maxAreaOpt(int []height){
        int cap = 0;
        int i =0;
        int j= height.length-1;
        while(i<j){
            int w= j-i;
            int h = height[j]>height[i]?height[i]:height[j];
            int a= w*h;
            cap = cap<a?a:cap;
            if(height[i]>height[j])
                j--;
            else
                i++;
        }

        return cap;
    }
    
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
        // String str = obj.reverseVovel("icecream");
        int arr[]={1, 8, 6, 2, 5, 4, 8, 3, 7};
        System.out.println(obj.maxAreaOpt(arr));

        //System.out.println(str);
    }
}
