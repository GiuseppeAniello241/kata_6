package software.ulpgc.kata6.application.website;

import io.javalin.Javalin;
import io.javalin.http.Context;
import org.jetbrains.annotations.NotNull;
import software.ulpgc.kata6.application.MovieDeserializer;
import software.ulpgc.kata6.application.RemoteStore;
import software.ulpgc.kata6.architecture.model.Movie;

import java.io.IOException;
import java.util.List;

public class Main {

    static final List<Movie> movies;

    static {
        try {
            movies = new RemoteStore(MovieDeserializer::fromTsv).LoadAll().limit(500).toList();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    static void main() {
        Javalin app = Javalin.create().start(8080);

        app.get("/", context -> context.json("ENDPOINTS: \n\t /movies, \n\t /random, \n\t movies/startWithLetter/{letter}"));
        app.get("/movies", Main::getMovies);
        app.get("/random", Main::getRandom);
        app.get("/movies/startWithLetter/{letter}", Main::getMoviesStartingWithLetter);
    }

    private static void getMoviesStartingWithLetter(@NotNull Context context) {
        String letter = context.pathParam("letter").toUpperCase();
        context.json(movies.stream().filter(movie -> movie.title().startsWith(letter)).toList());
    }

    private static void getRandom(@NotNull Context context) {
        if (movies.isEmpty()) throw new RuntimeException("No movies found!");
        context.json(movies.get((int) (Math.random() * movies.size())));
    }

    private static void getMovies(@NotNull Context context) {
        context.json(movies);
    }
}
