package com.example.vk;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private ImageView imageView;
    private Button button;

    private boolean isImage1 = true;
    private boolean isImage2 = false;
    private boolean isImage3 = false;
    private boolean isImage4 = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        imageView = findViewById(R.id.imageView);
        button = findViewById(R.id.button);

        // Set the initial image
        imageView.setImageResource(R.drawable.css);

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (isImage1) {
                    imageView.setImageResource(R.drawable.css);
                    isImage1 = false;
                    isImage2 = true;
                } else if (isImage2) {
                    imageView.setImageResource(R.drawable.queen);
                    isImage2 = false;
                    isImage3 = true;
                } else if (isImage3) {
                    imageView.setImageResource(R.drawable.aa);
                    isImage3 = false;
                    isImage4 = true;
                } else {
                    imageView.setImageResource(R.drawable.abc);
                    isImage4 = false;
                    isImage1 = true;
                }
            }
        });
    }
}