
//example 1 

@FunctionalInterface
interface Add {
    void m1(int a, int b);
}

public class Lambda {

    public static void main(String[] args) {
      Add obj = (a, b) -> System.out.println(a + b);
      obj.m1(10, 20);
    }
}





//examle 2 



// @FunctionalInterface
// interface Square {
//     int squareIt(int n);
// }
// public class Lambda {
//     public static void main(String[] args) {
//         Square obj = n -> n * n;
//         System.out.println(obj.squareIt(5));
//     }
// }



//example 3 
// @FunctionalInterface
// interface Length {
//     int m1(String s);
// }
// public class Lambda {
//     public static void main(String[] args) {
//         Length obj = s -> s.length();
//         System.out.println(obj.m1("Mohit"));
//     }
// }