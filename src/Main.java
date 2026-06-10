import com.bredyspc.streaming.calculations.Recommendation;
import com.bredyspc.streaming.calculations.TimeCalculator;
import com.bredyspc.streaming.model.Episode;
import com.bredyspc.streaming.model.Movie;
import com.bredyspc.streaming.model.Series;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Movie myMovie = new Movie();
        myMovie.setName("Mononoke");
        myMovie.setReleaseYear(2024);
        myMovie.setDurationInMinutes(97);

        Movie oneMoreMovie = new Movie();
        oneMoreMovie.setName("Mononoke 2");
        oneMoreMovie.setReleaseYear(2025);
        oneMoreMovie.setDurationInMinutes(102);
        myMovie.ShowTecSpecifications();
        myMovie.evaluating(8);
        myMovie.evaluating(10);
        myMovie.evaluating(9);

        System.out.println("Rate: " + myMovie.returnEvaluation());
        System.out.println("Total of evaluations: " + myMovie.getNumberOfEvaluation());

        Series onePiece = new Series();
        onePiece.setName("One Piece");
        onePiece.setActive(true);
        onePiece.setReleaseYear(1999);
        onePiece.setSeason(15);
        onePiece.setEpPerSeason(53);
        onePiece.setMinutesPerEP(24);
        onePiece.ShowTecSpecifications();
        System.out.println("Duration in minutes to marathon this series: " + onePiece.getDurationInMinutes());

        TimeCalculator calculator = new TimeCalculator();
        calculator.addTitle(myMovie);
        calculator.addTitle(oneMoreMovie);
        calculator.addTitle(onePiece);
        System.out.println(calculator.getTotalTime());

        Recommendation filter = new Recommendation();
        filter.filter(myMovie);

        Episode episode = new Episode();
        episode.setNumberOfEp(1);
        episode.setSeriesName(onePiece);
        episode.setAllViewers(300);
        filter.filter(episode);

        Movie anotherMovie = new Movie();
        anotherMovie.setName("Narnia");
        anotherMovie.setDurationInMinutes(160);
        anotherMovie.setReleaseYear(2005);
        anotherMovie.evaluating(7);

        ArrayList<Movie> movieArrayList = new ArrayList<>();

        movieArrayList.add(anotherMovie);
        movieArrayList.add(myMovie);
        movieArrayList.add(anotherMovie);
        movieArrayList.add(oneMoreMovie);
        System.out.println("List size:" + movieArrayList.size());
        System.out.println("First movie: "+ movieArrayList.getFirst().getName());
        System.out.println(movieArrayList);
    }
}
