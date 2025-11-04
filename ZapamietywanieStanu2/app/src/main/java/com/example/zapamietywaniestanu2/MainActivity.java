package com.example.zapamietywaniestanu2;
import androidx.appcompat.app.AppCompatActivity;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Switch;

public class MainActivity extends AppCompatActivity {

    private static final String PREFS_NAME = "SwitchPrefs";
    private static final String SWITCH_KEY = "SwitchState";

    private Switch mySwitch;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        mySwitch = findViewById(R.id.mySwitch);

        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        boolean isChecked = prefs.getBoolean(SWITCH_KEY, false);
        mySwitch.setChecked(isChecked);
    }

    @Override
    protected void onStop() {
        super.onStop();
        SharedPreferences.Editor editor = getSharedPreferences(PREFS_NAME, MODE_PRIVATE).edit();
        editor.putBoolean(SWITCH_KEY, mySwitch.isChecked());
        editor.apply();
    }
}
