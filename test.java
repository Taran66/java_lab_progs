// public class test {
//     public static void main(){
//         int count = 3;
//         while(count > 0){
//             System.out.println(count);
//             count--;
//         }
//         System.out.println("Happy New Year");
//     }
// }

//}

// public class test {
//     public static void main(String args[]){
//         String[] cars = {"Volvo", "BMW", "Audi"};
//         for (String car :  cars){
//             System.out.println(car);
//         }
//         }
//     }

// public class test{
//     public static void main(String args[]){
//         for(int i = 1; i <= 100; i++){
//             System.out.println(i);
//         }
//     }
// }


// public class test {
//     public static void main(String args[]){
//         int n = 5;
//         int fact = 1;
//         for(int i = 1; i <= n; i ++)
//         fact *= i;
//         {
//             System.out.println(fact);
//         }
//     }
// }

// public class test {
//     public static void main(String args[]){
//         for(int i = 1; i <= 10; i++){
//             if(i == 4)
//         {
//             continue;
//         }
//         System.out.println(i);
//         }
//     }
// }

// public class test{
//     public static void main(String args[]){
//         int[] arr = {85, 93,45, 8000, 29, 42, 100, 1000000};
//         int big = 0;

//         for(int i = 0; i < arr.length; i++){
//             if (arr[i] > big){
//                 big = arr[i];
//             }
//             else{
//                 continue;
//             }
//         }
//         System.out.println(big);
//     }
// }


// public class test{
//     public static void main(String args[]){
//         int[] arr = {85, 93,45, 8000, 29, 42, 100, 1000000};
//         int big = arr[0];
//         int small = arr[0];

//         for(int i = 0; i < arr.length; i++){
//             if(big < arr[i]){
//                 big = arr[i];
//             }
//             if(small > arr[i]){
//                 small = arr[i];
//             }
//         }
//         System.out.println(big);
//         System.out.println(small);
//     }
// }

public class test{
    static int factorial (int n){
        if(n > 0){
            return n * factorial(n-1);
        }
        else{
            return 1;
        }
    }

    public static void main(String args[]){
        System.out.println(factorial(5));
    }
}