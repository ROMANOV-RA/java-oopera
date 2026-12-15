package ru.practicum.javaoopera.person;

import java.util.Objects;

public class Actor extends Person {
    private final int height;

    public Actor(String name, String surname, Gender gender, int height) {
        super(name, surname, gender);
        this.height = height;
    }

    public int getHeight() {
        return height;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Actor actor = (Actor) o;
        return getName().equals(actor.getName())
                && getSurname().equals(actor.getSurname())
                && getHeight() == actor.getHeight();
    }

    @Override
    public int hashCode() {
        return Objects.hash(getName(), getSurname(), getHeight());
    }

    @Override
    public String toString() {
        return "Actor{" +
                "height=" + height +
                "} " + super.toString();
    }
}
