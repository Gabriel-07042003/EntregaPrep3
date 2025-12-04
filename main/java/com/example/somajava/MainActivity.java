package com.example.somajava;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private TextView tvres;
    private EditText etSoma;
    private Button btncalc;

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

        etSoma = findViewById(R.id.etSoma);
        tvres = findViewById(R.id.tvres);
        btncalc = findViewById(R.id.btncalc);

        btncalc.setOnClickListener(op -> serie());






    }

    public void serie(){
        try {
            int n = Integer.parseInt(etSoma.getText().toString());

            if (n <= 0 || n > 20){
                tvres.setText(getString(R.string.erro));
                etSoma.setText("");
                return;
            }

            double soma = 0;
            double termo;
            int iquad;

            for (int i = 1; i <= n; i++){
                iquad = i * i;
                termo = (double) i / iquad;
                soma += termo;
            }

            tvres.setText(getString(R.string.result) + soma);
            etSoma.setText("");

        } catch (Exception e){
            tvres.setText(getString(R.string.erro));
            etSoma.setText("");
        }
    }
}