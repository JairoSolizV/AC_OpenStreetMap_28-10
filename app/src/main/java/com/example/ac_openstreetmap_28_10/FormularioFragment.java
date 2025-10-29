package com.example.ac_openstreetmap_28_10;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

public class FormularioFragment extends Fragment {

    private TextInputEditText editTextTitulo;
    private TextInputEditText editTextDescripcion;
    private MaterialButton buttonGuardar;
    private android.widget.TextView textViewCoordenadas;

    private double latitudSeleccionada;
    private double longitudSeleccionada;
    private boolean coordenadasSeleccionadas = false;

    public interface OnMarkerSavedListener {
        void onMarkerSaved(MarkerInfo markerInfo);
    }

    private OnMarkerSavedListener listener;

    public void setOnMarkerSavedListener(OnMarkerSavedListener listener) {
        this.listener = listener;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_formulario, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        editTextTitulo = view.findViewById(R.id.editTextTitulo);
        editTextDescripcion = view.findViewById(R.id.editTextDescripcion);
        buttonGuardar = view.findViewById(R.id.buttonGuardar);
        textViewCoordenadas = view.findViewById(R.id.textViewCoordenadas);

        buttonGuardar.setOnClickListener(v -> guardarMarcador());
    }

    public void actualizarCoordenadas(double latitud, double longitud) {
        this.latitudSeleccionada = latitud;
        this.longitudSeleccionada = longitud;
        this.coordenadasSeleccionadas = true;

        if (textViewCoordenadas != null) {
            textViewCoordenadas.setText(String.format("Coordenadas: %.6f, %.6f", latitud, longitud));
        }

        if (buttonGuardar != null) {
            buttonGuardar.setEnabled(true);
        }
    }

    public void limpiarFormulario() {
        if (editTextTitulo != null) {
            editTextTitulo.setText("");
        }
        if (editTextDescripcion != null) {
            editTextDescripcion.setText("");
        }
        if (textViewCoordenadas != null) {
            textViewCoordenadas.setText("Coordenadas: No seleccionadas");
        }
        if (buttonGuardar != null) {
            buttonGuardar.setEnabled(false);
        }
        coordenadasSeleccionadas = false;
    }

    private void guardarMarcador() {
        if (!coordenadasSeleccionadas) {
            Toast.makeText(getContext(), "Por favor selecciona una ubicación en el mapa", Toast.LENGTH_SHORT).show();
            return;
        }

        String titulo = editTextTitulo.getText().toString().trim();
        String descripcion = editTextDescripcion.getText().toString().trim();

        if (titulo.isEmpty()) {
            Toast.makeText(getContext(), "Por favor ingresa un título", Toast.LENGTH_SHORT).show();
            return;
        }

        if (descripcion.isEmpty()) {
            Toast.makeText(getContext(), "Por favor ingresa una descripción", Toast.LENGTH_SHORT).show();
            return;
        }

        MarkerInfo markerInfo = new MarkerInfo(titulo, descripcion, latitudSeleccionada, longitudSeleccionada);

        if (listener != null) {
            listener.onMarkerSaved(markerInfo);
            limpiarFormulario();
            Toast.makeText(getContext(), "Marcador guardado exitosamente", Toast.LENGTH_SHORT).show();
        }
    }
}

