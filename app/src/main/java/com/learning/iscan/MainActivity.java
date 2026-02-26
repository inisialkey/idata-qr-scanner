package com.learning.iscan;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.IScanListener;
import android.util.Log;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.iscandemo.iScanInterface;

public class MainActivity extends AppCompatActivity implements IScanListener {

    private iScanInterface miScanInterface;
    private TextView tvScanResult;

    @SuppressLint("WrongConstant")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvScanResult = findViewById(R.id.tv_scan_result);

        miScanInterface = new iScanInterface(this);
        miScanInterface.registerScan(this);
        miScanInterface.setOutputMode(1);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        miScanInterface.unregisterScan(this);
    }

    @Override
    public void onScanResults(String result, int type,
                              long time, long keyTime, String path) {
        Log.d("idata", "result === " + result);
        runOnUiThread(() -> {
            if (result != null && !result.isEmpty()) {
                tvScanResult.setText(result);
            }
        });
    }
}