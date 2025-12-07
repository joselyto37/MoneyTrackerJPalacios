package com.example.moneytrackerjpalacios;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class TransactionAdapter extends RecyclerView.Adapter<TransactionAdapter.ViewHolder> {

    private Context context;
    private List<Transaction> transactionList;
    private TransactionDao transactionDao;

    public TransactionAdapter(Context context, List<Transaction> transactionList) {
        this.context = context;
        this.transactionList = transactionList;
        transactionDao = new TransactionDao(context); // Inicializamos DAO aquí
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_transaction, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Transaction t = transactionList.get(position);

        holder.txtDescription.setText(t.getDescription());
        holder.txtAmount.setText("$" + String.format("%.2f", t.getAmount()));
        holder.txtDate.setText(t.getDate());

        // Cambiar color según tipo
        if ("DEBIT".equals(t.getType())) {
            holder.txtAmount.setTextColor(Color.RED);
        } else if ("CREDIT".equals(t.getType())) {
            holder.txtAmount.setTextColor(Color.GREEN);
        } else {
            holder.txtAmount.setTextColor(Color.BLACK);
        }

        // Botón Eliminar
        holder.btnDelete.setOnClickListener(v -> {
            boolean deleted = transactionDao.delete(t.getId());
            if (deleted) {
                Toast.makeText(context, "Transacción eliminada", Toast.LENGTH_SHORT).show();
                transactionList.remove(position);
                notifyItemRemoved(position);
            } else {
                Toast.makeText(context, "Error al eliminar", Toast.LENGTH_SHORT).show();
            }
        });

        // Botón Editar
        holder.btnEdit.setOnClickListener(v -> {
            Intent intent = new Intent(context, AddTransactionActivity.class);
            intent.putExtra("transactionId", t.getId());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return transactionList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView txtDescription, txtAmount, txtDate;
        Button btnEdit, btnDelete;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            txtDescription = itemView.findViewById(R.id.txtDescription);
            txtAmount = itemView.findViewById(R.id.txtAmount);
            txtDate = itemView.findViewById(R.id.txtDate);

            btnEdit = itemView.findViewById(R.id.btnEdit);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}



