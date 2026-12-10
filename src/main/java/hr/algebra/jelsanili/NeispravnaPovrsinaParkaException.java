package hr.algebra.jelsanili;

public class NeispravnaPovrsinaParkaException extends IllegalArgumentException  {

    public NeispravnaPovrsinaParkaException(double povrsinaKm2) {
        super("Površina parka ne može biti negativna. Uneseno je "
                + povrsinaKm2 + " km².");}


}
