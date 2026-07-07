package com.androidstudio.mediremind;

import static android.app.ProgressDialog.show;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.app.Notification;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.preference.PreferenceManager;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.widget.FrameLayout;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.androidstudio.mediremind.Fragment.Add_Medicine_Fragment;
import com.androidstudio.mediremind.Fragment.HistoryFragment;
import com.androidstudio.mediremind.Fragment.HomeFragment;
import com.androidstudio.mediremind.Fragment.SettingsFragment;
import com.androidstudio.mediremind.GoogleMaps.Medical_LocationActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class HomeActivity extends AppCompatActivity implements BottomNavigationView.OnNavigationItemSelectedListener
{
 SharedPreferences preferences;
 SharedPreferences.Editor editor;
 boolean doubleTap=false;
    FrameLayout homeFrameLayout;
    BottomNavigationView homeBottomNevigationView;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        setTitle("MediRemind");

        homeFrameLayout = findViewById(R.id.homeFrameLayout);
        homeBottomNevigationView =findViewById(R.id.homeBottomNeviagationView);
        homeBottomNevigationView.setOnNavigationItemSelectedListener(this);
        homeBottomNevigationView.setSelectedItemId(R.id.menuBottomMenuHome);

        preferences= PreferenceManager.getDefaultSharedPreferences(HomeActivity.this);
        editor=preferences.edit();
        boolean isFirstTime =preferences.getBoolean("isFirstTime",true);
        if(isFirstTime)
        {
            welcome();
        }
    }
// if i want to show menu on actionbar it is necessary to write inflater
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater=getMenuInflater();
        inflater.inflate(R.menu.home_menu,menu);
        return true;
    }
// top menu ka code

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if(item.getItemId()==R.id.menuHomeMyProfile)
        {
            Intent i=new Intent(HomeActivity.this, MyProfileActivity.class);
            startActivity(i);
        } else if (item.getItemId()==R.id.menuHomeMLocation)
        {
         Intent i=new Intent(HomeActivity.this, Medical_LocationActivity.class);
         startActivity(i);
        } else if (item.getItemId()==R.id.menuHomeNotifications)
        {
        Intent i=new Intent(HomeActivity.this, NotificationActivity.class);
        startActivity(i);

        } else if (item.getItemId()==R.id.menuHomeSettings)
        {
          Intent i=new Intent(HomeActivity.this, SettingsActivity.class);
          startActivity(i);

        } else if (item.getItemId()==R.id.menuHomeLogout)
        {
         logout();
        }
        return true;
    }
    private void logout()
    {
        AlertDialog.Builder ad=new AlertDialog.Builder(HomeActivity.this);
        ad.setTitle("Logout");
        ad.setMessage("Are you Sure You Want to Logout?");
        ad.setNegativeButton("LogOut", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                Intent i=new Intent(HomeActivity.this,LoginActivity.class);
                editor.putBoolean("isLogin", false).commit();
                startActivity(i);
                finishAffinity();
            }
        });
        ad.setPositiveButton("Cancel", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.cancel();
            }
        }).show().create();
    }

    @Override
    public void onBackPressed()
    {
       if(doubleTap)
       {
           finishAffinity();
       }
       else
       {
           Toast.makeText(HomeActivity.this,"Press Again to Exit. ",Toast.LENGTH_SHORT).show();
           doubleTap=true;
           Handler h=new Handler();
           h.postDelayed(new Runnable()
           {
               @Override
               public void run()
               {
                   doubleTap=false;
               }
           },2000);
       }
    }

    private void welcome()
    {
     AlertDialog.Builder ad=new AlertDialog.Builder(HomeActivity.this);
     ad.setTitle("MediRemind\uD83D\uDC8A");
     ad.setMessage("Welcome to MediRemind\uD83D\uDC8A");
     ad.setPositiveButton("Thanks☺\uFE0F!", new DialogInterface.OnClickListener() {
         @Override
         public void onClick(DialogInterface dialog, int which)
         {
             dialog.cancel();
         }
     }).show().create();
     editor.putBoolean("isFirstTime",false).commit();
    }

// bottom menu ka code
    HomeFragment homeFragment=new HomeFragment();
    Add_Medicine_Fragment addMedicineFragment=new Add_Medicine_Fragment();
    HistoryFragment historyFragment=new HistoryFragment();
    SettingsFragment settingsFragment=new SettingsFragment();

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item)
    {
        if (item.getItemId() == R.id.menuBottomMenuHome) {
            getSupportFragmentManager().beginTransaction().replace(R.id.homeFrameLayout, homeFragment).commit();
        }
        else if (item.getItemId() == R.id.menuBottomMenuAddMedicine)
        {
            getSupportFragmentManager().beginTransaction().replace(R.id.homeFrameLayout, addMedicineFragment).commit();
        }
        else if (item.getItemId() == R.id.menuBottomMenuHistory)
        {
            getSupportFragmentManager().beginTransaction().replace(R.id.homeFrameLayout, historyFragment).commit();
        }
        else if (item.getItemId() == R.id.menuBottomMenuSetting)
        {
            getSupportFragmentManager().beginTransaction().replace(R.id.homeFrameLayout, settingsFragment).commit();
        }
        return true;
    }

}

//if we want to show then true and if we don't want to show then false.