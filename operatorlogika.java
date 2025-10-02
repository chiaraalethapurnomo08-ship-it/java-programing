public class opratorlogika {
    public static void main(String[] args) {
        boolean a = true;
        boolean b = false;

        System.out.println(a && a); // true && true --> ouput: true
        System.out.println(a && b); // true && false --> ouput: false
        System.out.println(b && a); // false && true --> ouput: false 
        System.out.println(b && b); // false && false --> ouput: false 
    }
}