package com.example.fragmentsassignment;

import android.os.Bundle;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

/** الواجهة الرئيسية: TabLayout + ViewPager2. */
public class ExploreFragment extends Fragment {

    private static final int[] TITLES = {
            R.string.all_events, R.string.party, R.string.tech_event, R.string.marathon
    };

    private ViewPager2 viewPager;

    public ExploreFragment() {
        super(R.layout.fragment_explore);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        TabLayout tabLayout = view.findViewById(R.id.tabLayout);
        viewPager = view.findViewById(R.id.viewPager);

        viewPager.setAdapter(new FragmentStateAdapter(this) {
            @NonNull
            @Override
            public Fragment createFragment(int position) {
                String title = getString(TITLES[position]);
                return PageFragment.newInstance(position == 0 ? title + " Fragment" : title);
            }

            @Override
            public int getItemCount() {
                return TITLES.length;
            }
        });

        new TabLayoutMediator(tabLayout, viewPager,
                (tab, position) -> tab.setText(TITLES[position])).attach();
    }

    /** إذا كنا على تاب غير الأول بيرجع للأول وبيرجع true. */
    public boolean goToFirstTab() {
        if (viewPager != null && viewPager.getCurrentItem() != 0) {
            viewPager.setCurrentItem(0);
            return true;
        }
        return false;
    }

    @Override
    public void onDestroyView() {
        viewPager = null;
        super.onDestroyView();
    }
}
