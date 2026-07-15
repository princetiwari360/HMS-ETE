package com.example.hmsete;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class MedicineAdapter extends RecyclerView.Adapter<MedicineAdapter.MedicineViewHolder> {

    private Context context;
    private Cursor cursor;

    public MedicineAdapter(Context context, Cursor cursor) {
        this.context = context;
        this.cursor = cursor;
    }

    @NonNull
    @Override
    public MedicineViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_medicine, parent, false);
        return new MedicineViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MedicineViewHolder holder, int position) {
        if (!cursor.moveToPosition(position)) return;

        String name = cursor.getString(cursor.getColumnIndexOrThrow("med_name"));
        String category = cursor.getString(cursor.getColumnIndexOrThrow("med_category"));
        int stock = cursor.getInt(cursor.getColumnIndexOrThrow("med_stock"));
        double price = cursor.getDouble(cursor.getColumnIndexOrThrow("med_price"));

        holder.tvName.setText(name);
        holder.tvCategory.setText("Type: " + category);
        holder.tvStock.setText("Stock: " + stock);
        holder.tvPrice.setText("₹ " + price);
    }

    @Override
    public int getItemCount() {
        return cursor != null ? cursor.getCount() : 0;
    }

    public void swapCursor(Cursor newCursor) {
        if (cursor != null) cursor.close();
        cursor = newCursor;
        if (newCursor != null) notifyDataSetChanged();
    }

    public static class MedicineViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvCategory, tvStock, tvPrice;

        public MedicineViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvMedName);
            tvCategory = itemView.findViewById(R.id.tvMedCategory);
            tvStock = itemView.findViewById(R.id.tvMedStock);
            tvPrice = itemView.findViewById(R.id.tvMedPrice);
        }
    }
}