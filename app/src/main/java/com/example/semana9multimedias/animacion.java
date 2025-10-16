package com.example.semana9multimedias;

import android.os.Bundle;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class animacion extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_animacion);

        // Ajuste de bordes del sistema (automático de Android)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // 🔹 Vincular la imagen desde el XML
        ImageView imageView = findViewById(R.id.imageViewAnim);

        // 🔹 Crear una animación de movimiento (sin XML)
        TranslateAnimation mover = new TranslateAnimation(
                0, 500,  // movimiento horizontal (de 0 a 500 píxeles)
                0, 0     // sin movimiento vertical
        );
        mover.setDuration(2000); // duración de 2 segundos
        mover.setRepeatCount(Animation.INFINITE); // repetir infinitamente
        mover.setRepeatMode(Animation.REVERSE);   // volver atrás al terminar

        // 🔹 Iniciar la animación
        imageView.startAnimation(mover);
    }
}
