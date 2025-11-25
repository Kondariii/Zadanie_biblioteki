import java.util.*;

public class Main {

    public static void main(String[] args) {

        Random rand = new Random();
        List<Pracownik> pracownicy = new ArrayList<>();

        List<Map<String, Object>> listaMap = new ArrayList<>();
        Set<Integer> idSet = new HashSet<>();

        String[] imiona = {"Adam", "Ewa", "Ola", "Jan", "Kasia"};
        String[] dzialy = {"IT", "HR", "Marketing"};


        for (int i = 0; i < 5; i++) {

            String imie = imiona[rand.nextInt(imiona.length)];
            String dzial = dzialy[rand.nextInt(dzialy.length)];

            int wiek = 20 + rand.nextInt(46);
            double pensja = 3500 + rand.nextInt(1150)+1;
            double efektywnosc = Math.sqrt(wiek) * pensja / 100.0;

            int id = rand.nextInt(10_000);

            idSet.add(id);

            Pracownik p = new Pracownik(imie, dzial, wiek, pensja, efektywnosc);
            pracownicy.add(p);


            Map<String, Object> mapa = new HashMap<>();
            mapa.put("id", id);
            mapa.put("name", imie);
            mapa.put("department", dzial);
            mapa.put("age", wiek);
            mapa.put("salary", pensja);
            mapa.put("efficiency", efektywnosc);

            listaMap.add(mapa);
        }

        System.out.println("Lista pracowników:");
        for (Map<String, Object> m : listaMap) {
            System.out.println(m);
        }

        System.out.println("Lista ID:");
        System.out.println(idSet);
    }
}


class Pracownik {

    String imie;
    String dzial;
    int wiek;
    double pensja;
    double efektywnosc;

    public Pracownik(String imie, String dzial, int wiek, double pensja, double efektywnosc) {
        this.imie = imie;
        this.dzial = dzial;
        this.wiek = wiek;
        this.pensja = pensja;
        this.efektywnosc = efektywnosc;
    }

    public String toString() {
        return imie + "\n dział: " + dzial + "\n wiek: " + wiek + "\n pensja: " + pensja + "\n efektywność: " + efektywnosc;
    }
}
