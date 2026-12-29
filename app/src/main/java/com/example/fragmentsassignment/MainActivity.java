package com.example.fragmentsassignment;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationView;

public class MainActivity extends AppCompatActivity {

    private static final String KEY_CURRENT = "current";

    private DrawerLayout drawerLayout;
    private BottomNavigationView bottomNav;
    private NavigationView navView;
    private int currentId = R.id.nav_explore;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        drawerLayout = findViewById(R.id.drawerLayout);
        bottomNav = findViewById(R.id.bottomNav);
        navView = findViewById(R.id.navView);
        MaterialToolbar toolbar = findViewById(R.id.toolbar);

        toolbar.setNavigationOnClickListener(v -> drawerLayout.openDrawer(GravityCompat.START));

        if (savedInstanceState == null) {
            showFragment(currentId);
        } else {
            // الـ FragmentManager بيسترجع الـ Fragment لحاله
            currentId = savedInstanceState.getInt(KEY_CURRENT, R.id.nav_explore);
        }
        syncMenus(currentId);

        bottomNav.setOnItemSelectedListener(item -> {
            open(item.getItemId());
            return true;
        });

        navView.setNavigationItemSelectedListener(item -> {
            drawerLayout.closeDrawer(GravityCompat.START);
            if (item.getItemId() == R.id.nav_sign_out) {
                finish();
                return false;
            }
            open(item.getItemId());
            return true;
        });

        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                handleBack();
            }
        });
    }

    private void open(int id) {
        if (id != currentId) {
            currentId = id;
            showFragment(id);
        }
        syncMenus(id);
    }

    private void showFragment(int id) {
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragmentContainer, createFragment(id))
                .commit();
    }

    private Fragment createFragment(int id) {
        if (id == R.id.nav_explore) {
            return new ExploreFragment();
        }
        MenuItem item = bottomNav.getMenu().findItem(id);
        if (item == null) {
            item = navView.getMenu().findItem(id);
        }
        return PageFragment.newInstance(item.getTitle() + " Fragment");
    }

    /** الربط بين الـ BottomNavigation والـ NavigationDrawer. */
    private void syncMenus(int id) {
        Menu bottom = bottomNav.getMenu();
        MenuItem bottomItem = bottom.findItem(id);
        if (bottomItem != null) {
            bottom.setGroupCheckable(0, true, true);
            bottomItem.setChecked(true);
        } else {
            // الصفحة من القائمة الجانبية فقط: ما بنظلل إشي تحت
            bottom.setGroupCheckable(0, true, false);
            for (int i = 0; i < bottom.size(); i++) {
                bottom.getItem(i).setChecked(false);
            }
            bottom.setGroupCheckable(0, true, true);
        }

        MenuItem drawerItem = navView.getMenu().findItem(id);
        if (drawerItem != null) {
            navView.setCheckedItem(drawerItem);
        } else {
            Menu drawer = navView.getMenu();
            for (int i = 0; i < drawer.size(); i++) {
                drawer.getItem(i).setChecked(false);
            }
        }
    }

    /**
     * 1) القائمة مفتوحة: سكرها.
     * 2) صفحة غير الرئيسية: ارجع للرئيسية.
     * 3) تاب غير الأول: ارجع لأول تاب.
     * 4) غير هيك: اطلع من التطبيق.
     */
    private void handleBack() {
        if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
            drawerLayout.closeDrawer(GravityCompat.START);
            return;
        }
        if (currentId != R.id.nav_explore) {
            open(R.id.nav_explore);
            return;
        }
        Fragment fragment = getSupportFragmentManager().findFragmentById(R.id.fragmentContainer);
        if (fragment instanceof ExploreFragment && ((ExploreFragment) fragment).goToFirstTab()) {
            return;
        }
        finish();
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt(KEY_CURRENT, currentId);
    }
}
