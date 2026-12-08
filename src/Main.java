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


    }
}