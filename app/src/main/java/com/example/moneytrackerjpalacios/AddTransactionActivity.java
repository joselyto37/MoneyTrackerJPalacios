package com.example.moneytrackerjpalacios;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class AddTransactionActivity extends AppCompatActivity {

    EditText editDescription, editAmount;
    RadioGroup radioType;
    RadioButton radioIncome, radioExpense;
    Button btnSave;

    TransactionDao transactionDao;
    int transactionId = -1; // -1 significa nueva transacción

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.add_transaction);

        // Inicializar vistas
        editDescription = findViewById(R.id.editDescription);
        editAmount = findViewById(R.id.editAmount);
        radioType = findViewById(R.id.radioType);
        radioIncome = findViewById(R.id.radioIncome);
        radioExpense = findViewById(R.id.radioExpense);
        btnSave = findViewById(R.id.btnSave);

        transactionDao = new TransactionDao(this);

        // Revisar si se abrió para editar
        transactionId = getIntent().getIntExtra("transactionId", -1);
        Transaction transaction;
        if (transactionId != -1) {
            // Modo editar: cargar datos existentes
            transaction = transactionDao.getById(transactionId);
            if (transaction != null) {
                editDescription.setText(transaction.getDescription());
                editAmount.setText(String.valueOf(transaction.getAmount()));
                if ("CREDIT".equals(transaction.getType())) radioIncome.setChecked(true);
                else radioExpense.setChecked(true);
            }
        } else {
            // Modo agregar
            transaction = new Transaction();
        }

        btnSave.setOnClickListener(v -> {
            String description = editDescription.getText().toString().trim();
            String amountStr = editAmount.getText().toString().trim();

            if (description.isEmpty() || amountStr.isEmpty()) {
                Toast.makeText(this, "Complete todos los campos", Toast.LENGTH_SHORT).show();
                return;
            }

            double amount;
            try {
                amount = Double.parseDouble(amountStr);
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Monto inválido", Toast.LENGTH_SHORT).show();
                return;
            }

            String type = radioIncome.isChecked() ? "CREDIT" : "DEBIT";

            transaction.setDescription(description);
            transaction.setAmount(amount);
            transaction.setType(type);

            String currentDate = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(new Date());
            transaction.setDate(currentDate);

            boolean success;
            if (transactionId != -1) {
                // Actualizar transacción existente
                success = transactionDao.update(transaction);
            } else {
                // Insertar nueva transacción
                success = transactionDao.insert(transaction);
            }

            if (success) {
                Toast.makeText(this, "Transacción guardada", Toast.LENGTH_SHORT).show();
                setResult(RESULT_OK); // Para que MainActivity sepa que hubo cambio
                finish();
            } else {
                Toast.makeText(this, "Error al guardar", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
