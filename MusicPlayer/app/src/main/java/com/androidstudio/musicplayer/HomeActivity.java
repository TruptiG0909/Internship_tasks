package com.androidstudio.musicplayer;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.MediaController;
import android.widget.VideoView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.androidstudio.musicplayer.Fragment.HomeFragment;
import com.androidstudio.musicplayer.Fragment.PlaylistFragment;
import com.androidstudio.musicplayer.Fragment.SongVideoFragment;
import com.denzcoskun.imageslider.ImageSlider;
import com.denzcoskun.imageslider.constants.ScaleTypes;
import com.denzcoskun.imageslider.models.SlideModel;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.ArrayList;

public class HomeActivity extends AppCompatActivity implements BottomNavigationView.OnNavigationItemSelectedListener
{

    FrameLayout homeFrameLayout;
    BottomNavigationView homeBottomNeviagationView;

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        homeFrameLayout = findViewById(R.id.homeFrameLayout);
        homeBottomNeviagationView =findViewById(R.id.homeBottomNeviagationView);
        homeBottomNeviagationView.setOnNavigationItemSelectedListener(this);
        homeBottomNeviagationView.setSelectedItemId(R.id.menuBottomMenuHome);
    }

    HomeFragment homeFragment = new HomeFragment();
    PlaylistFragment playlistFragment=new PlaylistFragment();

        @Override
        public boolean onNavigationItemSelected (@NonNull MenuItem item)
        {
            if (item.getItemId() == R.id.menuBottomMenuHome)
            {
                getSupportFragmentManager().beginTransaction().replace(R.id.homeFrameLayout, homeFragment).commit();
            } else if (item.getItemId()==R.id.menuBottomMenuHome)
            {
                getSupportFragmentManager().beginTransaction().replace(R.id.homeFrameLayout, playlistFragment).commit();
            }
            return true;
        }
}