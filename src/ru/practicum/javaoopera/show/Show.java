package ru.practicum.javaoopera.show;

import ru.practicum.javaoopera.person.Actor;
import ru.practicum.javaoopera.person.Director;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Show {
    protected final String title;
    protected final int duration;
    protected final Director director;
    protected final List<Actor> listOfActors;

    public Show(String title, int duration, Director director, List<Actor> listOfActors) {
        this.title = title;
        this.duration = duration;
        this.director = director;
        this.listOfActors = listOfActors;
    }

    public void printDirectorInfo() {
        System.out.println("Информация о режиссёре спектакля: ");
        System.out.println(director);
    }

    public void printListOfActors() {
        System.out.println("Список актеров спектакля: ");
        for (Actor actor : listOfActors) {
            System.out.println(actor);
        }
    }

    public void addNewActor(Actor newActor) {
        if (listOfActors.contains(newActor)) {
            System.out.println("Актер " + newActor.getSurname() + " уже существует в списке");
            return;
        }
        listOfActors.add(newActor);
    }

    public void replaceActor(Actor newActor, String surName) {
        if (isSameSurname(surName)) {
            System.out.println("Найдено больше одного кандидата на замену\n");
            return;
        }
        for (Actor actor : listOfActors) {
            if (actor.getSurname().equals(surName)) {
                listOfActors.set(listOfActors.indexOf(actor), newActor);
                return;
            }
        }
        System.out.println("Актера с фамилией " + surName + " нет в списке\n");
    }

    private boolean isSameSurname(String surName) {
        List<String> surNames = new ArrayList<>();
        for (Actor actor : listOfActors) {
            surNames.add(actor.getSurname());
        }
        return Collections.frequency(surNames, surName) > 1;
    }
}
