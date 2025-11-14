package com.example.promeddevicescosting;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.text.DecimalFormat;
import java.util.List;

public class CalculationAdapter extends RecyclerView.Adapter<CalculationAdapter.ViewHolder> {

    private List<CalculationResult> results;
    private DecimalFormat df = new DecimalFormat("#0.00");

    public CalculationAdapter(List<CalculationResult> results) {
        this.results = results;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_calculation, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        CalculationResult result = results.get(position);
        holder.tvBeadwireType.setText(result.getBeadwireTypeName());
        holder.tvTotalCost.setText("₹" + df.format(result.getCostPerBeadwire()));
        holder.tvWireRopeCost.setText("Wire Rope: ₹" + df.format(result.getWireRopeCost()));
        holder.tvSleeveCost.setText("Sleeve: ₹" + df.format(result.getSleeveCost()));
        holder.tvPackagingCost.setText("Packaging: ₹" + df.format(result.getPackagingCost()));
    }

    @Override
    public int getItemCount() {
        return results.size();
    }

    public void updateData(List<CalculationResult> newResults) {
        this.results = newResults;
        notifyDataSetChanged();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvBeadwireType, tvTotalCost, tvWireRopeCost, tvSleeveCost, tvPackagingCost;

        ViewHolder(View itemView) {
            super(itemView);
            tvBeadwireType = itemView.findViewById(R.id.tvBeadwireType);
            tvTotalCost = itemView.findViewById(R.id.tvTotalCost);
            tvWireRopeCost = itemView.findViewById(R.id.tvWireRopeCost);
            tvSleeveCost = itemView.findViewById(R.id.tvSleeveCost);
            tvPackagingCost = itemView.findViewById(R.id.tvPackagingCost);
        }
    }
}
