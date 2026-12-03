package com.example.lab10;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import android.content.Intent;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.List;

public class ListaVentilatoareActivity extends AppCompatActivity {

    private List<Ventilator> listaVentilatoare = new ArrayList<>();
    private ArrayAdapter<Ventilator> adapter;
    private VentilatorDAO dao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_lista_ventilatoare);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        dao = VentilatorDB.getInstance(this).getVentilatorDAO();

        EditText etCautaMarca = findViewById(R.id.etCautaMarca);
        Button btnCautaMarca = findViewById(R.id.btnCautaMarca);
        Button btnToate = findViewById(R.id.btnToate);
        Button btnFiltruViteza = findViewById(R.id.btnFiltruViteza);
        Button btnStergeTot = findViewById(R.id.btnStergeTot);
        ListView lvVentilatoare = findViewById(R.id.lvVentilatoare);

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, listaVentilatoare);
        lvVentilatoare.setAdapter(adapter);

        // Metoda de selectie a unui obiect din baza de date pe baza uneui criteriu
        btnCautaMarca.setOnClickListener(v -> {
            String marca = etCautaMarca.getText().toString().trim();
            if (marca.isEmpty()) {
                Toast.makeText(this, "Introdu o marca!", Toast.LENGTH_SHORT).show();
                return;
            }
            Ventilator gasit = dao.getVentilatorByMarca(marca);
            listaVentilatoare.clear();
            if (gasit != null) {
                listaVentilatoare.add(gasit);
            } else {
                Toast.makeText(this, "Nu exista niciun ventilator cu aceasta marca!", Toast.LENGTH_SHORT).show();
            }
            adapter.notifyDataSetChanged();
        });

        // selectie pe baza vitezei
        btnFiltruViteza.setOnClickListener(v -> {
            listaVentilatoare.clear();
            listaVentilatoare.addAll(dao.getVentilatoareByViteza(3));
            adapter.notifyDataSetChanged();
        });

        // Metoda de selectie a tuturor inregistrarilor din tabela; - in activitatea de afisare a obiectelor, aduceti si din baza de date obiectele salvate si le afisati in acelasi ListView
        btnToate.setOnClickListener(v -> incarcaToateVentilatoarele());

        // Alte metode de lucru cu inregistrarile din baza de date
        // stergerea tuturor inregistrarilor
        btnStergeTot.setOnClickListener(v -> {
            dao.deleteAll();
            incarcaToateVentilatoarele();
            Toast.makeText(this, "Toate inregistrarile au fost sterse!", Toast.LENGTH_SHORT).show();
        });

        // stergerea unui singur obiect la apasare lunga
        lvVentilatoare.setOnItemLongClickListener((parent, view, position, id) -> {
            Ventilator selectat = listaVentilatoare.get(position);
            dao.deleteVentilator(selectat);
            incarcaToateVentilatoarele();
            Toast.makeText(this, "Ventilator sters!", Toast.LENGTH_SHORT).show();
            return true;
        });

        // bonus
        lvVentilatoare.setOnItemClickListener((parent, view, position, id) -> {
            Ventilator selectat = listaVentilatoare.get(position);
            Intent it = new Intent(ListaVentilatoareActivity.this, AdaugaVentilatorActivity.class);
            it.putExtra("ventilator_edit", selectat);
            startActivity(it);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        incarcaToateVentilatoarele();
    }

    private void incarcaToateVentilatoarele() {
        listaVentilatoare.clear();
        listaVentilatoare.addAll(dao.getAllVentilatoare());
        adapter.notifyDataSetChanged();
    }
}