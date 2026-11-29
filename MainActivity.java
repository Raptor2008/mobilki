package com.example.myapplication;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.ColorUtils;

public class MainActivity extends AppCompatActivity {

    int procentykwadrat = 100;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView napis1 = findViewById(R.id.napiszad1);
        TextView tekstprocenty1 = findViewById(R.id.procentyzad1);
        SeekBar suwak1 = findViewById(R.id.suwak1);

        suwak1.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                tekstprocenty1.setText("Przezroczystosc: " + progress + "%");

                int alfa = (progress * 255) / 100;
                int nowykolor = ColorUtils.setAlphaComponent(Color.BLACK, alfa);
                napis1.setTextColor(nowykolor);
            }
            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}
            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });

        View kwadrat = findViewById(R.id.kwadrat);
        TextView tekstprocenty2 = findViewById(R.id.procentyzad2);
        Button btnminus = findViewById(R.id.przyciskminus);
        Button btnplus = findViewById(R.id.przyciskplus);

        btnminus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (procentykwadrat > 0) {
                    procentykwadrat = procentykwadrat - 10;
                    kwadrat.setAlpha(procentykwadrat / 100f);
                    tekstprocenty2.setText("Wartosc: " + procentykwadrat + "%");
                }
            }
        });

        btnplus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (procentykwadrat < 100) {
                    procentykwadrat = procentykwadrat + 10;
                    kwadrat.setAlpha(procentykwadrat / 100f);
                    tekstprocenty2.setText("Wartosc: " + procentykwadrat + "%");
                }
            }
        });

        LinearLayout panel = findViewById(R.id.mojpanel);
        TextView tekstpanel = findViewById(R.id.tekstwpanelu);
        RadioGroup grupa = findViewById(R.id.gruparadio);
        SeekBar suwak3 = findViewById(R.id.suwak3);

        int kolortla = Color.parseColor("#4CAF50");
        int kolortekstu = Color.WHITE;

        grupa.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                panel.setAlpha(1f);
                panel.setBackgroundColor(kolortla);
                tekstpanel.setTextColor(kolortekstu);

                int progress = suwak3.getProgress();
                int alfa = (progress * 255) / 100;

                if (checkedId == R.id.radiotlo) {
                    panel.setBackgroundColor(ColorUtils.setAlphaComponent(kolortla, alfa));
                } else if (checkedId == R.id.radiotekst) {
                    tekstpanel.setTextColor(ColorUtils.setAlphaComponent(kolortekstu, alfa));
                } else if (checkedId == R.id.radiocaly) {
                    panel.setAlpha(progress / 100f);
                }
            }
        });

        suwak3.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                int wybranyid = grupa.getCheckedRadioButtonId();
                int alfa = (progress * 255) / 100;

                if (wybranyid == R.id.radiotlo) {
                    panel.setBackgroundColor(ColorUtils.setAlphaComponent(kolortla, alfa));
                } else if (wybranyid == R.id.radiotekst) {
                    tekstpanel.setTextColor(ColorUtils.setAlphaComponent(kolortekstu, alfa));
                } else if (wybranyid == R.id.radiocaly) {
                    panel.setAlpha(progress / 100f);
                }
            }
            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}
            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });
    }
}
