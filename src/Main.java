import java.util.Arrays;
import java.util.Scanner;


//public class Main {
//    public static void main(String[] args) {
//
//
////        String city = "Ош";
////        String coutry = "Кыргызстан";
////        System.out.println("я живу в городе " + city + ", страна " + coutry);
////
////
//
////        int x = 5;
////        x = x + 10;
////        System.out.println(x);
////
////
////        double price = 250.0F;
////        price = price * 0.9;
////        price = 300.0F;
////        price = price * 1.2;
////        System.out.println("Price is " + price);
////
////
////        double distance = 100;
////        double hours = 2.5;
////        double result = distance/hours;
////        System.out.println(result);
//
//
////        String name = "Алина";
////        int age = 20;
////        double salary = 50000.0;
////        boolean isStudent = true;
////        char gender = 'f';
////
////        System.out.println("Имя: " + name);
////        System.out.println("Возраст: " + age);
////        System.out.println("Зп: " + salary);
////        System.out.println("Студент: " + isStudent);
////        System.out.println("пол: " + gender);
//
//
////        String city = "Бишкек";
////        int year = 2025;
////        double temperature = 17.5;
////        System.out.println("Город " + city + ", год " + year + ", температура " + temperature);
//
//
////                Scanner input = new Scanner(System.in);
////                System.out.println("Введите имя");
////                String name = input.nextLine();
////                System.out.println("Город");
////                String city = input.nextLine();
////                System.out.println("Имя: " + name);
////                System.out.println("Город: " + city);
//
////
////                Scanner input = new Scanner(System.in);
////                System.out.println("ведите числа х1");
////                int x1 = input.nextInt();
////                System.out.println("Введите числа х2");
////                int x2 = input.nextInt();
////                System.out.println(x1+x2);
////                System.out.println(x1-x2);
////                System.out.println(x1/x2);
//
//
////                Scanner input = new Scanner(System.in);
////                System.out.println("Введите цену товара");
////                int Price = input.nextInt();
////                System.out.println("Введите количество товара");
////                int quantity = input.nextInt();
////                System.out.println(Price * quantity);
//
////        Scanner input = new Scanner(System.in);
////        String name = input.nextLine();
////        int age = input.nextInt();
////        double weight = input.nextDouble();
////        System.out.println("Hi " + name);
////        System.out.println("Age "+ age);
////        System.out.println("Вес " + weight);
//
//
////        Scanner input = new Scanner(System.in);
////        System.out.println("Введите ваш возраст");
////        int age = input.nextInt();
////
////        if (age >= 18){
////            System.out.println("Вы совершеннолетний");
////        } else {
////            System.out.println("Вы не совершеннолетний");
////        }
//
////        Scanner input = new Scanner(System.in);
////        int temp = input.nextInt();
////        if(temp > 20 && temp <= 25){
////            System.out.println("Жарко");
////        }
////        else if (temp > 10){
////            System.out.println("Тепло");
////        }else if (temp >= 0){
////            System.out.println("Прохладно");
////        }else {
////            System.out.println("Холодно");
////        }
//
//
////       дз 08,12,2025
//        // задание А
//
////        Scanner input = new Scanner(System.in);
////        int number = input.nextInt();
////        if (number >0){
////            System.out.println("Положительно");
////        } else if (number == 0){
////            System.out.println("Ноль");
////        } else if (number < 0){
////            System.out.println("Отрицательно");
////        }
//
//
////        Задание B
//
////        Scanner input = new Scanner(System.in);
////        int age = input.nextInt();
////        if (age < 7){
////            System.out.println("Дошкольник");
////        } else if (age >7 && age <17){
////            System.out.println("Школьник");
////        } else if (age > 18 && age < 22) {
////            System.out.println("Студент");
////        } else {
////            System.out.println("Взрослый");
////        }
//
//
////Задание C
//
////        Scanner input = new Scanner(System.in);
////        System.out.println("Ввеедите год");
////        int year = input.nextInt();
////        if (year % 4 == 0){
////            System.out.println("Високосный");
////        } else {
////            System.out.println("Обычный");
////        }
////
////
//// Задание D
//
////        Scanner input = new Scanner(System.in);
////        String password = "java2025";
////        password = input.nextLine();
////        if (Objects.equals(password, "java2025")) {
////            System.out.println("Добро пожаловать");
////        } else {
////            System.out.println("Неверный пароль");
////        }
//
//
////  Задание E
//
////        Scanner input = new Scanner(System.in);
////        int ball1 = input.nextInt();
////        int ball2 = input.nextInt();
////        int ball3 = input.nextInt();
////        if (ball1 + ball2 + ball3 > 70){
////            System.out.println("Сдал");
////        } else {
////            System.out.println("Не сдал");
////        }
////
////
////        Classwork
////        Scanner input = new Scanner(System.in);
////        System.out.println("Товар");
////        String name = input.nextLine();
////        System.out.println("Цена");
////        double price = input.nextInt();
////        System.out.println("Колчество");
////        int quantity = input.nextInt();
////        System.out.println("Товар: " + name);
////        System.out.println("Цена за единицу: " + price);
////        System.out.println("Количество: " + quantity);
////        System.out.println("Итого: " + price * quantity);
//
//
////        Scanner input = new Scanner(System.in);
////
////        //Привествие
////        System.out.println("=== Простой менеджер товара ===");
////
////        //Название товара
////        System.out.println("=== Введите название товара: ===");
////        String name = input.nextLine();
////
////        //Цена (double)
////        System.out.println("Введите цену");
////        double price;
////        try {
////            price = Double.parseDouble(input.nextLine().trim());
////        }catch (Exception e){
////            price = 0.0;
////            System.out.println("Неправильный формат цен - установлена 0.0");
////        }
////
////        // Колличество
////        System.out.println("Введите колличество: ");
////        int qty;
////        try {
////            qty = Integer.parseInt(input.nextLine().trim());
////        }catch (Exception e){
////            qty = 0;
////            System.out.println("Неправильный формат колличества - установлено 0");
////        }
////        // вычисляем сумму
////        double sum = price * qty;
////
////        System.out.println();
////        System.out.println("------Чек------");
////        System.out.println("Товар: " + name);
////        System.out.println("Цена за единицу: "+ price);
////        System.out.println("Количество: "+ qty);
////        System.out.println("Сумма к оплате: " + sum);
////        System.out.println("----------------");
////
////        input.close();
////
////
////        boolean isAdult = false;
////        boolean isStudent = false;
////        boolean hasMoney = true;
////        int age = 10;
////        int money = 100;
////
////        boolean result = (age >= 18) && (money > 0);
////        boolean weekend = (day == 6) || ( day == 7);
////        boolean isOpen = true;
////        System.out.println(!isOpen);
//
////
////        int qty = 12;
////        boolean hasDiscount = qty >= 10;
////
////        if (hasDiscount){
////            System.out.println("Скидка активирована");
////        }
////
////
////        int age = 20;
////        boolean hasTicket = false;
////
////        if(age >= 21 && hasTicket){
////            System.out.println("Вход разрешен");
////        }else {
////            System.out.println("Вход запрешен");
////        }
//
//
////        int x = 1;
////        while (x <= 10) {
////               System.out.println(x);
////               x = x + 1;
////           }
//
//
////     int X = 10;
////     while (X >= 1) {
////     System.out.println(X);
////     X = X - 1;
////     }
//
//
////    Scanner input = new Scanner(System.in);
////int number = 1;
////    while (number != 0 ){
////    System.out.println("Введите число 0");
////    number = input.nextInt();
////}
////        System.out.println("Спасибо за ввод");
//
//
////        int x = 1;
////        while ( x <= 5){
////            System.out.println(x);
////            x = x + 1;
////        }
//
//
////        Scanner input = new Scanner(System.in);
////        int a = input.nextInt();
////        int b = 1;
////        while (b <= a) {
////            System.out.println(b);
////             b = b + 1;
////        }
//
//
////        Scanner input = new Scanner(System.in);
////        System.out.println("Введите пароль");
////        String password = input.nextLine();
////        while (!Objects.equals(password, "java")){
////            System.out.println("Введите пароль снова");
////            password = input.nextLine();
////        }
////        System.out.println("Спасибо вы ввели верный пароль: доступ разрешен");
//
//
////        for (int i = 1; i <= 5; i++) {
////            System.out.print(i);
////        }
////        for (int i = 5; i >=1 ; i--) {
////            System.out.println(i);
////        }
//
//
////        int summa = 0;
////        for (int i = 1;  i <= 5; i++){
////            summa = summa + i;
////        }
////        System.out.println("Сумма: " +  summa);
//
//
////        for(int i = 1; i<=3; i++){
////            for(int j = 1; j <=2; j++){
////                System.out.println("i = " + i + ", j = " + j);
////            }
////        }
//
//
////        for (int row = 1; row <= 3; row++){
////            for(int col = 1; col <=3; col ++){
////                System.out.print(col + " ");
////            }
////            System.out.println();
////        }
//
//
////        for (int i = 1; i <= 3; i ++){
////            for(int  j = 1; j <= 3; j ++){
////                System.out.print(i + "" + j + " ");
////            }
////            System.out.println();
////        }
//
//
////        for (int i = 1; i <=3; i ++){
////            for (int j = 1; j <=3; j ++){
////                System.out.print((i*j) + " ");
////            }
////            System.out.println();
////        }
//
//
////        Задание A
////        for (int i = 1; i <= 3; i ++){
////            for(int  j = 1; j <= 1; j ++){
////                System.out.print("*" );
////            }
////            System.out.println();
////        }
//
//
////        Задание B
////        for (int i = 1; i <= 3; i ++){
////            for(int  j = 1; j <= 3; j ++){
////                System.out.print("*");
////            }
////            System.out.println();
////        }
//
//
////        Задание С
////        for (int row = 1; row <=2; row++) {
////            for (int col = 1; col < 5; col++) {
////                System.out.print(col);
////            }
////            System.out.println();
////        }
//
//
////        Задание D
////        Scanner input = new Scanner(System.in);
////        for (int i = input.nextInt(); ; i++){
////            System.out.println((i * i) + " ");
////            }
//
//
////        19.12.2025
//
////        Задание A
////        int [] number = {5,15,34,56,100};
////        System.out.println(Arrays.toString(number));
//
//
////        Задание B
////        int [] number = {20,40,60};
////        System.out.println(number[0]);
////        System.out.println(number[2]);
//
//
////        Задание C
////        int summa = 0;
////        int [] numbers = {20,25,30,35,40};
////        summa = Arrays.stream(numbers).sum();
////        System.out.println(summa);
//
//
////        Задание D
////        int [] numbers = {10,20,30,40,50,60,70,80,90,100};
////        int max = numbers[9];
////        System.out.println(max);
//
//
////        Задание E
//        Scanner input = new Scanner(System.in);
//        int a = input.nextInt();
//        int b = input.nextInt();
//        int c = input.nextInt();
//        int d = input.nextInt();
//        int e = input.nextInt();
//        int[] numbers = {a, b, c, d, e};
//        System.out.println(Arrays.toString(numbers));
//    }
//}



