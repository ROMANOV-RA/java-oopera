package ru.practicum.javaoopera.show;

import ru.practicum.javaoopera.person.Actor;
import ru.practicum.javaoopera.person.Director;
import ru.practicum.javaoopera.person.Person;

import java.util.List;

public class Ballet extends MusicalShow {
    private final Person choreographer;

    public Ballet(String title, int duration, Director director, List<Actor> listOfActors,
                  Person musicAuthor, String librettoText, Person choreographer) {
        super(title, duration, director, listOfActors, musicAuthor, librettoText);
        this.choreographer = choreographer;
    }
}
