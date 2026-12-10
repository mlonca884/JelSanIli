package hr.algebra.jelsanili;

public class Park {

    private String naziv;
    private double povrsinaKm2;
    private int godinaProglasenja;

    public Park(String naziv, double povrsinaKm2, int godinaProglasenja) {
        this.naziv = naziv;
        setPovrsinaKm2(povrsinaKm2);
        this.godinaProglasenja = godinaProglasenja;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public double getPovrsinaKm2() {
        return povrsinaKm2;
    }

    public void setPovrsinaKm2(double povrsinaKm2) {
        if (povrsinaKm2 < 0) {
            throw new NeispravnaPovrsinaParkaException(povrsinaKm2);
        }

        this.povrsinaKm2 = povrsinaKm2;
    }

    public int getGodinaProglasenja() {
        return godinaProglasenja;
    }

    public void setGodinaProglasenja(int godinaProglasenja) {
        this.godinaProglasenja = godinaProglasenja;
    }


}
