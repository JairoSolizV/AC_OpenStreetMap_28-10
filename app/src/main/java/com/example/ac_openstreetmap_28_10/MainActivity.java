package com.example.ac_openstreetmap_28_10;

import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

public class MainActivity extends AppCompatActivity implements 
        FormularioFragment.OnMarkerSavedListener,
        MapFragment.OnMapClickListener {

    private static final int PERMISSION_REQUEST_CODE = 1;
    private FormularioFragment formularioFragment;
    private MapFragment mapFragment;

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

        solicitarPermisos();

        inicializarFragmentos();
    }

    private void solicitarPermisos() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED ||
            ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION)
                != PackageManager.PERMISSION_GRANTED ||
            ContextCompat.checkSelfPermission(this, Manifest.permission.INTERNET)
                != PackageManager.PERMISSION_GRANTED) {
            
            ActivityCompat.requestPermissions(this,
                    new String[]{
                            Manifest.permission.ACCESS_FINE_LOCATION,
                            Manifest.permission.ACCESS_COARSE_LOCATION,
                            Manifest.permission.INTERNET
                    },
                    PERMISSION_REQUEST_CODE);
        }
    }

    private void inicializarFragmentos() {
        FragmentManager fragmentManager = getSupportFragmentManager();
        FragmentTransaction transaction = fragmentManager.beginTransaction();

        formularioFragment = new FormularioFragment();
        mapFragment = new MapFragment();

        formularioFragment.setOnMarkerSavedListener(this);
        mapFragment.setOnMapClickListener(this);

        transaction.replace(R.id.fragmentFormulario, formularioFragment);
        transaction.replace(R.id.fragmentMapa, mapFragment);
        transaction.commit();
    }

    @Override
    public void onMapClick(double latitud, double longitud) {
        if (formularioFragment != null) {
            formularioFragment.actualizarCoordenadas(latitud, longitud);
        }
    }

    @Override
    public void onMarkerSaved(MarkerInfo markerInfo) {
        if (mapFragment != null) {
            mapFragment.agregarMarcador(markerInfo);
        }
    }
}