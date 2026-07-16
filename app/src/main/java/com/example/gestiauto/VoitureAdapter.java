package com.example.gestiauto;

import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.content.Intent;
import android.widget.PopupMenu;

import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class VoitureAdapter extends RecyclerView.Adapter<VoitureAdapter.VoitureViewHolder> {
    private Context context;
    private List<Voiture> listVoiture;

    //constructeur
    public VoitureAdapter(Context context, List<Voiture> listVoiture) {
        this.context = context;
        this.listVoiture = listVoiture;
    }

    @Override
    public VoitureViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View vue = LayoutInflater.from(context).inflate(R.layout.item_voiture, parent, false);
        return new VoitureViewHolder(vue);
    }

    @Override

    public void onBindViewHolder(VoitureViewHolder holder, int position) {
        Voiture v = listVoiture.get(position);

        holder.tvNom.setText(v.getNom());
        holder.tvDatenais.setText(v.getDatenais());

        if (v.getPhoto() != null && !v.getPhoto().isEmpty()) {
            holder.ivPhoto.setImageURI(Uri.parse(v.getPhoto()));
        } else {
            holder.ivPhoto.setImageResource(android.R.drawable.ic_menu_report_image);
        }

        holder.itemView.setOnLongClickListener(view -> {
            PopupMenu popup = new PopupMenu(context, view);
            popup.getMenu().add(0, 1, 0, "Modifier");
            popup.getMenu().add(0, 2, 1, "Supprimer");

            popup.setOnMenuItemClickListener(item -> {
                if (item.getItemId() == 1) {
                    Intent intent = new Intent(context, AjoutModifierActivity.class);
                    intent.putExtra("idvoit", v.getIdvoit());
                    context.startActivity(intent);
                    return true;
                } else if (item.getItemId() == 2) {
                    DatabaseHelper dbHelper = new DatabaseHelper(context);
                    dbHelper.supprimerVoiture(v);
                    listVoiture.remove(position);
                    notifyItemRemoved(position);
                    notifyItemRangeChanged(position, listVoiture.size());
                    return true;
                }
                return false;
            });

            popup.show();
            return true;
        });
    }


    @Override
    public int getItemCount() {
        return listVoiture.size();
    }
    static class VoitureViewHolder extends RecyclerView.ViewHolder {
        ImageView ivPhoto;
        TextView tvNom, tvDatenais ;
        public VoitureViewHolder(View itemView) {
            super(itemView);
            ivPhoto = itemView.findViewById(R.id.ivPhoto);
            tvNom = itemView.findViewById(R.id.tvNom);
            tvDatenais = itemView.findViewById(R.id.tvDatenais);
        }
    }
    public void mettreAJourListe(List<Voiture> nouvelleListe) {
        this.listVoiture = nouvelleListe;
        notifyDataSetChanged();
    }
}
