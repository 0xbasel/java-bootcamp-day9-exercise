import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        // 1. Write a Java program to print sum, multiply, subtract, divide and remainder of two numbers.
        try {
            System.out.print("Please enter the first number: ");
            int firstNum = in.nextInt();

            System.out.print("Please enter the second number: ");
            int secondNum = in.nextInt();

            System.out.println(firstNum + " + " + secondNum + " = " + (firstNum + secondNum));
            System.out.println(firstNum + " - " + secondNum + " = " + (firstNum - secondNum));
            System.out.println(firstNum + " * " + secondNum + " = " + (firstNum * secondNum));
            System.out.println(firstNum + " / " + secondNum + " = " + (firstNum / secondNum));
            System.out.println(firstNum + " mod " + secondNum + " = " + (firstNum % secondNum));
        } catch (InputMismatchException e) {
            System.out.println("Please input integers only");
        } catch (ArithmeticException e) {
            System.out.println("Divide by zero is not allowed");
        }

        // 2. Write a Java program that takes a number as input and prints its multiplication table up to 10.
        try {
            System.out.print("Please enter a number: ");
            int num = in.nextInt();

            for (int i = 1; i <= 10; i++) {
                System.out.println(num + " x " + i + " = " + (num * i));
            }
        } catch (InputMismatchException e) {
            System.out.println("Please input integer only");
        }

        // 3. Write a Java program to print the area and perimeter of a circle.
        try {
            System.out.print("Please enter the radius: ");
            double radius = in.nextDouble();

            double area = Math.PI * Math.pow(radius, 2);
            double perimeter = 2 * Math.PI * radius;

            System.out.println("Perimeter is = " + perimeter);
            System.out.println("Area is = " + area);
        } catch (InputMismatchException e) {
            System.out.println("Please input a number");
        }


        // 4. Java program to find out the average of a set of integers.
        try {
            System.out.print("Enter the count of numbers: ");
            int countOfNumbers = in.nextInt();

            int sum = 0;
            for (int i = 0; i < countOfNumbers; i++) {
                System.out.print("Enter an integer: ");
                int numToSum = in.nextInt();
                sum += numToSum;
            }

            System.out.println("The average is: " +  (sum / countOfNumbers));
        } catch (InputMismatchException e) {
            System.out.println("Please input integer only");
        } catch (ArithmeticException e) {
            System.out.println("Dividing by zero is not allowed");
        }

        // 5. Write a Java program that accepts three integers as input, adds the first two integers together, and then determines whether the sum is equal to the third integer.
        try {
            System.out.print("Please enter the first integer: ");
            int num1 = in.nextInt();

            System.out.print("Please enter the second integer: ");
            int num2 = in.nextInt();

            System.out.print("Please enter the third integer: ");
            int num3 = in.nextInt();

            boolean result = num1 + num2 == num3;
            System.out.println("The result is: " + result);
        } catch (InputMismatchException e) {
            System.out.println("Please input integers only");
        }

        // 6. Write a Java program to reverse a word.

        // there is no exceptions to catch here
        System.out.print("Input a word: ");
        String word = in.nextLine();

        StringBuilder reversedWord = new StringBuilder();
        for (int i = word.length() - 1; i >= 0; i--) {
            reversedWord.append(word.charAt(i));
        }

        System.out.println("Reverse word: " + reversedWord);

        // 7. Java program to check whether the given number is even or odd
        try {
            System.out.print("Enter a number: ");
            int evenOrOddNum = in.nextInt();

            isEvenOrOdd(evenOrOddNum);
        } catch (InputMismatchException e) {
            System.out.println("Please input integer only");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        // 8. Java program to convert the temperature in Centigrade to Fahrenheit
        try {
            System.out.print("Enter temperature in Centigrade: ");
            double centigrade = in.nextDouble();

            double fahrenheit = (centigrade * ((double) 9 / 5)) + 32;
            System.out.println("Temperature in Fahrenheit is: " + fahrenheit);
        } catch (InputMismatchException e) {
            System.out.println("Please input a number");
        }

        // 9. Write a Java program that takes a string and a number from the user, then prints the character in the given index.
        try {
            System.out.print("Input a string: ");
            String str = in.nextLine();

            System.out.print("Input a number: ");
            int index = in.nextInt();

            printCharAt(str, index);
        } catch (InputMismatchException e) {
            System.out.println("Please enter integer only");
        }

        // 10. Write a Java program to print the area and perimeter of a rectangle
        try {
            System.out.print("Please enter the width: ");
            double width = in.nextDouble();

            System.out.print("Please enter the height: ");
            double height = in.nextDouble();

            System.out.println("Area is " + width + " * " + height + " = " + (width * height));
            System.out.println("Perimeter is 2 * (" + width + " + " + height + ") = " + (2 * (width + height)));
        } catch (InputMismatchException e) {
            System.out.println("Please enter a number");
        }

        // 11. Write a Java program to compare two numbers
        try {
            System.out.print("Please enter first integer: ");
            int firstInteger = in.nextInt();

            System.out.print("Please enter second integer: ");
            int secondInteger = in.nextInt();

            if (firstInteger == secondInteger) {
                System.out.println(firstInteger + " == " + secondInteger);
            }

            if (firstInteger != secondInteger) {
                System.out.println(firstInteger + " != " + secondInteger);
            }

            if (firstInteger < secondInteger) {
                System.out.println(firstInteger + " < " + secondInteger);
            } else {
                System.out.println(firstInteger + " >= " + secondInteger);
            }

            if (firstInteger <= secondInteger) {
                System.out.println(firstInteger + " <= " + secondInteger);
            } else {
                System.out.println(firstInteger + " > " + secondInteger);
            }
        } catch (InputMismatchException e) {
            System.out.println("Please input integer only");
        }

        // 12. Write a Java program to convert seconds to hours, minutes and seconds.
        try {
            System.out.print("Please enter seconds: ");
            int seconds = in.nextInt();

            printTimeFormatted(seconds);
        } catch (InputMismatchException e) {
            System.out.println("Please enter integer only");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        // 13. Write a Java program that accepts four integers from the user and prints equal if all four are equal, and not equal otherwise
        try {
            System.out.print("Please enter first number: ");
            int firstNumber = in.nextInt();

            System.out.print("Please enter second number: ");
            int secondNumber = in.nextInt();

            System.out.print("Please enter third number: ");
            int thirdNumber = in.nextInt();

            System.out.print("Please enter fourth number: ");
            int fourthNumber = in.nextInt();

            checkEquality(firstNumber, secondNumber, thirdNumber, fourthNumber);
        } catch (InputMismatchException e) {
            System.out.println("Please input integers only");
        }

        // 14. Write a Java program that reads an integer and check whether it is negative, zero, or positive.
        try {
            System.out.print("Please enter a number: ");
            int numToCheck = in.nextInt();

            checkIfNegativeOrPositiveOrZero(numToCheck);
        } catch (InputMismatchException e) {
            System.out.println("Please input integers only");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        // 15. Write a program to enter the numbers till the user wants and at the end it should display the count of positive, negative and zeros entered (End loop use -1, Don't count -1)
        int positiveCount = 0;
        int negativeCount = 0;
        int zeroCount = 0;

        while (true) {
            try {
                System.out.print("Please enter a number: ");
                int userNum = in.nextInt();

                if (userNum == -1) {
                    break;
                }

                if (userNum > 0) {
                    positiveCount++;
                } else if (userNum < 0) {
                    negativeCount++;
                } else {
                    zeroCount++;
                }
            } catch (InputMismatchException e) {
                in.nextLine();
                System.out.println("Please input integer only");
            }
        }

        System.out.println(positiveCount + " positive");
        System.out.println(negativeCount + " negative");
        System.out.println(zeroCount + " zero");

        // 16. Write a program that prompts the user to input an integer and then outputs the number with the digits reversed
        try {
            System.out.print("Enter a number to reverse: ");
            int numberToReverse = in.nextInt();
            int numberReversed = 0;

            while (numberToReverse > 0) {
                int lastDigit = numberToReverse % 10;
                numberReversed = numberReversed * 10 + lastDigit;
                numberToReverse /= 10;
            }

            System.out.println(numberReversed);
        } catch (InputMismatchException e) {
            System.out.println("Please input integer only");
        }

        // 17. Write a program to enter the numbers till the user wants and at the end the program should display the largest and smallest numbers entered
        int largestNumber = Integer.MIN_VALUE;
        int smallestNumber = Integer.MAX_VALUE;

        int number = 0;
        do {
            try {
                System.out.print("Please enter a number or -1 to exit: ");
                number = in.nextInt();

                if (number == -1) {
                    continue;
                }

                if (number > largestNumber) {
                    largestNumber = number;
                }

                if (number < smallestNumber) {
                    smallestNumber = number;
                }
            } catch (InputMismatchException e) {
                in.nextLine();
                System.out.println("Please enter integer only");
            }
        } while (number != -1);    // assuming -1 is the exit number, I know it shouldn't be

        System.out.println("Largest number is: " + largestNumber);
        System.out.println("Smallest number is: " + smallestNumber);

        // 18. Determine and print the number of times the character ‘a’ appears in the input entered by the user

        // there is no exceptions to catch here
        System.out.print("Enter a string: ");
        String input = in.nextLine();

        int count = 0;
        for (int i = 0; i < input.length(); i++) {
            if (input.charAt(i) == 'a') {
                count++;
            }
        }

        System.out.println("Numbers of a's: " + count);
    }

    // 7. Java program to check whether the given number is even or odd
    public static void isEvenOrOdd(int num) throws Exception {
        if (num % 2 == 0) {
            throw new Exception("The number is Even");
        }
        throw new Exception("The number is Odd");
    }

    // 9. Write a Java program that takes a string and a number from the user, then prints the character in the given index.
    public static void printCharAt(String str, int index) {
        try {
            if (index < 0 || index >= str.length()) {
                throw new Exception("Please enter an index from: 0 to " + (str.length() - 1));
            }
            System.out.println(str.charAt(index));
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    // 12. Write a Java program to convert seconds to hours, minutes and seconds.
    public static void printTimeFormatted(int seconds) throws Exception {
        if (seconds <= 0) {
            throw new Exception("Seconds should be greater than 0");
        }
        int minutes = seconds / 60;
        int hours = minutes / 60;

        int minutesLeft = minutes % 60;
        int secondsLeft = seconds % 60;

        System.out.println(hours + ":" + minutesLeft + ":" + secondsLeft);
    }

    // 13. Write a Java program that accepts four integers from the user and prints equal if all four are equal, and not equal otherwise
    public static void checkEquality(int n1, int n2, int n3, int n4) {
        try {
            if (n1 == n2 && n2 == n3 && n3 == n4) {
                throw new Exception("Numbers are equal!");
            } else {
                throw new Exception("Numbers are not equal!");
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    // 14. Write a Java program that reads an integer and check whether it is negative, zero, or positive.
    public static void checkIfNegativeOrPositiveOrZero(int n) throws Exception {
        if (n > 0) {
            throw new Exception("Number is positive");
        } else if (n < 0) {
            throw new Exception("Number is negative");
        } else {
            throw new Exception("Number is zero");
        }
    }
}
