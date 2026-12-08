package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText poleLiczby;
    private Button przyciskSortuj;
    private Button przyciskWyczysc;
    private TextView tekstWynik;
    private TextView tekstBlad;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        poleLiczby = findViewById(R.id.txtLiczby);
        przyciskSortuj = findViewById(R.id.przyciskSortuj);
        przyciskWyczysc = findViewById(R.id.przyciskWyczysc);
        tekstWynik = findViewById(R.id.wynikTextView);
        tekstBlad = findViewById(R.id.bladTextView);

        przyciskSortuj.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                tekstBlad.setText("");
                tekstWynik.setText("Wynik sortowania:");

                String wpisanyTekst = poleLiczby.getText().toString().trim();

                if (wpisanyTekst.isEmpty()) {
                    tekstBlad.setText("Błąd: Pole nie może być puste.");
                    return;
                }

                String[] podzielone = wpisanyTekst.split("[,\\s]+");

                if (podzielone.length != 10) {
                    tekstBlad.setText("Błąd: Podaj dokładnie 10 liczb.");
                    return;
                }

                int[] liczby = new int[10];

                try {
                    for (int i = 0; i < 10; i++) {
                        liczby[i] = Integer.parseInt(podzielone[i]);
                    }
                } catch (NumberFormatException e) {
                    tekstBlad.setText("Błąd: Wszystkie wartości muszą być liczbami całkowitymi.");
                    return;
                }

                int n = liczby.length;
                for (int i = 0; i < n - 1; i++) {
                    for (int j = 0; j < n - i - 1; j++) {
                        if (liczby[j] < liczby[j + 1]) {
                            int tymczasowa = liczby[j];
                            liczby[j] = liczby[j + 1];
                            liczby[j + 1] = tymczasowa;
                        }
                    }
                }

                String wynikTekst = "Wynik sortowania: ";
                for (int i = 0; i < liczby.length; i++) {
                    wynikTekst += liczby[i];
                    if (i < liczby.length - 1) {
                        wynikTekst += ", ";
                    }
                }

                tekstWynik.setText(wynikTekst);
            }
        });

        przyciskWyczysc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                poleLiczby.setText("");
                tekstWynik.setText("Wynik sortowania:");
                tekstBlad.setText("");
            }
        });
    }
}
