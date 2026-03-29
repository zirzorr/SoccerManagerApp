package com.example.soccermanager;

import android.os.Bundle;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.example.soccermanager.data.DataProvider;
import com.example.soccermanager.model.*;
import com.example.soccermanager.repository.*;
import com.example.soccermanager.ui.EntityFragment;
import java.util.*;

public class MainActivity extends AppCompatActivity {
    // 1. Repositories (The data boxes)
    private TeamRepository teamRepo = new TeamRepository();
    private PlayerRepository playerRepo = new PlayerRepository();
    private MatchRepository matchRepo = new MatchRepository();

    // 2. Specific Fragment variables (Fixes the CAP#1 error)
    private EntityFragment<Team> teamFrag;
    private EntityFragment<Player> playerFrag;
    private EntityFragment<Match> matchFrag;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 3. Fill the Repositories with data from PDF
        DataProvider.createSampleTeams().forEach(teamRepo::add);
        DataProvider.createSamplePlayers().forEach(playerRepo::add);
        DataProvider.createSampleMatches().forEach(matchRepo::add);

        // 4. Initialize fragments with specific types
        teamFrag = new EntityFragment<>(teamRepo.getAll());
        playerFrag = new EntityFragment<>(playerRepo.getAll());
        matchFrag = new EntityFragment<>(matchRepo.getAll());

        // 5. Setup Tabs and ViewPager
        ViewPager2 viewPager = findViewById(R.id.viewPager);
        TabLayout tabLayout = findViewById(R.id.tabLayout);

        viewPager.setAdapter(new FragmentStateAdapter(this) {
            @Override public int getItemCount() { return 3; }
            @NonNull @Override public Fragment createFragment(int position) {
                if (position == 0) return teamFrag;
                if (position == 1) return playerFrag;
                return matchFrag;
            }
        });

        new TabLayoutMediator(tabLayout, viewPager, (tab, position) -> {
            String[] titles = {"Teams", "Players", "Matches"};
            tab.setText(titles[position]);
        }).attach();

        // 6. SORT Button Logic (Requirement: Lambda Comparator)
        Button btnSort = findViewById(R.id.btnSort);
        btnSort.setOnClickListener(v -> {
            int currentTab = viewPager.getCurrentItem();
            if (currentTab == 0) {
                List<Team> list = teamRepo.getAll();
                list.sort((a, b) -> a.getName().compareTo(b.getName()));
                teamFrag.update(list); // No more error here!
            } else if (currentTab == 1) {
                List<Player> list = playerRepo.getAll();
                list.sort((a, b) -> a.getName().compareTo(b.getName()));
                playerFrag.update(list);
            }
        });

        // 7. SEARCH Logic (Requirement: Lambda filter with Streams)
        SearchView searchView = findViewById(R.id.searchView);
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextChange(String newText) {
                String query = newText.toLowerCase();
                int currentTab = viewPager.getCurrentItem();

                if (currentTab == 0) {
                    teamFrag.update(teamRepo.filter(t -> t.getName().toLowerCase().contains(query)));
                } else if (currentTab == 1) {
                    playerFrag.update(playerRepo.filter(p -> p.getName().toLowerCase().contains(query)));
                } else if (currentTab == 2) {
                    matchFrag.update(matchRepo.filter(m -> m.getName().toLowerCase().contains(query)));
                }
                return true;
            }
            @Override public boolean onQueryTextSubmit(String s) { return false; }
        });
    }
}