//        Задание 1
//        int [] numbers = {2, 4, 6, 8, 10};
//        System.out.println(Arrays.toString(numbers));





//        Задание 2
//        int [] x = {5,10,15,20};
//        System.out.println(x[0]);
//        System.out.println(x.length - 1);





//        int [][] pif = new int[10][10];
//        for (int i = 0; i < 10; i++) {
//            for (int j = 0; j < 10; j++) {
//                pif[i][j] = (i + 1) * (j + 1);
//            }
//        }
//        for (int i = 0; i < pif.length; i++) {
//            for (int j = 0; j < pif[i].length; j++) {
//                System.out.print(pif[i][j] + " ");
//            }
//            System.out.println();
//        }



//        String text = "programming";
//        System.out.println("длина: " + text.length());
//        System.out.println("первый символ: " + text.charAt(0));
//        System.out.println("последний символ: " + text.charAt(text.length() - 1));



//        Scanner input = new Scanner(System.in);
//        String text = input.nextLine();
//        if (text.equals("Hello")){
//            System.out.println("Строка равны");
//        }
//        for(int i = 0; i < text.length(); i ++){
//            System.out.println(text.charAt(i));
//        }



//        Scanner input = new Scanner(System.in);
//        String password = input.nextLine();
//        if (password.equals("java")){
//            System.out.println("ok");
//        }else System.out.println("error");


//        Scanner input =  new Scanner(System.in);
//        String text = input.nextLine();
//
//        if (text.charAt(i)== 'a'){;
//        System.out.println();






//    }
//}