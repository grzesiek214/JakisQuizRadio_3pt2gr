package com.example.jakisquizradio_3pt2gr;

import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private List<Pytanie> pytania;
    private TextView textViewTresc;
    private RadioGroup radioGroup;
    private RadioButton radioButtonA, radioButtonB, radioButtonC, radioButtonD;
    private RadioButton[] radioButtons;
    private Button button;
    private int aktualnePytanie = 0;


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
            sprawdzOdpowiedz(aktualnePytanie);
            Toast.makeText(this, ""+radioGroup.getCheckedRadioButtonId()+"\n"+R.id.radioButtonA, Toast.LENGTH_SHORT).show();
            aktualnePytanie++;
            wypelnijWidokPytania(aktualnePytanie);
            radioGroup.clearCheck();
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
        if (aktualnePytanie >= pytania.size()) return;

        Pytanie aktualnePytanie = pytania.get(ktorePytanie);
        textViewTresc.setText(aktualnePytanie.getTrescPytania());

        for (int i = 0; i < radioButtons.length; i++) {
            radioButtons[i].setText(aktualnePytanie.getOdpowiedzi()[i]);
        }
    }

    private boolean sprawdzOdpowiedz(int ktorePytanie) {
        int zaznaczonaOdpowiedz = -1;

//        for (int i = 0; i < radioButtons.length; i++) {
//            if (radioGroup.getCheckedRadioButtonId() == radioButtons[i].getId()) {
//                zaznaczonaOdpowiedz = 0;
//                break;
//            }
//        }

        if (radioGroup.getCheckedRadioButtonId() == R.id.radioButtonA) {
            zaznaczonaOdpowiedz = 0;
        } else if (radioGroup.getCheckedRadioButtonId() == R.id.radioButtonB) {
            zaznaczonaOdpowiedz = 1;
        } else if (radioGroup.getCheckedRadioButtonId() == R.id.radioButtonC) {
            zaznaczonaOdpowiedz = 2;
        } else if (radioGroup.getCheckedRadioButtonId() == R.id.radioButtonD) {
            zaznaczonaOdpowiedz = 3;
        }

        Pytanie pytanie = pytania.get(aktualnePytanie);

        boolean czyPoprawnie = zaznaczonaOdpowiedz == pytanie.getPoprawnaOdpowiedz();
        pytanie.setCzyPoprawnieOdpowiedziano(czyPoprawnie);
        return czyPoprawnie;
    }
}