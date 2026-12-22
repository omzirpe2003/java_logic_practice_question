package Day_4;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Student implements Comparable<Student>{
    int  rollNo;
    String name;


    
    public Student(int rollNo, String name) {
        this.rollNo = rollNo;
        this.name = name;
    }


    public String toString() {
        return "Student [rollNo=" + rollNo + ", name=" + name + "]";
    }


    @Override
    public int compareTo(Student that) {
       if(this.rollNo%10 > that.rollNo%10){
            return 1;
        }else{
            return 0;
        }
    }
    
}


class Pro1 {
    

    public static void main(String[] args) {
        List<Student> arr= new ArrayList<>();
        // Comparator<Student> com = new Comparator<Student>() {
        //     public int compare(Student i, Student j) {
        //         if(i.rollNo%10 > j.rollNo%10){
        //             return 1;
        //         }else{
        //             return 0;
        //         }
        //     };
        // };  
        
        arr.add(new Student(45,"Om Zirpe"));
        arr.add(new Student(15,"Pooja Zirpe"));
        arr.add(new Student(25,"Archana Zirpe"));
        arr.add(new Student(1,"Gurudas Zirpe"));
        System.out.println(arr);
        Collections.sort(arr);
        for(Student arrr : arr)
            System.out.println(arrr);

    }

}
