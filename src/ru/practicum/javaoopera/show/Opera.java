package ru.practicum.javaoopera.show;

import ru.practicum.javaoopera.person.Actor;
import ru.practicum.javaoopera.person.Director;
import ru.practicum.javaoopera.person.Person;

import java.util.List;

public class Opera extends MusicalShow {
    private final int choirSize;

    public Opera(String title, int duration, Director director, List<Actor> listOfActors,
                 Person musicAuthor, String librettoText, int choirSize) {
        super(title, duration, director, listOfActors, musicAuthor, librettoText);
        this.choirSize = choirSize;
    }
}
