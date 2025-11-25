import base.DataBase;
import enums.Genre;
import models.Actor;
import models.Movie;
import models.Producer;
import service.MovieFindableService;
import service.MovieSortableService;
import serviceImpl.MovieFindableServiceImpl;
import serviceImpl.MovieSortableServiceImpl;

import java.time.LocalDate;
import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        DataBase.movies.add(new Movie(
                "Interstellar",
                LocalDate.of(2014, 11, 7),
                Genre.FANTASTIC,
                new Producer("Emma", "Thomas"),
                Arrays.asList(new Actor("Matthew McConaughey", "Cooper"),
                        new Actor("Anne Hathaway", "Brand"))));

        DataBase.movies.add(new Movie(
                "La La Land",
                LocalDate.of(2016, 12, 9),
                Genre.MELODRAMA,
                new Producer("Fred", "Berger"),
                Arrays.asList(new Actor("Ryan Gosling", "Sebastian"),
                        new Actor("Emma Stone", "Mia"))));

        DataBase.movies.add(new Movie(
                "Avatar",
                LocalDate.of(2009, 12, 18),
                Genre.FANTASY,
                new Producer("James", "Cameron"),
                Arrays.asList(new Actor("Sam Worthington", "Jake Sully"),
                        new Actor("Zoe Saldana", "Neytiri"))));

        MovieFindableService findService = new MovieFindableServiceImpl();
        MovieSortableService sortService = new MovieSortableServiceImpl();

        Scanner scanner = new Scanner(System.in);
        boolean isTrue = true;

        while (isTrue) {
            System.out.println("\n==== MENU Movie ====");
            System.out.println("1. Get All Movies");
            System.out.println("2. Find Movie By Full Name Or Part Name");
            System.out.println("3. Find Movie By Actor Name");
            System.out.println("4. Find Movie By Year");
            System.out.println("5. Find Movie By Producer");
            System.out.println("6. Find Movie By Genre");
            System.out.println("7. Find Movie By Role");
            System.out.println("8. Sort Movie By Name");
            System.out.println("9. Sort Movie By Year");
            System.out.println("10. Sort Movie By Producer");
            System.out.println("11. Exit");

            System.out.print("\nВыберите действие: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("Введите корректный номер!");
                continue;
            }

            switch (choice) {
                case 1 -> {
                    for (Movie m : findService.getAllMovies()) {
                        System.out.println("\n" + m);
                    }
                }
                case 2 -> {
                    System.out.print("Введите название фильма: ");
                    Movie movie = findService.findMovieByFullNameOrPartName(scanner.nextLine());
                    System.out.println("\n" + movie);
                }
                case 3 -> {
                    System.out.print("Введите имя актера: ");
                    Movie movie = findService.findMovieByActorName(scanner.nextLine());
                    System.out.println("\n" + movie);
                }
                case 4 -> {
                    System.out.print("Введите дату выхода (2025-11-12): ");
                    try {
                        Movie movie = findService.findMovieByYear(LocalDate.parse(scanner.nextLine()));
                        System.out.println("\n" + movie);
                    } catch (Exception e) {
                        System.out.println("Неверный формат даты!");
                    }
                }
                case 5 -> {
                    System.out.print("Введите имя или фамилию продюсера: ");
                    Movie movie = findService.findMovieByProducer(scanner.nextLine());
                    System.out.println("\n" + movie);
                }
                case 6 -> {
                    System.out.println(Arrays.toString(Genre.values()));
                    System.out.print("Введите жанр: ");
                    try {
                        Movie movie = findService.findMovieByGenre(Genre.valueOf(scanner.nextLine().toUpperCase()));
                        System.out.println("\n" + movie);
                    } catch (Exception e) {
                        System.out.println("Неверный жанр!");
                    }
                }
                case 7 -> {
                    System.out.print("Введите роль: ");
                    Movie movie = findService.findMovieByRole(scanner.nextLine());
                   System.out.println("\n" + movie);
                }
                case 8 -> {
                    System.out.print("Сортировка по названию (asc/desc): ");
                    sortService.sortMovieByName(scanner.nextLine());
                    for (Movie m : findService.getAllMovies()) {
                        System.out.println("\n" + m);
                    }
                }
                case 9 -> {
                    System.out.print("Сортировка по году (asc/desc): ");
                    sortService.sortByYear(scanner.nextLine());
                    for (Movie m : findService.getAllMovies()) {
                        System.out.println("\n" + m);
                    }
                }
                case 10 -> {
                    System.out.print("Сортировка продюсера по (name/lastName): ");
                    sortService.sortByProducer(scanner.nextLine());
                    for (Movie m : findService.getAllMovies()) {
                        System.out.println("\n" + m);
                    }
                }
                case 11 -> isTrue = false;
                default -> System.out.println("Неверное действие!");
            }
        }
    }
}
