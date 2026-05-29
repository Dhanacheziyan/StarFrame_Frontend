package com.example.starframe;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class MaterialsAdapter extends RecyclerView.Adapter<MaterialsAdapter.ViewHolder> {

    private final List<LearningMaterial> materials;
    private final OnMaterialClickListener listener;

    public interface OnMaterialClickListener {
        void onDownloadClick(LearningMaterial material);
    }

    public MaterialsAdapter(List<LearningMaterial> materials, OnMaterialClickListener listener) {
        this.materials = materials;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_learning_material, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        LearningMaterial material = materials.get(position);
        holder.tvName.setText(material.getName());
        holder.tvCategory.setText(material.getCategory());
        holder.tvSize.setText(material.getSize());

        // Color coding by category
        int categoryColor;
        switch (material.getCategory()) {
            case "Direction":
                categoryColor = 0xFFF43F5E; // Elegant Red
                break;
            case "Cinematography":
                categoryColor = 0xFF3B82F6; // StarFrame Blue
                break;
            case "Script Writing":
                categoryColor = 0xFF8B5CF6; // Purple
                break;
            case "Editing":
                categoryColor = 0xFF10B981; // Green
                break;
            default:
                categoryColor = 0xFF64748B; // Slate
                break;
        }
        holder.tvCategory.setTextColor(categoryColor);

        holder.btnDownload.setOnClickListener(v -> listener.onDownloadClick(material));
    }

    @Override
    public int getItemCount() {
        return materials.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvCategory, tvSize;
        ImageButton btnDownload;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tv_material_name);
            tvCategory = itemView.findViewById(R.id.tv_material_category);
            tvSize = itemView.findViewById(R.id.tv_material_size);
            btnDownload = itemView.findViewById(R.id.btn_download);
        }
    }
}
