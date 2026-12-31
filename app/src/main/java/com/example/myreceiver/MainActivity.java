package com.example.myreceiver;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private TextView tvCounter;
    private SharedPreferences prefs;

    private final SharedPreferences.OnSharedPreferenceChangeListener prefListener =
            (sharedPreferences, key) -> {
                if (CounterReceiver.KEY_COUNTER.equals(key)) {
                    renderCounter();
                }
            };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        tvCounter = findViewById(R.id.tvCounter);
        prefs = getSharedPreferences(CounterReceiver.PREFS_NAME, MODE_PRIVATE);
        renderCounter();
    }

    @Override
    protected void onResume() {
        super.onResume();
        renderCounter();
        prefs.registerOnSharedPreferenceChangeListener(prefListener);
    }

    @Override
    protected void onPause() {
        prefs.unregisterOnSharedPreferenceChangeListener(prefListener);
        super.onPause();
    }

    private void renderCounter() {
        int value = prefs.getInt(CounterReceiver.KEY_COUNTER, 0);
        tvCounter.setText(String.valueOf(value));
    }
}