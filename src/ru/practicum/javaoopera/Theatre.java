package ru.practicum.javaoopera;

import ru.practicum.javaoopera.person.Actor;
import ru.practicum.javaoopera.person.Director;
import ru.practicum.javaoopera.person.Gender;
import ru.practicum.javaoopera.person.Person;
import ru.practicum.javaoopera.show.Ballet;
import ru.practicum.javaoopera.show.Opera;
import ru.practicum.javaoopera.show.Show;

import java.util.ArrayList;

public class Theatre {
    public static void main(String[] args) {

        //Режиссёры
        final Director directorOfMusicals = new Director("Валентин", "Варецкий", Gender.MALE, 6);
        final Director directorOfClassics = new Director("Антон", "Фёдоров", Gender.MALE, 10);

        //Актёры
        final Actor actor1 = new Actor("Тимофей", "Трибунцев", Gender.MALE, 175);
        final Actor actor2 = new Actor("Мария", "Лапшина", Gender.FEMALE, 167);
        final Actor actor3 = new Actor("Алиса", "Молчанова", Gender.FEMALE, 171);

        //Автор музыки
        final Person musicAuthor = new Person("Mitch", "Leigh", Gender.MALE);

        //Хореограф
        final Person choreographer = new Person("Александр", "Горский", Gender.MALE);

        //Спектакли
        final Show showClassic = new Show("Дон Кихот", 2, directorOfClassics, new ArrayList<>());
        final Ballet showBallet = new Ballet("Лебединое озеро", 3, directorOfMusicals, new ArrayList<>(),
                musicAuthor,
                """
                        Встреча у озера. На свой праздник совершеннолетия принц Зигфрид узнает,
                        что на балу ему нужно выбрать невесту. Уйдя к лесному озеру, он встречает заколдованную
                        девушку-лебедя Одетту. Злой колдун Ротбарт превратил её и других девушек в птиц,
                        а снять чары может только верная любовь и клятва. Зигфрид клянется ей в преданности.
                        """,
                choreographer);
        final Opera showOpera = new Opera("Евгений Онегин", 3, directorOfMusicals, new ArrayList<>(),
                musicAuthor,
                """
                        В усадьбе Лариных поэт Владимир Ленский (жених Ольги) знакомит свою невесту и ее сестру Татьяну
                        со своим столичным другом Евгением Онегиным, в которого Татьяна сразу влюбляется. Ночью в своей 
                        комнате взволнованная Татьяна признается няне Филиппьевне в любви и решается написать Онегину
                        письмо с пылким признанием.
                        В саду усадьбы Онегин холодно отвергает чувства девушки и читает ей нравоучительную отповедь,
                        ссылаясь на свою неготовность к семейной жизни.
                        """,
                48);

        //Распределение актеров по спектаклям
        showClassic.addNewActor(actor1);
        showClassic.addNewActor(actor2);
        showBallet.addNewActor(actor2);
        showBallet.addNewActor(actor3);
        showOpera.addNewActor(actor1);
        showOpera.addNewActor(actor2);
        showOpera.addNewActor(actor3);

        //Вывод списка актеров по спектаклям
        System.out.println("\nОбычный спектакль");
        showClassic.printListOfActors();
        System.out.println("\nБалет");
        showBallet.printListOfActors();
        System.out.println("\nОпера");
        showOpera.printListOfActors();

        //Замена актеров
        System.out.println("\nЗамена актера в обычном спектакле");
        showClassic.replaceActor(actor3, "Лапшина");
        showClassic.printListOfActors();
        System.out.println("\nЗамена актера в балете");
        showBallet.replaceActor(actor1, "Иванов");

        //Вывод текста либретто
        System.out.println("Либретто оперы:");
        System.out.println(showOpera.getLibrettoText());
        System.out.println("Либретто балета:");
        System.out.println(showBallet.getLibrettoText());
    }
}
