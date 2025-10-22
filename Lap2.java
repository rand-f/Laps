import java.io.StringReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println("----------------------------Exercise 1---------------------------------------------");
        // 1.Write a program to find all of the longest word in a given dictionary.
        System.out.println(Exercise1());


        System.out.println("----------------------------Exercise 2---------------------------------------------");
        //2. Write a program that displays the number of occurrences of an element in the array.
        Exercise2(input);


        System.out.println("----------------------------Exercise 3---------------------------------------------");
        //3.Write a program to find the k largest elements in a given array. Elements in the array can be in any order.
        System.out.println(Exercise3( input));

        System.out.println("----------------------------Exercise 4---------------------------------------------");
        //4. Create a method to reverse an array of integers. Implement the method without creating a new array.
        Exercise4();

        System.out.println("----------------------------Exercise 5---------------------------------------------");
        //5. Write a menu driven Java program with following option:
        /*1. Accept elements of an array
        2. Display elements of an array
        3. Search the element within array
        4. Sort the array
        5. To Stop the size of the array should be entered by the user.  */
        Exercise5(input);

        System.out.println("----------------------------Exercise 6---------------------------------------------");
        //6. Create a method that generates a random number within a given range. Allow the user to specify the range
        // and call the method to display random numbers.
        //Hint: use Random class
        System.out.println("the random numbers are " +Exercise6(input));
        
        input.nextLine();
        System.out.println("----------------------------Exercise 7---------------------------------------------");
        //7. Write a program that checks the strength of a password. Create a method that evaluates a password based on
        // criteria like length, inclusion of special characters, and uppercase/lowercase letters.
        System.out.println("Enter password:");
        String password = input.nextLine();
        Exercise7(password);

        System.out.println("----------------------------Exercise 8---------------------------------------------");
        //8. Create a method that generates the Fibonacci sequence up to a specified number of terms.
        //Hint: The Fibonacci sequence is a mathematical sequence of numbers that starts with 0 and 1,
        //and each subsequent number in the sequence is the sum of the two preceding ones.
        Exercise8( input);
    }
    public static ArrayList<String> Exercise1(){
        String [] dictionary = { "it", "cat", "dog", "red", "is", "am"};
        ArrayList<String> longest = new ArrayList<>();
        String longe = dictionary[0];
        for (String g: dictionary){
            if (g.length()>longe.length()){
                longe =g;
            }
        }
        for (String g: dictionary){
            if (g.length()==longe.length()){
                longest.add(g);
            }
        }
        return longest;
    }
    public static void Exercise2(Scanner input){
        int [] numbers = {1,1,1,3,3,5};
        int counter = 0;
        System.out.println("Enter the number to check occurrence or -1 to stop");
        int number = input.nextInt();
        while (number != -1) {
            for (int i : numbers) {
                if (i == number) {
                counter++;
                }
            }
            System.out.println(number + " occurred "+ counter +" times");
            counter = 0;
            System.out.println("Enter the number to check occurrence or -1 to stop");
            number = input.nextInt();
        }
    }
    public static ArrayList<Integer> Exercise3(Scanner input){

        int [] numbers = {1, 4, 17, 7, 25, 3, 100};
        ArrayList<Integer> oldNumbers = new ArrayList<>();
        ArrayList<Integer> newNumbers = new ArrayList<>();

        // the [] numbers is just to make the adding to the ArrayList faster
        for (int i : numbers){
            oldNumbers.add(i);
        }
        System.out.println("all numbers "+oldNumbers);
        //System.out.println(largest);


        System.out.println("Enter the number of largest numbers to print");
        int k = input.nextInt();

        if (k <= oldNumbers.size()) {
            for (int i=0 ; i < k;i++){
                int largest= oldNumbers.get(0);
                for (int j : oldNumbers){
                    if (j>largest){
                     largest=j;
                    }
                }
                newNumbers.add(largest);
                oldNumbers.remove(Integer.valueOf(largest));
            }
        } else {
            System.out.println("your k is more than the list");
        }

        return newNumbers;
    }
    public static void Exercise4(){
        ArrayList<Integer> reverse = new ArrayList<>();
        reverse.add(5);
        reverse.add(4);
        reverse.add(3);
        reverse.add(2);
        reverse.add(1);

        System.out.println(reverse);

        int size = reverse.size()-1;

        for (int i =size; i>=0; i--){
            reverse.add(reverse.get(i));
        }
        for (int i =0; i<=size ; i++){
            reverse.remove(0);
        }
        System.out.println(reverse);
    }
    public static void Exercise5(Scanner input){
        ArrayList<Integer> numbers = new ArrayList<>();
        int choice;

        do {
            System.out.println(" choos from the list:");
            System.out.println("1. Accept elements of an array");
            System.out.println("2. Display elements of an array");
            System.out.println("3. Search an element within the array");
            System.out.println("4. Sort the array");
            System.out.println("5. Stop");
            System.out.print("Enter your choice: ");
            choice = input.nextInt();
            switch (choice) {
                case 1:
                    Exercise5Case1(numbers, input);
                    break;
                case 2:
                    System.out.println(numbers);
                    break;
                case 3:
                    Exercise5Case3(numbers,input);
                    break;
                case 4:
                    Collections.sort(numbers);
                    break;
                case 5:
                    System.out.println("Bye");
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        } while (choice != 5);
    }
    public static ArrayList<Integer> Exercise6(Scanner input){
        Random r = new Random();
        ArrayList <Integer> randomNumbers = new ArrayList<>();

        System.out.print("Enter the minimum number of the range: ");
        int min = input.nextInt();
        System.out.print("Enter the maximum number of the range: ");
        int max = input.nextInt();

        System.out.print("How many random numbers to generate? ");
        int count = input.nextInt();

        for (int i = 0; i < count; i++) {
            int randomNum = r.nextInt((max - min) + 1) + min;
            randomNumbers.add(randomNum);
        }


        return randomNumbers;
        
    }
    public static void Exercise7(String password){

        boolean isUpper =false;
        boolean isLower =false;
        boolean hasSpical =false;

        for (int i =0; i<password.length();i++) {
            char c = password.charAt(i);
            if (!Character.isDigit(c) && !Character.isLetter(c)) {
                hasSpical = true;
            }
            if(Character.isUpperCase(c)){
                isUpper =true;
            }
            if(Character.isLowerCase(c)){
                isLower=true;
            }
        }

        //check length
        if (password.length()<8){
            System.out.println("password is too short");
        }
        //ckeck Spical character
        //ckeck upper lower case
        else if(!hasSpical) {
            System.out.println("password must have spical character");
        } else if (!isUpper) {
            System.out.println("password must have upper letter");
        } else if (!isLower) {
            System.out.println("password must have lower letter");
        }
        else {
            System.out.println("password is valid");
        }
    }
    public static void Exercise8(Scanner input){
        System.out.print("Enter the number of Fibonacci terms to generate: ");
        int num = input.nextInt();
        int first = 0, second = 1;
        for (int i = 0; i < num; i++) {
            System.out.println(first );
            int next = first + second;
            first = second;
            second = next;
        }
    }

    public static void Exercise5Case1(ArrayList<Integer> numbers, Scanner input){
        System.out.print("Enter the next element of the array or -1 to stop: ");
        int newElem = input.nextInt();
        numbers.add(newElem);
        while(newElem!=-1){
            System.out.print("Enter the next element of the array or -1 to stop: ");
            newElem = input.nextInt();
            numbers.add(newElem);
        }
    }
    public static void Exercise5Case3(ArrayList<Integer> numbers, Scanner input){
        System.out.print("Enter the element of the array you want to find: ");
        int find = input.nextInt();
        if(!numbers.contains(find)){
            System.out.println("the element you searched is not in the array");
        }
        else {
            System.out.println("the element you searched for is in index: "+numbers.indexOf(find));
        }
    }
}