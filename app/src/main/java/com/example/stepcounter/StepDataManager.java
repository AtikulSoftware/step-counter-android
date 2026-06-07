package com.example.stepcounter;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Calendar;

public class StepDataManager {
    private static final String PREFS_NAME = "step_counter_prefs";
    private static final String KEY_TODAY_STEPS = "today_steps";
    private static final String KEY_LAST_DATE = "last_date";
    private static final String KEY_LAST_SENSOR_VALUE = "last_sensor_value";

    private final SharedPreferences prefs;

    public StepDataManager(Context context) {
        prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    public void saveTodaySteps(int steps) {
        prefs.edit().putInt(KEY_TODAY_STEPS, steps).apply();
        prefs.edit().putInt(KEY_LAST_DATE, getCurrentDate()).apply();
    }

    public int getTodaySteps() {
        int lastDate = prefs.getInt(KEY_LAST_DATE, 0);
        int currentDate = getCurrentDate();
        if (lastDate != currentDate) {
            return 0;
        }
        return prefs.getInt(KEY_TODAY_STEPS, 0);
    }

    public void saveLastSensorValue(int value) {
        prefs.edit().putInt(KEY_LAST_SENSOR_VALUE, value).apply();
    }

    public int getLastSensorValue() {
        return prefs.getInt(KEY_LAST_SENSOR_VALUE, -1);
    }

    private int getCurrentDate() {
        Calendar cal = Calendar.getInstance();
        return cal.get(Calendar.YEAR) * 10000 + (cal.get(Calendar.MONTH)+1) * 100 + cal.get(Calendar.DAY_OF_MONTH);
    }

    public void forceReset() {
        prefs.edit().putInt(KEY_TODAY_STEPS, 0).apply();
        prefs.edit().putInt(KEY_LAST_DATE, getCurrentDate()).apply();
    }
}