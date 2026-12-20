import java.util.ArrayList;

public class Show {
    private String title;
    private int duration;
    private Director director;
    private ArrayList<Actor> listOfActors;


    public Show(String title, int duration, Director director, ArrayList<Actor> listOfActors) {
        this.title = title;
        this.duration = duration;
        this.director = director;
        this.listOfActors = listOfActors;
    }

    public String getTitle() {

        return title;
    }

    public void printListOfActors() {
        for (Actor actor : listOfActors) {
            System.out.println(actor.toString());
        }
    }

    public void addActor(Actor newActor) {
        if (listOfActors.contains(newActor)) {
            System.out.println("Такой актёр уже есть в спектакле!");
        } else {
            listOfActors.add(newActor);
            System.out.println("Актер " + newActor + " добавлен!");
        }
    }

    public void replaceActor(Actor newActor, String surnameToReplace){
        for (int i = 0; i < listOfActors.size(); i++) {
            if (listOfActors.get(i).getSurname().equals(surnameToReplace)){
                listOfActors.set(i, newActor);
                System.out.println("Актёр заменен");
                return;
            }
        }
        System.out.println("Актёр с фамилией: "+surnameToReplace+" не найден.");
        }

    public void InfoOfDirector() {

        director.toString();
    }

    }



