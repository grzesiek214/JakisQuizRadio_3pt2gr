package com.example.jakisquizradio_3pt2gr;

public class Pytanie {
    private String trescPytania;
    private String[] odpowiedzi;
    private int poprawnaOdpowiedz;
    private boolean czyPoprawnieOdpowiedziano;

    public Pytanie(String trescPytania, String odpA, String odpB, String odpD, String odpC, int poprawnaOdpowiedz) {
        this.trescPytania = trescPytania;
        odpowiedzi = new String[] {
                odpA,
                odpB,
                odpC,
                odpD
        };
        this.poprawnaOdpowiedz = poprawnaOdpowiedz;
    }
}
