import java.util.ArrayList;

public class MusicalShow extends Show{
    protected String musicAuthor;
    protected String librettoText;

    public MusicalShow(String musicAuthor, String librettoText,String title, int duration, Director director,
                       ArrayList<Actor> listOfActors){
        super(title, duration, director, listOfActors);
        this.librettoText = librettoText;
        this.musicAuthor = musicAuthor;
    }

    public void printLibrettoText(){
        System.out.println(librettoText);
    }

}
