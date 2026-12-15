package ru.practicum.javaoopera.show;

import ru.practicum.javaoopera.person.Actor;
import ru.practicum.javaoopera.person.Director;
import ru.practicum.javaoopera.person.Person;

import java.util.List;

public class MusicalShow extends Show {
    private final Person musicAuthor;
    private final String librettoText;

    public MusicalShow(String title, int duration, Director director, List<Actor> listOfActors,
                       Person musicAuthor, String librettoText) {
        super(title, duration, director, listOfActors);
        this.musicAuthor = musicAuthor;
        this.librettoText = librettoText;
    }

    public String getLibrettoText() {
        return librettoText;
    }

    public void printLibrettoText() {
        System.out.println("Текст либретто: " + getLibrettoText());
    }
}
