package com.androidstudio.task11;

import static com.androidstudio.task11.R.id.homeFramelayout;
import static com.androidstudio.task11.R.id.menuNotificationHomeTop;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.widget.FrameLayout;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.androidstudio.task11.Fragments.HomeFragment;
import com.androidstudio.task11.Fragments.NotificationFragment;
import com.androidstudio.task11.Fragments.ProfileFragment;
import com.androidstudio.task11.Fragments.SettingsFragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class HomeActivity extends AppCompatActivity implements BottomNavigationView.OnNavigationItemSelectedListener
{
    FrameLayout homeFramelayout;
    BottomNavigationView homeBottomNavigationView;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);



        homeFramelayout = findViewById(R.id.homeFramelayout);
        homeBottomNavigationView = findViewById(R.id.homeBottomNavigationView);
        homeBottomNavigationView.setOnNavigationItemSelectedListener(this);
        homeBottomNavigationView.setSelectedItemId(R.id.menuHomeBottom);

    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater=getMenuInflater();
        inflater.inflate(R.menu.action_bar_menu,menu);
        return true;
    }
    NotificationFragment notificationFragment=new NotificationFragment();

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if(item.getItemId()==R.id.menuNotificationHomeTop)
        {
            getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.homeFramelayout,notificationFragment)
                    .commit();
            getSupportActionBar().setTitle("Notifications");

            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    HomeFragment homeFragment=new HomeFragment();
    ProfileFragment profileFragment=new ProfileFragment();
    SettingsFragment settingsFragment=new SettingsFragment();
    @Override
    public boolean onNavigationItemSelected(MenuItem item)
    {
        if(item.getItemId()==R.id.menuHomeBottom)
        {
            getSupportActionBar().setTitle("Special Task");
            getSupportFragmentManager().beginTransaction().replace(R.id.homeFramelayout, homeFragment).commit();
        } else if (item.getItemId()==R.id.menuProfileBottom)
        {
         getSupportFragmentManager().beginTransaction().replace(R.id.homeFramelayout, profileFragment).commit();
        } else if (R.id.menuSettingsBottom == item.getItemId())
        {
         getSupportFragmentManager().beginTransaction().replace(R.id.homeFramelayout, settingsFragment).commit();
        }
        return true;
    }

}