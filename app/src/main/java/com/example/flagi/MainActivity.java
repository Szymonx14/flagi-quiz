package com.example.flagi;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private TextView textViewPolecenie;
    private int licznikPrzyciskow = 0;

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

        textViewPolecenie = findViewById(R.id.textViewPolecenie);
    }

    public void test(View view) {
        view.setVisibility(View.INVISIBLE);
        licznikPrzyciskow++;
        if(licznikPrzyciskow == 4){
            textViewPolecenie.setText("Brawo to jest flaga Polski");
        }
    }


    public void dobre(View view) {
        Toast.makeText(MainActivity.this, R.string.komunikat, Toast.LENGTH_SHORT).show();
    }
}