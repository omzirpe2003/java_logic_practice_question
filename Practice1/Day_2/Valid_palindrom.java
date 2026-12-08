package Day_2;

public class Valid_palindrom {
    // public static void main(String[] args) {
    //     String str= "abaa";
    //     int i =0 ;
    //     int j= str.length()-1;
    //     boolean isPalindrom=true;
    //     while (i<j){
    //         if(str.charAt(i)!=str.charAt(j)){
    //             isPalindrom=false;
    //         }
    //         i++;
    //         j--;

    //     }
    //     System.out.println("Given String is " + (isPalindrom ? "Palindrome" : "Not a Palindrome"));
    // }

     boolean checkAlphanumericValue(char ch) {
        if ((ch >= 65 && ch <= 90) ||
            (ch >= 97 && ch <= 122) ||
            (ch >= 48 && ch <= 57)) {
            return true;
        }

        return false;
    }

    boolean isPalindrome(String str){
        int i = 0;
        int j = str.length()-1;
        str=str.toLowerCase();
        while(i<j){
            if(!checkAlphanumericValue(str.charAt(i))){
                i++;
                continue;
            }
            if(!checkAlphanumericValue(str.charAt(j))){
                j--;
                continue;
            }
            if(str.charAt(i)!=str.charAt(j))
                return false;
            i++;
            j--;
        }
        return true;
    }
    public static void main(String[] args) {
        Valid_palindrom obj=new Valid_palindrom();
        boolean result= obj.isPalindrome("race a car");
        System.out.println("Given string is "+(result?"Palindrom":"Not a Palindrom"));
    }
}
