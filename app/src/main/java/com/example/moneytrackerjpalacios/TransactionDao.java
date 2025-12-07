package com.example.moneytrackerjpalacios;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

public class TransactionDao {

    private DatabaseHelper dbHelper;

    public TransactionDao(Context context) {
        dbHelper = new DatabaseHelper(context);
    }

    // ---------------------------
    // INSERTAR NUEVA TRANSACCIÓN
    // ---------------------------
    public boolean insert(Transaction t) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("type", t.getType());
        values.put("amount", t.getAmount());
        values.put("category", t.getCategory());
        values.put("description", t.getDescription());
        values.put("date", t.getDate());
        values.put("payment_method", t.getPaymentMethod());

        long result = db.insert("transactions", null, values);
        db.close();
        return result != -1;
    }

    // ---------------------------
    // OBTENER TODAS LAS TRANSACCIONES
    // ---------------------------
    public List<Transaction> getAll() {
        List<Transaction> list = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM transactions ORDER BY id DESC", null);

        if (cursor.moveToFirst()) {
            do {
                Transaction t = new Transaction();
                t.setId(cursor.getInt(0));             // id
                t.setType(cursor.getString(1));        // type
                t.setAmount(cursor.getDouble(2));      // amount
                t.setCategory(cursor.getString(3));    // category
                t.setDescription(cursor.getString(4)); // description
                t.setDate(cursor.getString(5));        // date
                t.setPaymentMethod(cursor.getString(6));// payment_method
                list.add(t);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return list;
    }

    // ---------------------------
    // OBTENER TRANSACCIÓN POR ID
    // ---------------------------
    public Transaction getById(int id) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM transactions WHERE id=?", new String[]{String.valueOf(id)});
        Transaction t = null;
        if (cursor.moveToFirst()) {
            t = new Transaction();
            t.setId(cursor.getInt(0));
            t.setType(cursor.getString(1));
            t.setAmount(cursor.getDouble(2));
            t.setCategory(cursor.getString(3));
            t.setDescription(cursor.getString(4));
            t.setDate(cursor.getString(5));
            t.setPaymentMethod(cursor.getString(6));
        }
        cursor.close();
        db.close();
        return t;
    }

    // ---------------------------
    // ACTUALIZAR TRANSACCIÓN
    // ---------------------------
    public boolean update(Transaction t) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("type", t.getType());
        values.put("amount", t.getAmount());
        values.put("category", t.getCategory());
        values.put("description", t.getDescription());
        values.put("date", t.getDate());
        values.put("payment_method", t.getPaymentMethod());

        int rows = db.update("transactions", values, "id=?", new String[]{String.valueOf(t.getId())});
        db.close();
        return rows > 0;
    }

    // ---------------------------
    // ELIMINAR TRANSACCIÓN
    // ---------------------------
    public boolean delete(int id) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        int rows = db.delete("transactions", "id=?", new String[]{String.valueOf(id)});
        db.close();
        return rows > 0;
    }
}
