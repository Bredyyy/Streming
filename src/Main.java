import com.bredyspc.streaming.calculations.Recommendation;
import com.bredyspc.streaming.calculations.TimeCalculator;
import com.bredyspc.streaming.model.Episode;
import com.bredyspc.streaming.model.Movie;
import com.bredyspc.streaming.model.Series;

public class Main {
    public static void main(String[] args) {
        Movie myMovie = new Movie();
        myMovie.setName("Mononoke");
        myMovie.setReleaseYear(2024);
        myMovie.setDurationInMinutes(97);

        Movie herMovie = new Movie();
        herMovie.setName("Mononoke 2");
        herMovie.setReleaseYear(2025);
        herMovie.setDurationInMinutes(102);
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
        calculator.addTitle(herMovie);
        calculator.addTitle(onePiece);
        System.out.println(calculator.getTotalTime());

        Recommendation filter = new Recommendation();
        filter.filter(myMovie);

        Episode episode = new Episode();
        episode.setNumber(1);
        episode.setSeries(onePiece);
        episode.setAllViewers(300);
        filter.filter(episode);

    }
}
