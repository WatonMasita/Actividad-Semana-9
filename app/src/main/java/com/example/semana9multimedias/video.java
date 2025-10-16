package com.example.semana9multimedias;

import android.net.Uri;
import android.os.Bundle;
import android.widget.MediaController;
import android.widget.VideoView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class video extends AppCompatActivity {

    private VideoView videoView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_video);

        // 🔹 Vincular el VideoView
        videoView = findViewById(R.id.videoView);

        // 🔹 Cargar el video desde res/raw
        Uri videoUri = Uri.parse("android.resource://" + getPackageName() + "/" + R.raw.samplevideo);
        videoView.setVideoURI(videoUri);

        // 🔹 Agregar el controlador de video de Android (Play, Pausa, Avanzar, Retroceder)
        MediaController mediaController = new MediaController(this);
        mediaController.setAnchorView(videoView);
        videoView.setMediaController(mediaController);

        // 🔹 Esperar a que el video esté preparado antes de reproducir
        videoView.setOnPreparedListener(mp -> {
            videoView.start();
        });
    }
}