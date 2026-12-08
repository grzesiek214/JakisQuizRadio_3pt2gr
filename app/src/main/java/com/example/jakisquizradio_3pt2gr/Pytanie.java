package com.example.jakisquizradio_3pt2gr;

public class Pytanie {
    private String trescPytania;
    private String[] odpowiedzi;
    private int poprawnaOdpowiedz;

    private boolean czyPoprawnieOdpowiedziano;
    private int wybranaOpd = 0;

    public Pytanie(String trescPytania, String odpA, String odpB, String odpC, String odpD, int poprawnaOdpowiedz) {
        this.trescPytania = trescPytania;
        odpowiedzi = new String[] {
                odpA,
                odpB,
                odpC,
                odpD
        };
        this.poprawnaOdpowiedz = poprawnaOdpowiedz;
    }

    public boolean sprawdzOdpowiedz(int odp) {
        czyPoprawnieOdpowiedziano = (odp == poprawnaOdpowiedz);
        return czyPoprawnieOdpowiedziano;
    }

    public String getTrescPytania() {
        return trescPytania;
    }

    public String[] getOdpowiedzi() {
        return odpowiedzi;
    }

    public int getPoprawnaOdpowiedz() {
        return poprawnaOdpowiedz;
    }

    public boolean isCzyPoprawnieOdpowiedziano() {
        return czyPoprawnieOdpowiedziano;
    }

    public void setCzyPoprawnieOdpowiedziano(boolean czyPoprawnieOdpowiedziano) {
        this.czyPoprawnieOdpowiedziano = czyPoprawnieOdpowiedziano;
    }

    public void setWybranaOpd(int wybranaOpd) {
        this.wybranaOpd = wybranaOpd;
    }

    public int getWybranaOpd() {
        return wybranaOpd;
    }
}
