//
//
//
////import java.util.ArrayList;
////import java.util.Scanner;
////
////public class nur {
////    public static void main(String[] args) {
////        Scanner input = new Scanner(System.in);
////        printMenu();
////        int choice = input.nextInt();
////        switch(choice){
////            case 1:
////                sayHallo();
////                break;
////            case 2:
////                checkAge(input);
////                break;
////            case 3:
////                summeNumber(input);
////                break;
////            case 4:
////                System.out.println("выход из программы");
////                break;
////        default:
////            System.out.println("неверный выбор");
////        }
////    }
////
////
////
////
////    private static void printMenu(){
////        System.out.println("1.приветствие");
////        System.out.println("2.проверка возраста");
////        System.out.println("3.сложение двух чисел");
////        System.out.println("4.выход");
////        System.out.println("выберите пункт");
////    }
////    private static void sayHallo() {
////        System.out.println("Добро пожаловать!");
////    }
////    private static void checkAge(Scanner input){
////        int age = input.nextInt();
////        if(age >= 18){
////            System.out.println("Взрослый");
////        }else {
////            System.out.println("маленький");
////        }
////    }
////    private static void summeNumber(Scanner input) {
////        System.out.println("Введите первое число");
////        int a =  input.nextInt();
////        System.out.println("введите второе число");
////        int b = input.nextInt();
////        System.out.println("сумма:"+ (a + b));
////    }
////    public static void main(String[] args){
////        Scanner input = new Scanner(System.in);
////        printMenu();
////        int  choice;
////        switch (choice){
////            case 1:
////                sayHello();
////                break;
////            case 2:
////                sayGoodbye();
////                break;
////            case 3:
////                isEven(input);
////                break;
////            case 4:
//
////        }
////    }
//
//
////    private static void printMenu() {
////        System.out.println("1.приветствие");
////        System.out.println("2.прошание");
////        System.out.println("3.проверка чисел");
////        System.out.println("4.поиск большего числа");
////        System.out.println("5.пароль");
////        System.out.println("6.выход");
////    }
////    private static void sayHello() {
////        System.out.println("Hello");
////    }
////    private static void sayGoodbye() {
////        System.out.println("Goodbye");
////    }
////    private static void isEven(Scanner input) {
////        int Number = input.nextInt();
////
////
////
////        Scanner input = new Scanner(System.in);
////        printLine();
////        String name = getName(input);
////        int a = getNumber(input, "Введите первое число: ");
////        int b = getNumber(input, "Введите второе число: ");
////        int result = summa(a, b);
////        int resul2 = multiply(a, b);
////        int result3 = square(x);
////        printResult(name, result, resul2);
////        printLine();
////
////        }
////
////        public static String getName(Scanner input){
////        System.out.println("Введите имя: ");
////        return input.nextLine();
////        }
////
////        public static int getNumber(Scanner input , String message){
////        System.out.println(message);
////        return Integer.parseInt(input.nextLine());
////        }
////
////        public static int summa(int a , int b){
////        return a + b;
////        }
////
////        public static void printLine(){
////        System.out.println("============");
////        }
////
////        public  static void printResult(String name, int result, int result2){
////        System.out.println(name + ", сумма чисел = " + result + "умножение:" + result2 + "квадрат чисел" + result3);
////        }
////        public static int getNumber(String input, String message){
////        System.out.println(message);
////        return Integer.parseInt(input);
////        }
////        public static int multiply(int a , int b) {
////        return a * b;
////        }
////        public static int getNumber(String input, String message) {
////            System.out.println(message);
////            return Integer.parseInt(input);
////        }
////        public static int square(int x) {
////        return x * x;
//
//
////        ArrayList<String> names = new ArrayList<>();
////        names.add("James");
////        names.add("John");
////        names.add("Jack");
////        names.add("Jonny");
////        names.set(0,"James");
////        names.set(1,"John");
////        System.out.println(names);
//
//
////public class nur{
////    public static void main(String[] args){}
////    private String brand;
////    private int speed;
////
////    public nur(String brand, int speed){
////        this.brand = brand;
////        setSpeed(speed);
////    }
////
////    private void setSpeed(int speed) {
////        if(speed >= 0 && speed <= 300){
////            this.speed = speed;
////        }
////    }
////
////    public String getBrand(){
////        return brand;
////    }
////    public int getSpeed(){
////        return speed;
////    }
//
////public class nur {
////    public static void main(String[] args) {
////    }
////
////    private String name;
////    private  int age;
////
////    public nur(String name, int age){
////        this.name = name;
////        setAge(age);
////    }
////
////    private void setAge(int age) {
////        if (age >= 0){
////            this.age = age;
////        }
////    }
////
////    public String getName(){
////        return name;
////    }
////
////    public  int getAge(){
////        return age;
//
//
////public class nur{
////    public static void main(String[] args){
////        Developer d1= new Developer();
////        Developer d2= new JavaDeveloper();
////        Developer d3= new PythonDeveloper();
////
////        d1 = d3;
////        d2 = d3;
////        d3 = d3;
////
////    }
////}
////
////
////class Developer{
////    public void codingLanguege(){
////        System.out.println("Я знаю с++");
////    }
////}
////
////class JavaDeveloper extends Developer{
////    public void codingLanguege(){
////        System.out.println("Я знаю Java");
////    }
////}
////
////class PythonDeveloper extends Developer{
////    public void codingLanguege(){
////        System.out.println("Я знаю Python");
////    }
////}
//
//
////public class nur {
////    public static void main(String[] args) {
////        Animal dog = new Dog();
////        Animal animal = new Animal(){
////            @Override
////            void eat() {}
////        };
////        animal.sound();
////        animal.eat();
////
////
////        dog.eat();
////        dog.sound();
////    }
////}
////
////abstract class Animal {
////    public void sound(){
////        System.out.println("Я кричу!");
////    }
////    abstract void eat();
////
////}
////
////class Dog extends Animal {
////    public void eat(){
////        System.out.println("Я кушаю кость");
////    }
////    @Override
////    public String toString() {
////        super.sound();
////    }
////}
//
////
////public class nur {
////    public static void main(String[] args) {
////        Student student1 = new Student();
////        student1.setName("Askar");
////        student1.setAge(19);
////
////        Student student2 = new Student();
////        student2.setName("Daniyar");
////        student2.setAge(22);
////
////        System.out.println(student1.getName() + " " + student1.getAge());
////
////        System.out.println(student2.getName() + " " + student2.getAge());
////
////    }
////}
////
////class Student {
////    private String name;
////    private int age;
////
////    //    getter
////    public int getAge() {
////        return age;
////    }
////
////
////    public String getName() {
////        return name;
////    }
////
////
////    //setter
////    public void setName(String name) {
////        this.name = name;
////    }
////
////    public void setAge(int age) {
////        this.age = age;
////    }
////}
//
//
//
//
//
////public class nur {
////    public static void main(String[] args) {
////        Address address = new Address("Бишкек","5-микрорайон", 32);
////        User user = new User("Asan", "Asanov", address);
////
////        user.printinfo();
////    }
////}
////
////class Address{
////    private String City;
////    private String house;
////    private int houseNumber;
////
////    public Address(String City, String house, int houseNumber){
////        this.City = City;
////        this.house = house;
////        this.houseNumber = houseNumber;
////    }
////
////    public  String getFullInfo() {
////        return City + " " + house + " " + houseNumber;
////    }
////}
////
////class User{
////    private String name;
////    private String second_name;
////
////    private Address address;
////
////    public User(String name,String second_name, Address address){
////        this.name = name;
////        this.second_name = second_name;
////        this.address = address;
////    }
////
////    public void printinfo(){
////        System.out.println(this.name);
////        System.out.println(this.second_name);
////        System.out.println(address.getFullInfo());
////    }
////}
//
//
//
//
//
////public class nur {
////    public static void main(String[] args) {
////
////         Manager manager = new Manager( 34000, "Diana");
////         Developer developer = new Developer( 70000, "Asan");
////
////         manager.showRole();
////         developer.showRole();
////
////    }
////}
////
////abstract class Employee {
////    protected String name;
////    public Employee(String name) {
////        this.name = name;
////    }
////
////    abstract void showRole();
////}
////
////class Manager extends Employee {
////    private int salary;
////
////    public Manager(int salary, String name) {
////        this.salary = salary;
////        super(name);
////    }
////
////    @Override
////    void showRole() {
////        System.out.println("Я менеджер " + name + " и моя зарплата " + salary);
////    }
////}
////
////class Developer extends Employee {
////    private int salary;
////    public Developer(int salary, String name) {
////        this.salary = salary;
////        super(name);
////    }
////}
//
////public class nur {
////    public static void main(String[] args) {
////        Book book = new Book("Алиппе");
////        ArrayList<Book> list = new ArrayList<>();
////        list.add(book);
////        list.add(new Book("Биринчи мугалим"));
////        list.add(new Book("Ак кеме"));
////        list.add(new Book("Гарри Поттер"));
////        System.out.println(list);
////    }
////}
////
////
////class Book{
////    private final String name;
////
////    public Book(String name) {
////        this.name = name;
////    }
////
////    @Override
////    public String toString() {
////        return name;
////    }
////}
//
//
////import java.util.*;
//import java.util.*;
//import java.util.function.Predicate;
//import java.util.stream.Stream;
//
//import static java.util.Arrays.stream;
//
////public class nur {
////    public static void main(String[] args) {
////        List<Integer> nums = Arrays.asList(9,6,4,12,3);
////
////        Stream<Integer> data = nums.stream();
////        Stream<Integer> sortedData = data.sorted();
////
////        sortedData.forEach(n -> System.out.print(n + " "));
////
////        //Stream API колдонгондо, строканы бир гана жолу колдоналабыз
////
////    }
////
////
////}
//
//
//
////import java.util.*;
//import java.util.function.Predicate;
//import java.util.Arrays;
//import java.util.List;
//import java.util.stream.Stream;
//
//import static java.util.Arrays.stream;
//
////public class nur {
////    public static void main(String[] args) {
////        List<Integer> nums = Arrays.asList(9,6,4,12,3);
////
////        Stream<Integer> data = nums.stream();
////
////
////        nums.stream()// 9. 6. 4. 12. 3.
////                . sorted() //3. 4. 6. 9. 12.
////                . map( n -> n*2) // 6. 8. 12. 18. 24.
////                .forEach( n -> System.out.print(n + " "));
////
////    }
////
////
////}
//
//
//
////import java.util.*;
//import java.util.function.Predicate;
//import java.util.Arrays;
//import java.util.List;
//import java.util.stream.Stream;
//
//import static java.util.Arrays.stream;
//
////public class nur {
////    public static void main(String[] args) {
////        List<Integer> nums = Arrays.asList(3, 2, 6, 9, 4, 5, 7);
////
////        Stream<Integer> data = nums.stream();
////
////        nums.stream()
////                .filter( n -> n % 2 == 1)
////                .map( n -> n * 3)
////                .forEach(n -> System.out.println(n + " "));
////    }
////}
////import java.util.Objects;
////
////
////
////public class nur {
////    public static void main(String[] args) {
////        Name name1 = new Name("Aleksandr");
////        Name name2 = new Name("Aleksey");
////
////        System.out.println(name1.hashCode());
////        System.out.println(name2.hashCode());
////    }
////}
////
////class Name {
////    private String username;
////
////    public Name(String username) {
////        this.username = username;
////    }
////
////    @Override
////    public boolean equals(Object o) {
////        if (this == o) return true;
////        if (o == null || getClass() != o.getClass()) return false;
////        Name name = (Name) o;
////        return Objects.equals(username, name.username);
////    }
////
////    @Override
////    public int hashCode(){
////        return Objects.hashCode();
////    }
////
////}
////
////
//
////class Doctor{
////      private String Doctorname;
////      private String Doctorid;
////          this.Doctorname = Doctorname;
////
////      public Doctor(String Doctorname, String Doctorid){
////          this.Doctorid = Doctorid;
////      }
////      public String getDoctorname() {
////          return Doctorname;
////      }
////
////}
//
//
//
//
//
//
////public class nur{
////    public static void main(String[] args) {
////
////        //1. HEAP
////        //1. STACK
////        Thread t1 = new Thread1("Threaf 1");
////        //поток main
////        System.out.println("Hello World");
////
////        //1 поток
////        t1.start();
////
////        //поток main
////        System.out.println("Строка после потока");
////
////        //2поток
////        Thread t2 = new Thread(new Thread2(), "Thread 2");
////        t2.start();
////    }
////}
////
////
////
////
//////1 способ
////class Thread1 extends Thread{
////    public Thread1(String ThreadName){
////        super(ThreadName);
////    }
////
////    @Override
////    //Запустить поток
////    public void run(){
////        for(int i = 0; i < 5; i++){
////            System.out.println(i + "#: " + Thread.currentThread().getName());
////        }
////    }
////
////}
//////2способ
////class Thread2 implements Runnable{
////    @Override
////    public void run(){
////        for(int i = 0; i < 5; i++){
////            System.out.println("Внутри второго потока: " + i );
////        }
////    }
////}
//
//
//
//
//
//import java.util.Scanner;
//
////public class nur{
////   public static void main(String[] args) {
////       Scanner sc = new Scanner(System.in);
////       int c = sc.nextInt();
////
////
////           System.out.println(c * (9 / 5) + 32);
////
////       }
////   }
//
//
//
//
//
//public class nur {
//    public static void main(String[] args) {
//        mergeSort ms = new mergeSort();
//        int[] arr = {5, 3, 8, 1, 9, 2, 7};
//        ms.sort(arr, 0, arr.length - 1);
//
//        for(int i = 0; i < arr.length; i++) {
//            System.out.print(arr[i] + " ");
//
//        }
//        System.out.println();
//        System.out.print("Минимум: " + arr[0]);
//        System.out.print(" Максимум: " + arr[6]);
//
//    }
//}
//
//class mergeSort{
//    public void sort(int[] arr, int low, int high) {
//        if(low < high){
//            int mid = ( low + high)/2;
//            sort(arr, low, mid);
//            sort(arr, mid + 1, high);
//            merge(arr, low, mid, high);
//        }
//    }
//
//    private void merge(int arr[], int low, int mid, int high){
//        int n1 = mid - low + 1;
//        int n2 = high - mid;
//
//        int[] L = new int[n1];
//        int[] R = new int[n2];
//
//        for(int i = 0; i < n1; i++){
//            L[i] = arr[low + i];
//        }
//        for(int j = 0; j < n2; j++){
//            R[j] = arr[mid + 1 + j];
//        }
//
//        int i = 0;
//        int j = 0;
//        int k = low;
//
//        while(i < n1 && j < n2){
//            if(L[i] <= R[j]){
//                arr[k] = L[i];
//                i++;
//            }
//            else{
//                arr[k] = R[j];
//                j++;
//            }
//            k++;
//        }
//
//        while(i < n1){
//            arr[k] = L[i];
//            i++;
//            k++;
//        }
//        while(j < n2){
//            arr[k] = R[j];
//            j++;
//            k++;
//        }
//
//    }
//}









public class nur {
    public static void main(String[] args) {

    }
}



class Course{
    String title;
    public Course(String title){
        this.title = title;

    }
}
interface Stedy{
    void study();
}