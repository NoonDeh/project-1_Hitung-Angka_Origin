package com.example.project_1;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.w3c.dom.Text;

public class MainActivity extends AppCompatActivity {
    int count=0;
    TextView Teks_1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        //ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {//
        //    Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());//
        //    v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);//
        //    return insets;//
        //});//
        Teks_1 = findViewById(R.id.Teks_1);

    }


    //Toast = fungsi untuk memunculkan pop up aplikasi dibawah atau pesan singkat berupa teks dalam bentuk popup (melayang) di atas layar untuk sementara waktu.//
    public void Hitung (View view) {
        Toast.makeText(this, "hello XI PPLG A", Toast.LENGTH_SHORT).show();
    }
    public void klikTombol (View view) {
        int warnaPalet_1 = ContextCompat.getColor(this, R.color.Palet_1);
        int warnaPalet_3 = ContextCompat.getColor(this, R.color.Palet_3);
        int warnaPalet_2 = ContextCompat.getColor(this, R.color.Palet_2);
        int warnaPalet_4 = ContextCompat.getColor(this, R.color.Palet_4);
        count++;

        Teks_1.setText(count+"");

//% = digunakan untuk membagi hasil tidak tersisa

        if (count%10 == 0) {
            Teks_1.setBackgroundColor(warnaPalet_3);
            Teks_1.setTextColor(warnaPalet_4);
            Toast.makeText(this, "Selamat Anda Telah Olahraga Jari Sebanyak : " + count + "!!", Toast.LENGTH_SHORT).show();
        }
        else {
            Teks_1.setBackgroundColor(warnaPalet_1);
            Teks_1.setTextColor(warnaPalet_2);
        }
    }

    public void klikTombolRiset (View view) {
        int warnaPalet_2 = ContextCompat.getColor(this, R.color.Palet_2);
        int warnaPalet_4 = ContextCompat.getColor(this, R.color.Palet_4);
        int warnaPalet_1 = ContextCompat.getColor(this, R.color.Palet_1);
        count=0;

        Toast.makeText(this, "Berhasil Diriset!", Toast.LENGTH_SHORT).show();
        Teks_1.setBackgroundColor(warnaPalet_1);
        Teks_1.setTextColor(warnaPalet_2);
        Teks_1.setText(count+"");
    }

//    public void Teks_1 (View view) {
//
//
//    }

}

