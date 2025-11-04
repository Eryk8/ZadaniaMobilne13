package com.example.ekranustawien5;

import androidx.appcompat.app.AppCompatActivity;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Switch;
import android.widget.Toast;

public class SettingsActivity extends AppCompatActivity {

    private static final String PREFS_NAME = "SettingsPrefs";
    private static final String NAME_KEY = "UserName";
    private static final String NOTIF_KEY = "NotificationsEnabled";

    private EditText nameInput;
    private Switch notifSwitch;
    private Button saveButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        nameInput = findViewById(R.id.nameInput);
        notifSwitch = findViewById(R.id.notifSwitch);
        saveButton = findViewById(R.id.saveButton);

        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        nameInput.setText(prefs.getString(NAME_KEY, ""));
        notifSwitch.setChecked(prefs.getBoolean(NOTIF_KEY, false));

        saveButton.setOnClickListener(v -> {
            SharedPreferences.Editor editor = prefs.edit();
            editor.putString(NAME_KEY, nameInput.getText().toString());
            editor.putBoolean(NOTIF_KEY, notifSwitch.isChecked());
            editor.apply();

            Toast.makeText(this, "Ustawienia zapisane!", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}
