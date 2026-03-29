package com.example.soccermanager.ui;
import android.view.*;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.example.soccermanager.model.SoccerEntity;
import java.util.List;

public class GenericAdapter<T extends SoccerEntity> extends RecyclerView.Adapter<GenericAdapter.ViewHolder> {
    private List<T> items;
    public GenericAdapter(List<T> items) { this.items = items; }
    public void update(List<T> newList) { this.items = newList; notifyDataSetChanged(); }

    @Override public ViewHolder onCreateViewHolder(ViewGroup p, int vt) {
        View v = LayoutInflater.from(p.getContext()).inflate(android.R.layout.simple_list_item_2, p, false);
        return new ViewHolder(v);
    }
    @Override public void onBindViewHolder(ViewHolder h, int p) {
        T item = items.get(p);
        h.t1.setText(item.getName());
        h.t2.setText(item.getId());
    }
    @Override public int getItemCount() { return items.size(); }
    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView t1, t2;
        ViewHolder(View v) { super(v); t1 = v.findViewById(android.R.id.text1); t2 = v.findViewById(android.R.id.text2); }
    }
}