package com.example.googlemaps;

import android.graphics.Color;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.gms.maps.CameraUpdate;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.PolylineOptions;

public class MainActivity extends AppCompatActivity implements OnMapReadyCallback {
GoogleMap mapa;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        SupportMapFragment mapFragment =
                (SupportMapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.map);
        mapFragment.getMapAsync(this);

    }
    @Override
    public void onMapReady(GoogleMap googleMap) {
        mapa = googleMap;
        //configurar el mapa
        mapa.setMapType(GoogleMap.MAP_TYPE_SATELLITE);
        mapa.getUiSettings().setZoomControlsEnabled(true);
        CameraUpdate camUpd1 =
        CameraUpdateFactory.newLatLngZoom(new LatLng(-1.0122469310645996, -79.46842067623423), 17);
        mapa.moveCamera(camUpd1);

        LatLng madrid = new LatLng(-1.0126356268818064, -79.46914396044542);

        CameraPosition camPos = new CameraPosition.Builder()
                .target(madrid)
                .zoom(27)
                .bearing(180)      //noreste arriba
                .tilt(10)         //punto de vista de la cámara 70 grados
                .build();

        CameraUpdate camUpd3 =
                CameraUpdateFactory.newCameraPosition(camPos);

        mapa.animateCamera(camUpd3);

        PolylineOptions lineas = new PolylineOptions()
.add(new LatLng(-1.0119437249706589, -79.47144529581945))
.add(new LatLng(-1.0123352663810952, -79.46723422758548))
.add(new LatLng(-1.0134991631663042, -79.46733615153025))
.add(new LatLng(-1.0132417113788563, -79.47118780375901))
.add(new LatLng(-1.0119437249706589, -79.47144529581945));

lineas.width(8);
lineas.color(Color.RED);

mapa.addPolyline(lineas);

        LatLng punto = new LatLng(-1.0126356268818064, -79.46914396044542);
        mapa.addMarker(new MarkerOptions().position(punto)
                .title("UTEQ"));


    }

}