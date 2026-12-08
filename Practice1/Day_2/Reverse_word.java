package Day_2;


public class Reverse_word {
    // public String reverseWords(String str) {
    //     String answer=" ";
    //     int end= str.length()-1;
    //     while(end>=0){
    //         char ch= str.charAt(end);
    //         if(ch==' '){
    //             end--;
    //             continue;
    //         }

    //         //Moiving start
    //         int start = end;
    //         while(start>=0 && str.charAt(start)!=' '){
    //             start--;
    //         }
    //         //append the word
    //         answer+=str.substring(start+1, end+1)+" ";

    //         end=start-1;

    //     }
    //     return answer.trim();
    // }

    public String reverseWords(String str) {
        String answer="";
        String words[] = str.split(" +");
        for(int i =words.length-1;i>=0;i--){
            answer+=words[i]+" ";
        }

        return answer.trim();
    }

        public static void main(String[] args) {
            Reverse_word obj=new Reverse_word();
            String str = obj.reverseWords("The sky           is Blue");
            System.out.println("Revers string is: "+str);
        }

}
