package com.example.lab10;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

public class AdaugaVentilatorActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_adauga_ventilator);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        EditText etMarca = findViewById(R.id.etMarca);
        EditText etViteza = findViewById(R.id.etViteza);
        EditText etPutere = findViewById(R.id.etPutereConsumata);
        CheckBox cbOscilatie = findViewById(R.id.cbOscilatie);
        CheckBox cbPornit = findViewById(R.id.cbPornit);
        Button btnSalveaza = findViewById(R.id.btnSalveaza);

        Ventilator ventilatorDeEditat = getIntent().getParcelableExtra("ventilator_edit");
        if (ventilatorDeEditat != null) {
            etMarca.setText(ventilatorDeEditat.getMarca());
            etViteza.setText(String.valueOf(ventilatorDeEditat.getViteza()));
            etPutere.setText(String.valueOf(ventilatorDeEditat.getPutereConsumata()));
            cbOscilatie.setChecked(ventilatorDeEditat.getAreOscilatie());
            cbPornit.setChecked(ventilatorDeEditat.getEstePornit());
            btnSalveaza.setText("Actualizeaza in baza de date");
        }

        btnSalveaza.setOnClickListener(v -> {
            String marca = etMarca.getText().toString().trim();
            String vitezaStr = etViteza.getText().toString().trim();
            String putereStr = etPutere.getText().toString().trim();

            if (marca.isEmpty() || vitezaStr.isEmpty() || putereStr.isEmpty()) {
                Toast.makeText(this, "Completeaza toate campurile!", Toast.LENGTH_SHORT).show();
                return;
            }

            int viteza = Integer.parseInt(vitezaStr);
            double putere = Double.parseDouble(putereStr);
            boolean areOscilatie = cbOscilatie.isChecked();
            boolean estePornit = cbPornit.isChecked();

//            Ventilator ventilator = new Ventilator(marca, viteza, putere, areOscilatie, estePornit);
//            // inserare in baza de date Room
//            VentilatorDB.getInstance(this).getVentilatorDAO().insertVentilator(ventilator);
//            Toast.makeText(this, "Ventilator salvat in Room!", Toast.LENGTH_SHORT).show();
//            finish();

            if (ventilatorDeEditat == null) {
                Ventilator ventilator = new Ventilator(marca, viteza, putere, areOscilatie, estePornit);
                // inserare in baza de date Room
                VentilatorDB.getInstance(this).getVentilatorDAO().insertVentilator(ventilator);
                Toast.makeText(this, "Ventilator salvat in Room!", Toast.LENGTH_SHORT).show();
            } else {
                ventilatorDeEditat.setMarca(marca);
                ventilatorDeEditat.setViteza(viteza);
                ventilatorDeEditat.setPutereConsumata(putere);
                ventilatorDeEditat.setAreOscilatie(areOscilatie);
                ventilatorDeEditat.setEstePornit(estePornit);
                VentilatorDB.getInstance(this).getVentilatorDAO().updateVentilator(ventilatorDeEditat);
                Toast.makeText(this, "Ventilator actualizat in Room!", Toast.LENGTH_SHORT).show();
            }
            finish();
        });
    }
}