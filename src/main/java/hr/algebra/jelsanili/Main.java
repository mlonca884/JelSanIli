package hr.algebra.jelsanili;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        Park p = new Park("Zeleni park", 125.5, 1985);

        System.out.println("Naziv: " + p.getNaziv());
        System.out.println("Površina: " + p.getPovrsinaKm2() + " km²");
        System.out.println("Godina proglašenja: " + p.getGodinaProglasenja());


       List<Park> parkovi =List.of(
                        new Park("Crni", 20,2016),
                        new Park("Plavi", 10,1999),
                        new Park("Zeleni", 100.5,2006)
                );

       System.out.println("Ispis svih parkova: ");
       parkovi.stream()
               .forEach(park -> System.out.println(park.getNaziv()+" "+park.getPovrsinaKm2()));

        System.out.println("Filterirani ispis");
        parkovi.stream()
                .filter(park -> park.getPovrsinaKm2()>15)
                .forEach(park -> System.out.println(park.getNaziv()+" "+park.getPovrsinaKm2()));
    }

}
