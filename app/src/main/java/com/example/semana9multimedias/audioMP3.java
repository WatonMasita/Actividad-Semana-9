package com.example.semana9multimedias;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class audioMP3 extends AppCompatActivity {

    // Declaramos las variables para el reproductor y los botones
    private MediaPlayer mediaPlayer;
    private Button btnPlay, btnPause, btnStop;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_audio_mp3);

        // Vinculamos los botones del layout
        btnPlay = findViewById(R.id.btnPlay);
        btnPause = findViewById(R.id.btnPause);
        btnStop = findViewById(R.id.btnStop);

        // Carga el audio desde la carpeta res/raw
        mediaPlayer = MediaPlayer.create(this, R.raw.musica);

        // ▶ Botón PLAY: reproduce el audio
        btnPlay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (mediaPlayer != null && !mediaPlayer.isPlaying()) {
                    mediaPlayer.start();
                }
            }
        });

        // ⏸ Botón PAUSE: pausa el audio
        btnPause.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (mediaPlayer != null && mediaPlayer.isPlaying()) {
                    mediaPlayer.pause();
                }
            }
        });

        // ⏹ Botón STOP: detiene el audio completamente
        btnStop.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (mediaPlayer != null) {
                    mediaPlayer.stop();
                    // Se vuelve a crear el MediaPlayer para permitir reproducir otra vez
                    mediaPlayer = MediaPlayer.create(audioMP3.this, R.raw.musica);
                }
            }
        });
    }

    // Libera la memoria cuando se cierra la Activity
    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }
}
