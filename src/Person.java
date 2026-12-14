public class Person {
    private String name;
    private String surname;
    private Person.Gender gender;

    public Person(String name, String surname, Person.Gender gender){
        this.name = name;
        this.surname = surname;
        this.gender = gender;
    }

    enum Gender{
        MALE,
        FEMALE
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public Gender getGender() {
        return gender;
    }
}
