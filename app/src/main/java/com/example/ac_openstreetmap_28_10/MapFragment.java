package com.example.ac_openstreetmap_28_10;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import org.osmdroid.api.IMapController;
import org.osmdroid.config.Configuration;
import org.osmdroid.tileprovider.tilesource.TileSourceFactory;
import org.osmdroid.util.GeoPoint;
import org.osmdroid.views.MapView;
import org.osmdroid.views.overlay.Marker;

import java.util.ArrayList;
import java.util.List;

public class MapFragment extends Fragment {

    private MapView mapView;
    private IMapController mapController;
    private List<MarkerInfo> marcadoresGuardados;
    private List<Marker> markersOnMap;

    public interface OnMapClickListener {
        void onMapClick(double latitud, double longitud);
    }

    private OnMapClickListener listener;

    public void setOnMapClickListener(OnMapClickListener listener) {
        this.listener = listener;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Context ctx = requireContext();
        Configuration.getInstance().load(ctx, ctx.getSharedPreferences("osmdroid_prefs", Context.MODE_PRIVATE));
        marcadoresGuardados = new ArrayList<>();
        markersOnMap = new ArrayList<>();
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_mapa, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        mapView = view.findViewById(R.id.mapView);
        mapView.setTileSource(TileSourceFactory.MAPNIK);
        mapView.setMultiTouchControls(true);

        mapController = mapView.getController();
        mapController.setZoom(15.0);

        GeoPoint startPoint = new GeoPoint(19.4326, -99.1332);
        mapController.setCenter(startPoint);

        mapView.getOverlays().add(0, new org.osmdroid.views.overlay.Overlay() {
            @Override
            public boolean onSingleTapConfirmed(android.view.MotionEvent e, MapView mapView) {
                GeoPoint geoPoint = (GeoPoint) mapView.getProjection().fromPixels(
                        (int) e.getX(),
                        (int) e.getY()
                );
                
                if (geoPoint != null && listener != null) {
                    listener.onMapClick(geoPoint.getLatitude(), geoPoint.getLongitude());
                }
                return false;
            }
        });
    }

    public void agregarMarcador(MarkerInfo markerInfo) {
        if (mapView == null) return;

        marcadoresGuardados.add(markerInfo);
        
        GeoPoint geoPoint = new GeoPoint(markerInfo.getLatitud(), markerInfo.getLongitud());
        Marker marker = new Marker(mapView);
        marker.setPosition(geoPoint);
        marker.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM);
        marker.setTitle(markerInfo.getTitulo());
        marker.setSnippet(markerInfo.getDescripcion());
        
        marker.setOnMarkerClickListener((marker1, mapView1) -> {
            mostrarInfoMarcador(markerInfo);
            marker1.showInfoWindow();
            return true;
        });

        mapView.getOverlays().add(marker);
        markersOnMap.add(marker);
        mapView.invalidate();
    }

    private void mostrarInfoMarcador(MarkerInfo markerInfo) {
        String mensaje = String.format(
            "Título: %s\nDescripción: %s\nCoordenadas: %.6f, %.6f",
            markerInfo.getTitulo(),
            markerInfo.getDescripcion(),
            markerInfo.getLatitud(),
            markerInfo.getLongitud()
        );
        
        Toast.makeText(getContext(), mensaje, Toast.LENGTH_LONG).show();
    }

    @Override
    public void onResume() {
        super.onResume();
        if (mapView != null) {
            mapView.onResume();
        }
    }

    @Override
    public void onPause() {
        super.onPause();
        if (mapView != null) {
            mapView.onPause();
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (mapView != null) {
            mapView.onDetach();
        }
    }
}

