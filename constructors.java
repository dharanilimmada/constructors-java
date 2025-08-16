🔹 String Problems

1. Palindrome Check

public class Palindrome {
    public static void main(String[] args) {
        String str = "madam";
        String rev = "";
        for(int i=str.length()-1;i>=0;i--){
            rev += str.charAt(i);
        }
        if(str.equals(rev)) System.out.println("Palindrome");
        else System.out.println("Not Palindrome");
    }
}


2. Anagram Check

import java.util.Arrays;
public class Anagram {
    public static void main(String[] args) {
        String s1 = "listen", s2 = "silent";
        char[] a = s1.toCharArray();
        char[] b = s2.toCharArray();
        Arrays.sort(a);
        Arrays.sort(b);
        if(Arrays.equals(a,b)) System.out.println("Anagram");
        else System.out.println("Not Anagram");
    }
}


3. Reverse a String

public class ReverseString {
    public static void main(String[] args) {
        String s = "Hello";
        String rev = "";
        for(int i=s.length()-1;i>=0;i--){
            rev += s.charAt(i);
        }
        System.out.println(rev);
    }
}

🔹 Array Problems

4. Largest and Smallest Element

public class LargestSmallest {
    public static void main(String[] args) {
        int[] arr = {10, 3, 45, 7, 2};
        int max = arr[0], min = arr[0];
        for(int i=1;i<arr.length;i++){
            if(arr[i]>max) max = arr[i];
            if(arr[i]<min) min = arr[i];
        }
        System.out.println("Max: " + max + " Min: " + min);
    }
}


5. Second Largest Element

public class SecondLargest {
    public static void main(String[] args) {
        int[] arr = {12, 35, 1, 10, 34, 1};
        int first = Integer.MIN_VALUE, second = Integer.MIN_VALUE;
        for(int n: arr){
            if(n>first){
                second = first;
                first = n;
            } else if(n>second && n!=first){
                second = n;
            }
        }
        System.out.println("Second Largest: " + second);
    }
}


6. Array Rotation (Right Rotation by k=2)

public class RotateArray {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        int k = 2;
        int n = arr.length;
        int[] res = new int[n];
        for(int i=0;i<n;i++){
            res[(i+k)%n] = arr[i];
        }
        for(int x:res) System.out.print(x+" ");
    }
}
