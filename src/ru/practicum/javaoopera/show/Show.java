package ru.practicum.javaoopera.show;

import ru.practicum.javaoopera.person.Actor;
import ru.practicum.javaoopera.person.Director;

import java.util.List;

public class Show {
    private final String title;
    private final int duration;
    private final Director director;
    private final List<Actor> listOfActors;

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
            System.out.println(actor.getName() + " "
                    + actor.getSurname() + " ("
                    + actor.getHeight() + ")");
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
        for (Actor actor : listOfActors) {
            if (actor.getSurname().equals(surName)) {
//                listOfActors.remove(actor);
//                listOfActors.add(newActor);
                listOfActors.set(listOfActors.indexOf(actor), newActor);
                return;
            }
        }
        System.out.println("Актера с фамилией " + surName + " нет в списке\n");
    }
}
