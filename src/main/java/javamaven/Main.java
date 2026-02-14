package javamaven;

public class Main {
    public static void main(String[] args) {
        Post post = new Post();

        post.name = "Джейсон";
        post.surname = "Стэтхем";
        post.patronymic = "Цитатович";
        post.passport = "4444 № 44444444";
        post.phone = "+7 (999)-999-99-99";
        post.subscription = true;

        post.birthdate = new FormDate();
        post.birthdate.day = 16;
        post.birthdate.month = 6;
        post.birthdate.year = 1966;

        System.out.println("Создан объект заявки:");
        System.out.println("ФИО: " + post.surname + " " + post.name + " " + post.patronymic);
        System.out.println("Паспорт: " + post.passport);
        System.out.println("Телефон: " + post.phone);
        System.out.println("Подписка: " + post.subscription);
        System.out.println("Дата рождения: " + post.birthdate.day + "." +
                post.birthdate.month + "." + post.birthdate.year);
    }
}