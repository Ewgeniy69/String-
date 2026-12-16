import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        // Разборы из уроков
        String phone = "+909 266-81-13";
        phone = phone.replace("-", ""); // метод поиска "-" в номере телефона и его устранение
        phone = phone.replace(" ", ""); // метод поиска "пробела" в номере телефона и его устранение
        phone = phone.replace("+", "");// метод поиска "+" в номере телефона и его устранение
        if (phone.length() == 10) { // Если длина телефона равна 10
            phone = '7' + phone; // то добавляем цифру 7
        } else if (phone.length() > 11) { // или если длина телефонного номера больше 11
            throw new RuntimeException("Телефон слишком длинный"); // выводится ошибка - исключение
        } else if (phone.length() < 10) { // или если длина телефона меньше 10
            throw new RuntimeException("Телефон слишком короткий"); // выводится исключение - длина меньше
        } else if (phone.length() == 11 && phone.charAt(0) != '7') { // или если длина телефона равна 11, но первый символ НЕ равен 7
            throw new RuntimeException("Среди нас посторонний"); // выводится предупреждение о звонке из соседней страны
        }
        System.out.println("phone = " + phone);
        String expectedPhone = "79092668113"; // эталонный номер
        if (phone.equals(expectedPhone)) { // сравниваем эталонный номер с введенным
            System.out.println("Успех"); // если равен, то УСПЕХ
        } else {
            System.out.println("Неудача"); // если не равен - Пошел на хер!
        }
//        МЕТОДЫ String:
//        Создание строк:
        String helloWorld = "Hello World";
//        Сложение строк:
        helloWorld = '!' + helloWorld + '!';
        System.out.println("helloWorld = " + helloWorld);
        String helloWorld2 = "Hello World";
//        Сравнение строк:
        boolean s1equalsS2 = helloWorld.equals(helloWorld2);
        System.out.println("s1equalsS2 = " + s1equalsS2);

        System.out.println("Домашка из курса");
        System.out.println("Task 1");

        String firstName = "Ivan";
        String middleName = "Ivanovich";
        String lastName = "Ivanov";
        String fullName = lastName + " " + firstName + " " + middleName;
        System.out.println("Ф.И.О. сотрудника - " + fullName);

        System.out.println("Task 2");
        System.out.println("Данные Ф.И.О. сотрудника для заполнения отчета - " + fullName.toUpperCase());

        System.out.println("Task 3");
        fullName = "Иванов Семён Семёнович";
        fullName = fullName.replace("ё", "е");
        System.out.println("Данные Ф.И.О. сотрудника без Ë - " + fullName);

        System.out.println("Обучение вместе с ИИ по теме String");
        System.out.println("Блок № 1");

        // Задача 1 - Длина строки
        String java = "Java";
        System.out.println(java.length());

        // Задача № 2 - Верхний/нижний регистр
        String helloWd = "Hello World";
        System.out.println(helloWd.toUpperCase());
        System.out.println(helloWd.toLowerCase());

        // Задача 3 - поиск подстроки
        String iLove = "I Love Java";
        boolean s1 = iLove.contains("Java");
        System.out.println(s1);

        //Задача 4 - Замена
        String hate = "I hate java";
        System.out.println(hate.replace("hate", "love"));

        // Задача 5 - Обрезка пробелов
        String len = " Java ";
        System.out.println(len.length());
        len = len.trim();
        //len = len.replace(" ", ""); // Почему необходимо менять значения через переменную
        //System.out.println(len.replace(" ", "")); Почему не работает и если это оставить а удалить строку кода сверху, то в выводе останется 6 символов?
        System.out.println(len.length());

        System.out.println("Блок 2");
        // Задача 6 - вывести первое слово
        String nameWorker = "Ivanov Ivan Ivanovich";
        int ofF = nameWorker.indexOf(" "); // indexOf(" ") — возвращает индекс первого пробела (или -1, если нет).
        String firstWord = nameWorker.substring(0, ofF); // substring(начало, конец) — возвращает часть строки от начало (включительно) до конец (не включая).
        System.out.println(firstWord);

        // Задача 7 - последнее слово
        // тут надо что то с длиной сделать. Однозначно нужен substring(?, nameWorker.length())
        int lastI = nameWorker.lastIndexOf(" ");// lastIndexOf(" ") — индекс последнего пробела.
        String lastWord = nameWorker.substring(lastI + 1); //substring(lastI + 1) — от после пробела до конца (второй аргумент не нужен).
        System.out.println(lastWord);

        //Задача 8 - инициалы
        String[] initial = nameWorker.split(" ");
        System.out.println(Arrays.toString(initial));
        System.out.println(initial[1].charAt(0) + ". " + initial[2].charAt(0) + ". ");

        // Задача 9 - замена Ë
        String nameAndSecondName = "Семён Семёнович";
        System.out.println(nameAndSecondName.replace("ё", "е"));

        System.out.println("Блок 3");
        // Задача 10 - палиндром
        String palindrom = "racecar";
        boolean isPalindrom = true;
        for (int i = 0; i < palindrom.length() / 2; i++) {
//            if (palindrom.charAt(i) != palindrom.charAt(palindrom.length() - 1)) ХОРОШО!!! Почему ТАКАЯ конструкция не работает?            if (palindrom.charAt(i) != palindrom.charAt(palindrom.length() - 1)) {
            if (palindrom.charAt(i) != palindrom.charAt(palindrom.length() - 1 - i)) {
                isPalindrom = false;
                break;
            }
        }
        System.out.println(isPalindrom);

        // Задача 11 - подсчет гласных
        String letter = "Hello World";
        int count = 0; // счетчик для подсчета гласных букв
        for (int i = 0; i < letter.length(); i++) {
            if (letter.charAt(i) == 'a' || letter.charAt(i) == 'e' || letter.charAt(i) == 'i' || letter.charAt(i) == 'o' || letter.charAt(i) == 'u') { // перебирая строку по символам сравниваем с необходимыми гласными буквами
                count++;
            }
        }
        System.out.println("В строке + " + letter + " " + count + " гласных");

        // Задача 12 - разворот строки
        java = "Java";
        String javaReversed = "";// Создание новой пустой строки
        for (int i = java.length() - 1; i >= 0; i--) { // начинаем с конца строки и идем к началу (-1 это последний индекс строки)
            javaReversed += java.charAt(i); // добавляем в новую строку символы в обратном порядке
        }
        System.out.println(javaReversed);

        System.out.println("Блок № 4");
        // Задача 13 - конкатенация в цикле
        StringBuilder str = new StringBuilder();// Создание сущности на основе пустой строки
        for (int i = 1; i <= 9; i++) {
            str.append(i); // str.append - это метод который добавляет к пустой строке новую цифру каждый проход цикла

        }
        System.out.println(str);

        // мой вопрос:
//        String myTest = "";
//        for (int i = 1; i <= 9; i++) {
//            myTest.append(i);

        // Задача 14 - разворот через сущность
        StringBuilder str1 = new StringBuilder("Java");
        System.out.println(str1.reverse());
    // Задача 15 - удаление символа в сущности через цикл
        StringBuilder str2 = new StringBuilder("Hello");
        for (int i = str2.length() - 1; i >=0; i--) {
            if (str2.charAt(i) == 'l') {
                str2.deleteCharAt(i);
            }
        }

        System.out.println(str2);

    }



}

