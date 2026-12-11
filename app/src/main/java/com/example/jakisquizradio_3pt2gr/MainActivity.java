package com.example.jakisquizradio_3pt2gr;

import static android.view.View.INVISIBLE;
import static android.view.View.VISIBLE;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.ColorUtils;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private List<Pytanie> pytania;
    private TextView textViewTresc;
    private TextView textViewPunkty;
    private RadioGroup radioGroup;
    private RadioButton radioButtonA, radioButtonB, radioButtonC, radioButtonD;
    private RadioButton[] radioButtons;
    private Button button;
    private int aktualnePytanie = 0;
    private int liczbaPunktow = 0;
    private boolean czyZakonczono = false;
    private boolean czyOdpowiedziano = false;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        textViewTresc = findViewById(R.id.textViewTresc);
        textViewPunkty = findViewById(R.id.textViewPunkty);
        radioGroup = findViewById(R.id.radioGroup);
        radioButtonA = findViewById(R.id.radioButtonA);
        radioButtonB = findViewById(R.id.radioButtonB);
        radioButtonC = findViewById(R.id.radioButtonC);
        radioButtonD = findViewById(R.id.radioButtonD);
        button = findViewById(R.id.button);

        radioButtons = new RadioButton[]{radioButtonA, radioButtonB, radioButtonC, radioButtonD};

        utworzPytania();
        wypelnijWidokPytania(aktualnePytanie);

        button.setOnClickListener(view -> {
            if (czyZakonczono) {
                aktualnePytanie++;
                if (aktualnePytanie >= pytania.size()) {
                    aktualnePytanie = 0;
                }
                zresetujPrzyciski();

                button.setText("Dalej");
                radioGroup.setVisibility(VISIBLE);
                textViewPunkty.setText("");

                wyswietlPodgladPytania();
            } else {
                if (aktualnePytanie >= pytania.size()) {
                    return;
                }

                wyswietlOdpowiedz();

                if (!czyOdpowiedziano) return;

                radioGroup.clearCheck();
                aktualnePytanie++;
                if (aktualnePytanie >= pytania.size()) {
                    wyswietlPodsumowanie();
                    czyZakonczono = true;
                    aktualnePytanie = 0;
                    return;
                }
            }

            wypelnijWidokPytania(aktualnePytanie);
        });
    }

    private void utworzPytania() {
        pytania = new ArrayList<>();
        pytania.add(new Pytanie("System Android powstał w oparciu o: ",
                "System Windows",
                "System Linux",
                "Mac OS",
                "Został napisany od zera",
                1));
        pytania.add(new Pytanie("Kolejne wersje systemu Android mają często: ",
                "Warzywo",
                "Owoc",
                "Ciastko",
                "Kurczak",
                2));
        pytania.add(new Pytanie("W jakim języku nie progrmauje sie aplikacji mobilnych: ",
                "W Javie",
                "W Kotlinie",
                "W Javascript",
                "W SQL",
                3));
    }

    private void wypelnijWidokPytania(int ktorePytanie) {
        Pytanie aktualnePytanie = pytania.get(ktorePytanie);
        textViewTresc.setText(aktualnePytanie.getTrescPytania());

        for (int i = 0; i < radioButtons.length; i++) {
            radioButtons[i].setText(aktualnePytanie.getOdpowiedzi()[i]);
        }
    }

    private boolean sprawdzOdpowiedz(int ktorePytanie) {
        Pytanie pytanie = pytania.get(ktorePytanie);

        for (int i = 0; i < radioButtons.length; i++) {
            if (radioButtons[i].isChecked()) {
                pytanie.setWybranaOpd(i);
                czyOdpowiedziano = true;
                return pytanie.sprawdzOdpowiedz(i);
            }
        }

        czyOdpowiedziano = false;
        return false;
    }

    private void wyswietlPodsumowanie() {
        textViewTresc.setText("Podsumowanie");
        textViewPunkty.setText(liczbaPunktow + "/" + pytania.size());
        radioGroup.setVisibility(INVISIBLE);
        zablokujRadioButtony();
        button.setText("Sprawdz odpowiedź");
    }

    private void zablokujRadioButtony() {
        for (RadioButton radioButton : radioButtons) {
            radioButton.setEnabled(false);
        }
    }

    private void zresetujPrzyciski() {
        for (RadioButton radioButton : radioButtons) {
            radioButton.setBackgroundColor(Color.TRANSPARENT);
        }
    }

    private void wyswietlOdpowiedz() {
        if (sprawdzOdpowiedz(aktualnePytanie)) {
            Toast.makeText(this, "Bravo!", Toast.LENGTH_SHORT).show();
            liczbaPunktow++;
        } else if (czyOdpowiedziano) {
            Toast.makeText(this, "Schlecht!", Toast.LENGTH_SHORT).show();
        }
    }

    private void wyswietlPodgladPytania() {
        Pytanie pytanie = pytania.get(aktualnePytanie);
        radioGroup.check(radioButtons[pytanie.getWybranaOpd()].getId());

        if (sprawdzOdpowiedz(aktualnePytanie)) {
            radioButtons[pytanie.getWybranaOpd()].setBackgroundColor(ColorUtils.setAlphaComponent(Color.GREEN, 170));
        } else {
            radioButtons[pytanie.getWybranaOpd()].setBackgroundColor(ColorUtils.setAlphaComponent(Color.RED, 170));
        }
    }
}