package serviceImpl;

import base.DataBase;
import models.Movie;
import service.MovieSortableService;

import java.util.Comparator;

public class MovieSortableServiceImpl implements MovieSortableService {

    @Override
    public void sortMovieByName(String ascOrDesc) {
        if (ascOrDesc.equalsIgnoreCase("asc")) {
            DataBase.movies.sort(Comparator.comparing(Movie::getName));
        } else if (ascOrDesc.equalsIgnoreCase("desc")) {
            DataBase.movies.sort(Comparator.comparing(Movie::getName).reversed());
        } else {
            System.out.println("Используйте asc или desc");
        }
    }

    @Override
    public void sortByYear(String ascOrDesc) {
        if (ascOrDesc.equalsIgnoreCase("asc")) {
            DataBase.movies.sort(Comparator.comparing(Movie::getYear));
        } else if (ascOrDesc.equalsIgnoreCase("desc")) {
            DataBase.movies.sort(Comparator.comparing(Movie::getYear).reversed());
        } else {
            System.out.println("Используйте asc или desc");
        }
    }

    @Override
    public void sortByProducer(String nameOrlastName) {
        if (nameOrlastName.equalsIgnoreCase("name")) {
            DataBase.movies.sort(Comparator.comparing(m -> m.getProducer().getFirstName()));
        } else if (nameOrlastName.equalsIgnoreCase("lastName")) {
            DataBase.movies.sort(Comparator.comparing(m -> m.getProducer().getLastName()));
        } else {
            System.out.println("Используйте name или lastName");
        }
    }
}