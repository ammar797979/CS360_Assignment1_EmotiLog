package com.example.a27100051_emotilog.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.a27100051_emotilog.R;
import com.example.a27100051_emotilog.model.SummaryRow;

import java.util.ArrayList;
import java.util.List;

// RecyclerView adapter for summary rows
// Isolates row binding and keeps the activity focused on data flow
public class SummaryAdapter extends RecyclerView.Adapter<SummaryAdapter.ViewHolder> {
    private final List<SummaryRow> rows = new ArrayList<>();

    public void setRows(List<SummaryRow> newRows) {
        rows.clear();
        if (newRows != null) {
            rows.addAll(newRows);
        }
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_summary_row, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        SummaryRow row = rows.get(position);
        holder.txtEmoji.setText(row.getEmoji());
        holder.txtLabel.setText(row.getLabel());
        holder.txtCount.setText(String.valueOf(row.getCount()));
        holder.txtPercent.setText(row.getPercent() + "%");
        holder.progressShare.setProgress(row.getPercent());
    }

    @Override
    public int getItemCount() {
        return rows.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        private final ProgressBar progressShare;
        private final TextView txtEmoji;
        private final TextView txtLabel;
        private final TextView txtCount;
        private final TextView txtPercent;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            progressShare = itemView.findViewById(R.id.progressShare);
            txtEmoji = itemView.findViewById(R.id.txtEmoji);
            txtLabel = itemView.findViewById(R.id.txtLabel);
            txtCount = itemView.findViewById(R.id.txtCount);
            txtPercent = itemView.findViewById(R.id.txtPercent);
        }
    }
}
