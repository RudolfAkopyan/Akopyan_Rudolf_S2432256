package org.me.gcu.akopyan_rudolf_s2432256;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class CurrencyAdapter extends RecyclerView.Adapter<CurrencyAdapter.CurrencyViewHolder> {

    private List<CurrencyItem> currencyList;
    private List<CurrencyItem> currencyListFull; // Full copy for search
    private OnItemClickListener listener;

    // Interface for click events
    public interface OnItemClickListener {
        void onItemClick(CurrencyItem item);
    }

    // Constructor
    public CurrencyAdapter(List<CurrencyItem> currencyList, OnItemClickListener listener) {
        this.currencyList = currencyList;
        this.currencyListFull = new ArrayList<>(currencyList);
        this.listener = listener;
    }
    // Filter to show only main currencies (USD, EUR, JPY)
    public void filterMainCurrencies() {
        currencyList.clear();

        for (CurrencyItem item : currencyListFull) {
            String code = item.getCurrencyCode();
            if (code.equals("USD") || code.equals("EUR") || code.equals("JPY")) {
                currencyList.add(item);
            }
        }

        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public CurrencyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.currency_item, parent, false);
        return new CurrencyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CurrencyViewHolder holder, int position) {
        CurrencyItem item = currencyList.get(position);
        holder.bind(item, listener);
    }

    @Override
    public int getItemCount() {
        return currencyList.size();
    }

    // SEARCH FILTER METHOD - This is what makes search work!
    public void filter(String query) {
        currencyList.clear();

        if (query.isEmpty()) {
            // If search is empty, show everything
            currencyList.addAll(currencyListFull);
        } else {
            // Filter by currency code or name
            String queryLower = query.toLowerCase(Locale.getDefault());
            for (CurrencyItem item : currencyListFull) {
                if (item.getCurrencyCode().toLowerCase().contains(queryLower) ||
                        item.getCurrencyName().toLowerCase().contains(queryLower)) {
                    currencyList.add(item);
                }
            }
        }
        notifyDataSetChanged(); // Tell RecyclerView to refresh
    }

    // Update data when refreshed
    public void updateData(List<CurrencyItem> newList) {
        this.currencyList = new ArrayList<>(newList);
        this.currencyListFull = new ArrayList<>(newList);
        notifyDataSetChanged();
    }

    // ViewHolder - holds the views for each item
    public static class CurrencyViewHolder extends RecyclerView.ViewHolder {
        private CardView cardView;
        private ImageView currencyFlagImage;
        private TextView currencyCodeText;
        private TextView currencyNameText;
        private TextView exchangeRateText;

        public CurrencyViewHolder(@NonNull View itemView) {
            super(itemView);
            cardView = itemView.findViewById(R.id.currencyCardView);
            currencyFlagImage = itemView.findViewById(R.id.currencyFlagImage);
            currencyCodeText = itemView.findViewById(R.id.currencyCodeText);
            currencyNameText = itemView.findViewById(R.id.currencyNameText);
            exchangeRateText = itemView.findViewById(R.id.exchangeRateText);
        }
        
        public void bind(final CurrencyItem item, final OnItemClickListener listener) {
            // Set the text data
            currencyCodeText.setText(item.getCurrencyCode());
            currencyNameText.setText(item.getCurrencyName());
            exchangeRateText.setText(String.format("1.00 = %s",
                    item.getExchangeRate()));
            int flagResourceId = FlagMapper.getFlagResourceId(itemView.getContext(),item.getCurrencyCode());

            if(flagResourceId != 0) {
                currencyFlagImage.setImageResource(flagResourceId);
                currencyFlagImage.setVisibility(View.VISIBLE);
            } else {
                currencyFlagImage.setImageResource(android.R.drawable.ic_menu_help);
                currencyFlagImage.setVisibility(View.VISIBLE);
            }


            // COLOR CODING based on exchange rate strength
            double rate = item.getEchangeRateAsDouble();
            int color;

            if (rate < 1.0) {
                // Strong currency (like USD, EUR)
                color = Color.parseColor("#4CAF50"); // Green
            } else if (rate < 5.0) {
                // Moderate currency
                color = Color.parseColor("#2196F3"); // Blue
            } else if (rate < 10.0) {
                // Weaker currency
                color = Color.parseColor("#FF9800"); // Orange
            } else {
                // Very weak currency (like JPY)
                color = Color.parseColor("#F44336"); // Red
            }

            cardView.setCardBackgroundColor(color);

            // Handle clicks
            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (listener != null) {
                        listener.onItemClick(item);
                    }
                }
            });
        }
    }
}