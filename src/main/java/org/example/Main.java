package org.example;

import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Check if array is sorted");
            System.out.println("2. Reverse string");
            System.out.println("3. Swap");
            System.out.println("4. Account");
            System.out.println("0. Exit");
            System.out.print("Enter number: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    task1();
                    break;

                case 2:
                    task2();
                    break;

                case 3:
                    task3();
                    break;

                case 4:
                    task4();
                    break;

                case 0:
                    return;

                default:
                    System.out.println("No.");
            }
        }
    }

    //1
    static void task1() {
        System.out.print("Array size: ");
        int size = sc.nextInt();

        int[] arr = new int[size];

        System.out.println("Enter array:");

        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Sorted: " + isSorted(arr));
    }

    public static boolean isSorted(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                return false;
            }
        }
        return true;
    }

    //2
    static void task2() {

        String text = "Life is too short to have matching socks";

        System.out.println(reverseString1(text));
        System.out.println(reverseString2(text));
        System.out.println(reverseString3(text));
    }

    public static String reverseString1(String str) {
        String s = "";

        for (int i = str.length() - 1; i >= 0; i--) {
            s += str.charAt(i);
        }

        return s;
    }

    public static String reverseString2(String str) {
        return new StringBuilder(str).reverse().toString();
    }

    public static String reverseString3(String str) {

        char[] c = str.toCharArray();

        int left = 0;
        int right = c.length - 1;

        while (left < right) {
            char temp = c[left];
            c[left] = c[right];
            c[right] = temp;

            left++;
            right--;
        }

        return new String(c);
    }

    //3
    static void task3() {

        Person p1 = new Person();
        p1.name = "Alex";
        p1.age = 20;

        Person p2 = new Person();
        p2.name = "Liza";
        p2.age = 19;

        System.out.println("\nBefore:");
        System.out.println(p1.name + " " + p1.age);
        System.out.println(p2.name + " " + p2.age);

        MakingChanges.changeIdentities(p1, p2);

        System.out.println("\nAfter:");
        System.out.println(p1.name + " " + p1.age);
        System.out.println(p2.name + " " + p2.age);
    }

    //4
    static class Person {
        String name;
        int age;
    }

    static class MakingChanges {

        public static void changeIdentities(Person p1, Person p2) {

            String tempName = p1.name;
            int tempAge = p1.age;

            p1.name = p2.name;
            p1.age = p2.age;

            p2.name = tempName;
            p2.age = tempAge;
        }
    }

    static void task4(){
        User u1 = new User(10, "Liza", "Lepilova");
        User u2 = new User(20, "Alex", "Leah");

        Account account1 = new Account(1, 500, u1);
        Account account2 = new Account(2, 1500, u2);

        Account[] accounts = {account1, account2};

        AccountService service = new AccountServiceImpl(accounts);

        Account result = service.findAccountByOwnerId(10);
        System.out.println(result.getBalance());

        System.out.println(service.countAccountsWithBalanceGreaterThan(1000));
    }
}