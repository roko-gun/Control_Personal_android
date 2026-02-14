package com.sena3070412.controlpersonal;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class AdminActivity extends AppCompatActivity {

    Button btnRegistro, btnConsulta;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin);

        btnRegistro = findViewById(R.id.btnRegistro);
        btnConsulta = findViewById(R.id.btnConsulta);

        btnRegistro.setOnClickListener(v ->
                startActivity(new Intent(this, RegistroFacialActivity.class)));

        btnConsulta.setOnClickListener(v ->
                startActivity(new Intent(this, ConsultaActivity.class)));
    }
}