// Debug :
//  1. using System.out.printIn partout
//  2. ctrl-shift-f (formatting)

// Object oriented programming 面向对象编程
// 

// Primitive types
//    basic java types
//    int, long, double, boolean, char, short, byte, float

// Reference types
//    arrays and objects
//    String, int[], Baby...


public class java {
    public static void main(String[] args) {
        int servings;
        Baby newBaby = new Baby();
        newBaby.feed(2);
        servings = newBaby.getServins();
        System.out.println(servings);

        newBaby.poop();
        newBaby.feed(1);
        servings = newBaby.getServins();
        System.out.println(servings);
    }
}