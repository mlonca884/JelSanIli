package hr.algebra.jelsanili;

public class Main {

    public static void main(String[] args) {


        Park park = new Park("Zeleni", 100.5,2006);

        System.out.println("Naziv "+park.getNaziv());
        System.out.println("Povrsina "+park.getPovrsinaKm2());
        System.out.println("Godina prograsenja "+park.getGodinaProglasenja());

    }
}
