package com.androidstudio.mediremind.GoogleMaps;

import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.FragmentActivity;

import android.Manifest;
import android.content.pm.PackageManager;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;

import com.androidstudio.mediremind.R;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;
import com.androidstudio.mediremind.databinding.ActivityMedicalLocationBinding;

import java.io.IOException;
import java.util.List;

public class Medical_LocationActivity extends FragmentActivity implements OnMapReadyCallback {

    private GoogleMap mMap;
    private ActivityMedicalLocationBinding binding;
    public LocationManager locationManager;
    double latitude,longitude;
    String address;
    public final int REQUEST_LOCATION_SERVICECODE = 100;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        binding = ActivityMedicalLocationBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());


         Button btnNormal,btnSatellite,btnTerrain,btnHybrid,btnNone;

         btnNormal=findViewById(R.id.btnNormal);
         btnSatellite=findViewById(R.id.btnSatellite);
         btnTerrain=findViewById(R.id.btnTerrain);
         btnHybrid=findViewById(R.id.btnHybrid);
         btnNone=findViewById(R.id.btnNone);

View.OnClickListener listener=new View.OnClickListener() {
    @Override
    public void onClick(View v) {
        if(v.getId()==R.id.btnNormal)
        {
            mMap.setMapType(GoogleMap.MAP_TYPE_NORMAL);
        } else if (v.getId()==R.id.btnSatellite)
        {
         mMap.setMapType(GoogleMap.MAP_TYPE_SATELLITE);
        }
        else if(v.getId()==R.id.btnTerrain)
        {
            mMap.setMapType(GoogleMap.MAP_TYPE_TERRAIN);
        } else if (v.getId()==R.id.btnHybrid)
        {
        mMap.setMapType(GoogleMap.MAP_TYPE_HYBRID);
        } else if (v.getId()==R.id.btnNone)
        {
        mMap.setMapType(GoogleMap.MAP_TYPE_NONE);
        }
    }
};
        btnNormal.setOnClickListener(listener);
        btnSatellite.setOnClickListener(listener);
        btnTerrain.setOnClickListener(listener);
        btnHybrid.setOnClickListener(listener);
        btnNone.setOnClickListener(listener);

        // Obtain the SupportMapFragment and get notified when the map is ready to be used.
        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.map);
        mapFragment.getMapAsync(this);


        locationManager =(LocationManager)getSystemService(LOCATION_SERVICE);

        //check the permission granted or not
        // ActivityCompat check or request the permission

        if (ActivityCompat.checkSelfPermission(Medical_LocationActivity.this,
                Manifest.permission. ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED)
        {
            ActivityCompat.requestPermissions(Medical_LocationActivity.this,
                    new String[]{Manifest.permission.ACCESS_FINE_LOCATION },100);
        }
    else if(ActivityCompat.checkSelfPermission(Medical_LocationActivity.this,
                Manifest.permission. ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED)
        {
            ActivityCompat.requestPermissions(Medical_LocationActivity.this,
                    new String[]{Manifest.permission.ACCESS_COARSE_LOCATION},100);
        }

        if(locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER))
        {
            locationManager.requestLocationUpdates(LocationManager.GPS_PROVIDER,
                    12000,
                    12,
                    new LocationListener() {
                        @Override
                        public void onLocationChanged(@NonNull Location location)
                        {
                            latitude=location.getLatitude();
                            longitude=location.getLongitude();

                            //GeoCoder = convert latitude and longitude into address and vice versa
                            Geocoder geocoder=new Geocoder(Medical_LocationActivity.this);
                            try {
                                List<Address> addressList =geocoder.getFromLocation(latitude,longitude,1);
                                address = addressList.get(0).getAddressLine(0)
                                        +", "+addressList.get(0).getLocality()
                                        +", "+addressList.get(0).getCountryName();
                                LatLng myCurrentLocation =new LatLng(latitude,longitude);
                                mMap.addMarker(new MarkerOptions().position(myCurrentLocation).title(address));
                                mMap.animateCamera(CameraUpdateFactory.newLatLngZoom(myCurrentLocation,16),
                                        5000,
                                        null);

                            }catch (IOException e)
                            {
                                throw new RuntimeException(e);
                            }
                        }
                    });
        }
        else if(locationManager.isProviderEnabled(LocationManager.NETWORK_PROVIDER))
        {
            locationManager.requestLocationUpdates(LocationManager.NETWORK_PROVIDER,
                    12000,
                    12,
                    new LocationListener() {
                        @Override
                        public void onLocationChanged(@NonNull Location location)
                        {
                            latitude=location.getLatitude();
                            longitude=location.getLongitude();
                            Geocoder geocoder=new Geocoder(Medical_LocationActivity.this);
                            try {
                                List<Address> addressList=geocoder.getFromLocation(latitude,longitude,1);
                                address=addressList.get(0).getAddressLine(0)+", "+addressList.get(0).getLocality()+addressList.get(0).getCountryName();

                                LatLng myCurrentLocation =new LatLng(latitude,longitude);

                                mMap.addMarker(new MarkerOptions().position(myCurrentLocation).title(address));
                                mMap.animateCamera(CameraUpdateFactory.newLatLngZoom(myCurrentLocation,
                                        16),
                                        5000,
                                        null);

                            }catch (IOException e)
                            {
                                throw new RuntimeException(e);
                            }
                        }
                    });
        }

    }

    @Override
    public void onMapReady(GoogleMap googleMap) {
        mMap = googleMap;
}
}

/**
     * Manipulates the map once available.
     * This callback is triggered when the map is ready to be used.
     * This is where we can add markers or lines, add listeners or move the camera. In this case,
     * we just add a marker near Sydney, Australia.
     * If Google Play services is not installed on the device, the user will be prompted to install
     * it inside the SupportMapFragment. This method will only be triggered once the user has
     * installed Google Play services and returned to the app.
     */
   /*  @Override
    public void onMapReady(GoogleMap googleMap) {
        mMap = googleMap;

        // Add a marker in Sydney and move the camera
        LatLng MyLocation = new LatLng(20.485651964944324, 78.9851517276729);
        mMap.addMarker(new MarkerOptions().position(MyLocation).title("Marker in MyLocation"));
        //mMap.moveCamera(CameraUpdateFactory.newLatLng(MyLocation));
        mMap.animateCamera(CameraUpdateFactory.newLatLngZoom(MyLocation,20),8000,null);

        mMap.addCircle(new CircleOptions()
                .center(MyLocation)
                .fillColor(Color.parseColor("#66257340"))
                .strokeColor(Color.parseColor("#257340"))
                .radius(50));

        LatLng hinganghat=new LatLng(20.55161320967781, 78.84171416448581);
        mMap.addMarker(new MarkerOptions().position(hinganghat).title("marker in hinganghat"));
        mMap.addPolyline(new PolylineOptions()
                .add(MyLocation,hinganghat).color(Color.RED).width(5));

        mMap.addCircle(new CircleOptions()
                .center(hinganghat)
                .fillColor(Color.parseColor("#66257340"))
                .strokeColor(Color.parseColor("#257340"))
                .radius(50));

    }*/
