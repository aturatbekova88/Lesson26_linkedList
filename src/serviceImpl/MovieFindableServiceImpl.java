package serviceImpl;

import base.DataBase;
import enums.Genre;
import models.Actor;
import models.Movie;
import models.Producer;
import service.MovieFindableService;
import java.time.LocalDate;
import java.util.List;

public class MovieFindableServiceImpl implements MovieFindableService {

    @Override
    public List<Movie> getAllMovies() {
        return DataBase.movies;
    }

    @Override
    public Movie findMovieByFullNameOrPartName(String name) {
        try {
            if (name == null || name.isBlank()) {
                throw new IllegalArgumentException("Введите название фильма.");
            }
            String query = name.toLowerCase();
            for (Movie m : DataBase.movies) {
                if (m.getName() != null && m.getName().toLowerCase().contains(query)) {
                    return m;
                }
            }
            System.out.println("Фильм не найден.");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    @Override
    public Movie findMovieByActorName(String actorName) {
        try {
            if (actorName == null || actorName.isBlank()) {
                throw new IllegalArgumentException("Введите имя актера.");
            }
            String query = actorName.toLowerCase();
            for (Movie m : DataBase.movies) {
                if (m.getActors() != null) {
                    for (Actor a : m.getActors()) {
                        if (a.getActorFullName().toLowerCase().contains(query)) {
                            return m;
                        }
                    }
                }
            }
            System.out.println("Фильм с таким актером не найден.");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    @Override
    public Movie findMovieByYear(LocalDate year) {
        try {
            if (year == null) {
                throw new IllegalArgumentException("Введите дату фильма.");
            }
            for (Movie m : DataBase.movies) {
                if (m.getYear() != null && m.getYear().equals(year)) {
                    return m;
                }
            }
            System.out.println("Фильм с такой датой не найден.");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    @Override
    public Movie findMovieByProducer(String producerFullName) {
        try {
            if (producerFullName == null || producerFullName.isBlank()) {
                throw new IllegalArgumentException("Введите имя или фамилию продюсера.");
            }
            String query = producerFullName.toLowerCase();
            for (Movie m : DataBase.movies) {
                Producer p = m.getProducer();
                if (p != null) {
                    String full = (p.getFirstName() + " " + p.getLastName()).toLowerCase();
                    if (full.contains(query)) {
                        return m;
                    }
                }
            }
            System.out.println("Фильм с таким продюсером не найден.");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    @Override
    public Movie findMovieByGenre(Genre genre) {
        try {
            if (genre == null) {
                throw new IllegalArgumentException("Введите жанр фильма.");
            }
            for (Movie m : DataBase.movies) {
                if (m.getGenre() != null && m.getGenre().equals(genre)) {
                    return m;
                }
            }
            System.out.println("Фильм с таким жанром не найден.");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    @Override
    public Movie findMovieByRole(String role) {
        try {
            if (role == null || role.isBlank()) {
                throw new IllegalArgumentException("Введите роль актера.");
            }
            String query = role.toLowerCase();
            for (Movie m : DataBase.movies) {
                if (m.getActors() != null) {
                    for (Actor a : m.getActors()) {
                        if (a.getRole().toLowerCase().contains(query)) {
                            return m;
                        }
                    }
                }
            }
            System.out.println("Фильм с такой ролью не найден.");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        return null;
    }
}
