package com.komputerkit.messagedialog;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "Lifecycle";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.d(TAG, "onCreate() called");
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.d(TAG, "onStart() called");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "onResume() called");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d(TAG, "onPause() called");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d(TAG, "onStop() called");
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        Log.d(TAG, "onRestart() called");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "onDestroy() called");
    }

    // Method untuk tombol Toast
    public void showToast(View view) {
        Toast.makeText(this, "Ini adalah pesan Toast!", Toast.LENGTH_SHORT).show();
    }

    // Method untuk tombol Alert Dialog sederhana
    public void showAlert(View view) {
        new AlertDialog.Builder(this)
                .setTitle("Peringatan!")
                .setMessage("Ini adalah Alert Dialog sederhana.")
                .setPositiveButton("OK", null)
                .show();
    }

    // Method untuk tombol Alert Dialog dengan tombol Ya/Tidak/Batal
    public void showAlertWithButtons(View view) {
        new AlertDialog.Builder(this)
                .setTitle("Peringatan!")
                .setMessage("Ini adalah Alert Dialog dengan tombol.")
                .setPositiveButton("Ya", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {
                        Toast.makeText(MainActivity.this, "Anda memilih Ya!", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Tidak", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {
                        Toast.makeText(MainActivity.this, "Anda memilih Tidak!", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNeutralButton("Batal", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {
                        Toast.makeText(MainActivity.this, "Anda memilih Batal!", Toast.LENGTH_SHORT).show();
                    }
                })
                .show();
    }
}