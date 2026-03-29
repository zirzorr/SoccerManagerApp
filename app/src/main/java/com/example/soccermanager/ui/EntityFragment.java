package com.example.soccermanager.ui;
import android.os.Bundle;
import android.view.*;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.*;
import com.example.soccermanager.model.SoccerEntity;
import java.util.List;

public class EntityFragment<T extends SoccerEntity> extends Fragment {
    private List<T> data;
    private GenericAdapter<T> adapter;
    public EntityFragment(List<T> data) { this.data = data; }
    @Override public View onCreateView(LayoutInflater i, ViewGroup c, Bundle b) {
        RecyclerView r = new RecyclerView(getContext());
        r.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new GenericAdapter<>(data);
        r.setAdapter(adapter);
        return r;
    }
    public void update(List<T> newList) { if (adapter != null) adapter.update(newList); }
}