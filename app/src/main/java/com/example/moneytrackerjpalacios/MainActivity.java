package com.example.moneytrackerjpalacios;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerTransactions;
    Button btnAdd;
    TransactionAdapter adapter;
    TransactionDao transactionDao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Vistas
        recyclerTransactions = findViewById(R.id.recyclerTransactions);
        btnAdd = findViewById(R.id.btnAdd);

        // DAO
        transactionDao = new TransactionDao(this);

        // RecyclerView
        recyclerTransactions.setLayoutManager(new LinearLayoutManager(this));

        // Cargar transacciones al inicio
        loadTransactions();

        // Botón Agregar
        btnAdd.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddTransactionActivity.class);
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadTransactions(); // Refresca la lista después de agregar
    }

    private void loadTransactions() {
        List<Transaction> list = transactionDao.getAll();
        adapter = new TransactionAdapter(this, list);
        recyclerTransactions.setAdapter(adapter);
    }
}



