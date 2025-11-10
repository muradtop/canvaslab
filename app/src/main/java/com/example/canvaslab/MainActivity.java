package com.example.canvaslab;



import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Показываем  Canvas-класс
        setContentView(new DrawingView(this));
    }
}
