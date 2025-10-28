package com.example.testmapsbasico;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;

public class MainActivity extends AppCompatActivity implements OnMapReadyCallback {

    private GoogleMap myMap;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.map);
        mapFragment.getMapAsync(this);

    }
    @Override
    public void onMapReady(GoogleMap googleMap) {
        myMap = googleMap;
        LatLng santaCruz = new LatLng(-17.76304576188566, -63.198621553822264);
        myMap.moveCamera(CameraUpdateFactory.newLatLngZoom(santaCruz, 15));
        myMap.addMarker(new MarkerOptions().position(santaCruz).title("Abuelos"));


        LatLng bisabuelos= new LatLng(-17.793967091522163, -63.179238236849514);
        myMap.moveCamera(CameraUpdateFactory.newLatLngZoom(bisabuelos, 15));
        myMap.addMarker(new MarkerOptions().position(bisabuelos).title("Bisabuelos"));

        LatLng padres = new LatLng(-17.781948768384282, -63.159488775445986);
        myMap.moveCamera(CameraUpdateFactory.newLatLngZoom(padres, 15));
        myMap.addMarker(new MarkerOptions().position(padres).title("Padres"));

        LatLng tios = new LatLng(-17.751422, -63.177037);
        myMap.moveCamera(CameraUpdateFactory.newLatLngZoom(tios, 15));
        myMap.addMarker(new MarkerOptions().position(tios).title("Tios"));

        LatLng primos = new LatLng(-17.809173, -63.198597);
        myMap.moveCamera(CameraUpdateFactory.newLatLngZoom(primos, 15));
        myMap.addMarker(new MarkerOptions().position(primos).title("Primos"));

    }
    @Override
    public void onPointerCaptureChanged(boolean hasCapture) {
        super.onPointerCaptureChanged(hasCapture);
    }
}