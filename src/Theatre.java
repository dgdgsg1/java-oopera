import java.util.ArrayList;

public class Theatre {
    public static void main(String[] args){
        Actor actor1 = new Actor("Даша", "Иванова", Person.Gender.FEMALE,170);
        Actor actor2 = new Actor("Саша", "Ильина", Person.Gender.FEMALE,171);
        Actor actor3 = new Actor("Маша", "крот", Person.Gender.FEMALE,172);

        Director director1 = new Director("Соня","Мок", Person.Gender.FEMALE, 3);
        Director director2 = new Director("Цырена","Цыб", Person.Gender.FEMALE, 5);

        String musicAuthor = "Петр Чайковский";
        String choreographer = "Кристина Эриковна";

        Show show = new Show("Opa", 120, director1, new ArrayList<>());
        Opera opera = new Opera(30, musicAuthor, "Либретто оперы", "Gor", 2, director2
        , new ArrayList<>());
        Ballet ballet = new Ballet(choreographer, musicAuthor, "Либретто балета", "Gora", 2
                , director2
                , new ArrayList<>());

        show.addActor(actor1);
        show.addActor(actor2);

        opera.addActor(actor1);
        opera.addActor(actor3);

        ballet.addActor(actor2);
        ballet.addActor(actor3);

        String string = director1.toString();
        System.out.println(string);

        System.out.println("Актёры обычного спектакля: ");
            show.printListOfActors();

        System.out.println("Актёры оперы: ");
            opera.printListOfActors();

        System.out.println("Актёры балета: ");
            ballet.printListOfActors();


        System.out.println("Замена актера в опере:");
        opera.replaceActor(actor2, "Иванова");
        opera.printListOfActors();

        // 6. Пытаемся заменить в другом спектакле несуществующего актёра.
        System.out.println("Попытка замены несуществующего актера в балете:");
        ballet.replaceActor(actor1, "Неизвестный");

        // 7. Для оперного и балетного спектакля выводим текст либретто.
        System.out.println("Либретто оперы:");
        opera.printLibrettoText();

        System.out.println("Либретто балета:");
        ballet.printLibrettoText();
    }
}





