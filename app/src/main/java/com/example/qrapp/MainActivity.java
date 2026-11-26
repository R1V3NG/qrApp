package com.example.qrapp;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import com.journeyapps.barcodescanner.ScanContract;
import com.journeyapps.barcodescanner.ScanOptions;

import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    // Результат сканирования
    private final ActivityResultLauncher<ScanOptions> barLauncher =
            registerForActivityResult(new ScanContract(), result -> {
                if (result.getContents() != null) {
                    handleResult(result.getContents());
                } else {
                    Toast.makeText(this, R.string.scan_cancelled, Toast.LENGTH_SHORT).show();
                }
            });

    // Результат запроса разрешения на камеру (горячее разрешение)
    private final ActivityResultLauncher<String> permissionLauncher =
            registerForActivityResult(new ActivityResultContracts.RequestPermission(), granted -> {
                if (granted) {
                    startScanner();
                } else {
                    Toast.makeText(this, R.string.camera_denied, Toast.LENGTH_LONG).show();
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        findViewById(R.id.btnScan).setOnClickListener(v -> {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
                    != PackageManager.PERMISSION_GRANTED) {
                permissionLauncher.launch(Manifest.permission.CAMERA);
            } else {
                startScanner();
            }
        });
    }

    private void startScanner() {
        ScanOptions options = new ScanOptions();
        options.setPrompt(getString(R.string.scan_prompt));
        options.setBeepEnabled(true);
        options.setOrientationLocked(true);
        options.setCaptureActivity(CaptureAct.class);

        barLauncher.launch(options);
    }

    private void handleResult(String contents) {
        String code = contents.trim().toLowerCase(Locale.ROOT);

        switch (code) {
            case "house":
            case "дом":
                openResult(R.string.house_title, R.drawable.img_house, R.string.house_text);
                break;
            case "tree":
            case "дерево":
                openResult(R.string.tree_title, R.drawable.img_tree, R.string.tree_text);
                break;
            case "car":
            case "машина":
                openResult(R.string.car_title, R.drawable.img_car, R.string.car_text);
                break;
            case "sun":
            case "солнце":
                openResult(R.string.sun_title, R.drawable.img_sun, R.string.sun_text);
                break;
            default:
                new AlertDialog.Builder(this)
                        .setTitle(R.string.unknown_title)
                        .setMessage(getString(R.string.unknown_message, contents))
                        .setPositiveButton(R.string.btn_ok, null)
                        .show();
        }
    }

    private void openResult(int titleRes, int imageRes, int textRes) {
        Intent intent = new Intent(this, ResultActivity.class);
        intent.putExtra(ResultActivity.EXTRA_TITLE, titleRes);
        intent.putExtra(ResultActivity.EXTRA_IMAGE, imageRes);
        intent.putExtra(ResultActivity.EXTRA_TEXT, textRes);
        startActivity(intent);
    }
}
