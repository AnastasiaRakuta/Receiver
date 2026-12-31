package com.example.myreceiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;

public class CounterReceiver extends BroadcastReceiver {
    public static final String ACTION_INCREMENT = "com.example.action.INCREMENT_COUNTER";
    public static final String PREFS_NAME = "counter_prefs";
    public static final String KEY_COUNTER = "counter_value";

    @Override
    public void onReceive(Context context, Intent intent) {
        if (intent != null && ACTION_INCREMENT.equals(intent.getAction())) {
            SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
            int current = prefs.getInt(KEY_COUNTER, 0);
            prefs.edit().putInt(KEY_COUNTER, current + 1).apply();
        }
    }
}
