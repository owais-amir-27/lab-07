package com.example.androiduitesting;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

/**
 * Shows the selected city name.
 */
public class ShowActivity extends AppCompatActivity {

    public static final String EXTRA_CITY_NAME = "com.example.androiduitesting.EXTRA_CITY_NAME";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_show);

        String cityName = getIntent() != null ? getIntent().getStringExtra(EXTRA_CITY_NAME) : null;
        if (cityName == null) {
            cityName = "";
        }

        TextView cityNameText = findViewById(R.id.text_city_name);
        cityNameText.setText(cityName);

        Button backButton = findViewById(R.id.button_back);
        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}

