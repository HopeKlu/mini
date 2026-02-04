
public class JavaBasics {
    //main method
    public static void main(String[] args) {
        //int, short, long, double, float
        int number = 0; //declaration and initialization
        // char, boolean, byte,
        // char[] -> String
        // String name = "John Doe";
        //arrays
        int[] myArray = new int[10];
        //use indexes to represent memory locations
        myArray[0] = 15;
        myArray[1] = 20;
        myArray[2] = 30;
        myArray[3] = 40;
        myArray[4] = 50;
        myArray[5] = 60;
        myArray[6] = 70;
        myArray[7] = 80;
        myArray[8] = 90;
        myArray[9] = 100; //n-1 => 10 - 1 = 9


        // System.out.println("Length of array is: " + myStringArray.length);

        //decision statements
//        boolean isLoggedIn = false;
//        if(isLoggedIn) {
//            System.out.println("Logged in");
//        }else{
//            System.out.println("Not logged in");
//        }
//        int n = 70;
//        if(n >= 80){
//            System.out.println("Grade A");
//        }else if(n >=75 && n < 80){
//            System.out.println("Grade B+");
//        }else if(n >=70 && n < 75){
//            System.out.println("Grade B");
//        }else if(n >=65 && n < 70){
//            System.out.println("Grade C+");
//        }else if(n >=60 && n < 65){
//            System.out.println("Grade C");
//        }else if(n >=55 && n < 50){
//            System.out.println("Grade D+");
//        }else if(n >=50 && n < 55){
//            System.out.println("Grade D");
//        }else if(n >=45 && n < 50){
//            System.out.println("Grade E");
//        }else{
//            System.out.println("Grade F");
//        }

        //switch
//        int option = 10;
//        switch (option){
//            case 1:
//                System.out.println("option 1 selected");
//                break;
//                case 2:
//                    System.out.println("option 2 selected");
//                    break;
//                    case 3:
//                        System.out.println("option 3 selected");
//                        break;
//            default:
//                System.out.println("Option unknown");
//                break;
//        }


        //ternary operator
        //?:

//        int hour = 12;
//
//        String greeting = hour < 12 ?"Good Morning":"Good Afternoon";
//        System.out.println(greeting);

        //loops
        //for, do-while, while, foreach
        String[] myStringArray =
                {"Patrick", "John", "Peter", "Samuel", "Dora", "Abigail"};

//        for (int i = 0; i < myStringArray.length; i++) {
//            System.out.println(myStringArray[i]);
//        }
//        int i = 0;
//        while (i < myStringArray.length) {
//            System.out.println(myStringArray[i]);
//            i++;
//        }
//        int i = 7;
//        do{
//            System.out.println(i);
//            i++;
//        }while(i < myStringArray.length);
        //advanced for or foreach
//        for(String name : myStringArray){
//            System.out.println(name);
//        }

//        int result = add(56, 78);
//        System.out.println("Result is: " +result);

        //sayHello();
       sayHello2("Danny");
    }

    //methods
    // <visibility modifiers: public, protected, private>
    // <return dataType: void/datatype of returned>
    //<name of method>(<arguments: 0 or more>){
            //method body
    //}
    //method that adds 2 integers and returns the result
    public static int add(int a, int b) {
        return a + b;
    }

    public static void sayHello() {
        System.out.println("Hello World from method!");
    }

    public static void sayHello2(String name) {
        System.out.println("Hello " + name);
    }
}