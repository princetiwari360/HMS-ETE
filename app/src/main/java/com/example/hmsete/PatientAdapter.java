package com.example.hmsete;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class PatientAdapter extends RecyclerView.Adapter<PatientAdapter.PatientViewHolder> {

    private Context context;
    private Cursor cursor;
    private DatabaseHelper databaseHelper;

    public PatientAdapter(Context context, Cursor cursor) {
        this.context = context;
        this.cursor = cursor;
        this.databaseHelper = new DatabaseHelper(context); // Setup DB Helper
    }

    @NonNull
    @Override
    public PatientViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_patient, parent, false);
        return new PatientViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PatientViewHolder holder, int position) {
        if (!cursor.moveToPosition(position)) {
            return;
        }

        // Fetch Data from DB
        String id = cursor.getString(cursor.getColumnIndexOrThrow("patient_id"));
        String name = cursor.getString(cursor.getColumnIndexOrThrow("name"));
        String age = cursor.getString(cursor.getColumnIndexOrThrow("age"));
        String gender = cursor.getString(cursor.getColumnIndexOrThrow("gender"));
        String phone = cursor.getString(cursor.getColumnIndexOrThrow("phone"));
        String disease = cursor.getString(cursor.getColumnIndexOrThrow("disease"));

        // Set Data
        holder.tvName.setText(name);
        holder.tvDetails.setText("Age: " + age + " | Gender: " + gender);
        holder.tvDisease.setText("Disease: " + disease);
        holder.tvPhone.setText("Phone: " + phone);

        // Delete Click Listener
        holder.ivDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                boolean deleted = databaseHelper.deletePatient(id);
                if(deleted) {
                    Toast.makeText(context, "Patient Removed Successfully", Toast.LENGTH_SHORT).show();
                    // Refresh List instantly
                    swapCursor(databaseHelper.getAllPatients());
                }
            }
        });
    }

    @Override
    public int getItemCount() {
        return cursor != null ? cursor.getCount() : 0;
    }

    public void swapCursor(Cursor newCursor) {
        if (cursor != null) {
            cursor.close();
        }
        cursor = newCursor;
        if (newCursor != null) {
            notifyDataSetChanged();
        }
    }

    public class PatientViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvDetails, tvDisease, tvPhone;
        ImageView ivDelete; // New Image View

        public PatientViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvPatientName);
            tvDetails = itemView.findViewById(R.id.tvPatientDetails);
            tvDisease = itemView.findViewById(R.id.tvPatientDisease);
            tvPhone = itemView.findViewById(R.id.tvPatientPhone);
            ivDelete = itemView.findViewById(R.id.ivDeletePatient); // Initialize it
        }
    }
}