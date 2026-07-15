package com.example.hmsete;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class DepartmentAdapter extends RecyclerView.Adapter<DepartmentAdapter.DepartmentViewHolder> {

    private List<Department> departmentList;

    public DepartmentAdapter(List<Department> departmentList) {
        this.departmentList = departmentList;
    }

    @NonNull
    @Override
    public DepartmentViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_department, parent, false);
        return new DepartmentViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull DepartmentViewHolder holder, int position) {
        Department dept = departmentList.get(position);
        holder.tvName.setText(dept.getName());
        holder.tvHeadDoctor.setText("Head: " + dept.getHeadDoctor());
        holder.tvBedCapacity.setText("Bed Capacity: " + dept.getBedCapacity());
        holder.tvEmergency.setText("Ext Contact: " + dept.getEmergencyContact());
    }

    @Override
    public int getItemCount() {
        return departmentList.size();
    }

    public static class DepartmentViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvHeadDoctor, tvBedCapacity, tvEmergency;

        public DepartmentViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvDeptName);
            tvHeadDoctor = itemView.findViewById(R.id.tvHeadDoctor);
            tvBedCapacity = itemView.findViewById(R.id.tvBedCapacity);
            tvEmergency = itemView.findViewById(R.id.tvEmergencyContact);
        }
    }
}