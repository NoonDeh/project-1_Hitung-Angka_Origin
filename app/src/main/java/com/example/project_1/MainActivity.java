package com.example.project_1;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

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
        count++;

        Teks_1.setText(count+"");
    }


}