package com.example.kartkowaka;

import android.os.Bundle;
import android.os.PersistableBundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Random;

import kotlin.random.URandomKt;

public class MainActivity extends AppCompatActivity {     //GR.2
    private Button polubButton, losujButton;
    private ImageView zdjecie;
    private ArrayList<Grafika> galeria = new ArrayList<>();
    private TextView licznikPolubien;
    private int iloscPolubien = 0, wylosowaneZdjecie = 0, wylosowaneKopia = 0;
    private Random random = new Random();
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
        Repozytorium repozytorium = new Repozytorium();
        galeria = repozytorium.zwrocZdjecie();

        if(savedInstanceState != null){
            wylosowaneZdjecie =  savedInstanceState.getInt("WYLOSOWANEZDJECIE");

        }
        polubButton = findViewById(R.id.polubButton);
        losujButton = findViewById(R.id.losujButton);
        zdjecie = findViewById(R.id.imageView);
        licznikPolubien = findViewById(R.id.iloscPolubien);
        zdjecie.setImageResource(galeria.get(wylosowaneZdjecie).getZdjecie());
        licznikPolubien.setText(galeria.get(wylosowaneZdjecie).getIloscPolubien() + "");
        iloscPolubien = galeria.get(wylosowaneZdjecie).getIloscPolubien();



        polubButton.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        iloscPolubien++;
                        galeria.get(wylosowaneZdjecie).setIloscPolubien(iloscPolubien);
                        licznikPolubien.setText(galeria.get(wylosowaneZdjecie).getIloscPolubien() + "");
                    }
                }
        );
        losujButton.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        wylosowaneZdjecie = losowanieZdjecia();
                        zdjecie.setImageResource(galeria.get(wylosowaneZdjecie).getZdjecie());
                        licznikPolubien.setText(galeria.get(wylosowaneZdjecie).getIloscPolubien() + "");
                        iloscPolubien = galeria.get(wylosowaneZdjecie).getIloscPolubien();

                    }
                }
        );

    }
    private int losowanieZdjecia(){
        wylosowaneKopia = wylosowaneZdjecie;
        wylosowaneZdjecie = random.nextInt(galeria.size());
        while(wylosowaneZdjecie == wylosowaneKopia){
            wylosowaneZdjecie = random.nextInt(galeria.size());

        }
        return wylosowaneZdjecie;
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState, @NonNull PersistableBundle outPersistentState) {
        super.onSaveInstanceState(outState, outPersistentState);
        outState.putInt("WYLOSOWANEZDJECIE", wylosowaneZdjecie);
    }
}