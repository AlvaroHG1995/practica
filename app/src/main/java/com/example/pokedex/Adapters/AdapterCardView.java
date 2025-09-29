package com.example.pokedex.Adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.pokedex.R;

import java.util.ArrayList;

public class AdapterCardView extends RecyclerView.Adapter<AdapterCardView.CardViewHolder> {

    private ArrayList<String> cardList;

    public AdapterCardView(ArrayList<String> cardList) {
        this.cardList = cardList;
    }

    @NonNull
    @Override
    public CardViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.card_view, parent, false);
        return new CardViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CardViewHolder holder, int position) {
        String cardText = cardList.get(position);
        holder.textViewCardView.setText(cardText);
    }

    @Override
    public int getItemCount() {
        return cardList.size();
    }

    public static class CardViewHolder extends RecyclerView.ViewHolder {

        public TextView textViewCardView;

        public CardViewHolder(@NonNull View itemView) {
            super(itemView);
            textViewCardView = itemView.findViewById(R.id.textViewCardViewNombre); // Cambia el ID según tu layout
        }
    }
}
