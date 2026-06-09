package com.example.lab8_ainaa;


import android.location.Address;
import android.location.Geocoder;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.fragment.app.FragmentActivity;

import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;

import java.io.IOException;
import java.util.List;
import java.util.Locale;

public class MapsActivity extends FragmentActivity implements OnMapReadyCallback {

    private GoogleMap mMap;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_maps);

        SupportMapFragment mapFragment =
                (SupportMapFragment) getSupportFragmentManager()
                        .findFragmentById(R.id.map);

        if (mapFragment != null) {
            mapFragment.getMapAsync(this);
        }
    }

    @Override
    public void onMapReady(GoogleMap googleMap) {
        mMap = googleMap;

        mMap.setMapType(GoogleMap.MAP_TYPE_HYBRID);

        LatLng sydney = new LatLng(-34, 151);
        LatLng tamWorth = new LatLng(-31.083332, 150.916672);
        LatLng newCastle = new LatLng(-32.916668, 151.750000);
        LatLng brisbane = new LatLng(-27.470125, 153.021072);

        mMap.addMarker(new MarkerOptions().position(sydney).title("Sydney"));
        mMap.addMarker(new MarkerOptions().position(tamWorth).title("Tamworth"));
        mMap.addMarker(new MarkerOptions().position(newCastle).title("Newcastle"));
        mMap.addMarker(new MarkerOptions().position(brisbane).title("Brisbane"));

        mMap.animateCamera(CameraUpdateFactory.newLatLngZoom(sydney, 6f));
    }

    // 🔥 FIXED SEARCH FUNCTION
    public void onMapSearch(View view) {

        EditText locationSearch = findViewById(R.id.editText);
        String location = locationSearch.getText().toString().trim();

        if (location.isEmpty()) {
            Toast.makeText(this, "Enter location first", Toast.LENGTH_SHORT).show();
            return;
        }

        // 🧠 TEMP TEST (to confirm button works)
        if (location.equalsIgnoreCase("test")) {
            LatLng test = new LatLng(3.0738, 101.5183); // Shah Alam
            mMap.clear();
            mMap.addMarker(new MarkerOptions().position(test).title("Test Location"));
            mMap.animateCamera(CameraUpdateFactory.newLatLngZoom(test, 15f));
            return;
        }

        try {
            Geocoder geocoder = new Geocoder(this, Locale.getDefault());
            List<Address> addressList = geocoder.getFromLocationName(location, 1);

            if (addressList == null || addressList.isEmpty()) {
                Toast.makeText(this, "Location not found (try: test)", Toast.LENGTH_SHORT).show();
                return;
            }

            Address address = addressList.get(0);
            LatLng latLng = new LatLng(address.getLatitude(), address.getLongitude());

            mMap.clear();
            mMap.addMarker(new MarkerOptions().position(latLng).title(location));
            mMap.animateCamera(CameraUpdateFactory.newLatLngZoom(latLng, 15f));

        } catch (Exception e) {
            Toast.makeText(this, "Search failed. Try again.", Toast.LENGTH_SHORT).show();
            e.printStackTrace();
        }
    }
}