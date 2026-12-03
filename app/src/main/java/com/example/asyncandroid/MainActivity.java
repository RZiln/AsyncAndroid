package com.example.asyncandroid;

import android.os.Bundle;
import android.provider.ContactsContract;
import android.util.Log;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity implements DataLoader.DataLoadListener{

    String TAG = "MainActivity";

    private DataLoader dataLoader;


//    private ArrayList<String> currencies = new ArrayList<>();



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        Log.d(TAG, "onCreate: starts");
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        DataLoader dataLoader = new DataLoader(currencies -> {
            Log.d(TAG, "onDataLoaded: " + currencies);

            if (currencies != null) {
                Log.d(TAG, "onDataLoaded: " + currencies);
                return;
            }


            Log.d(TAG, "onDataLoaded: " + currencies);

        });

        dataLoader.DownloadRates();

    }



    @Override
    public void onDataLoaded(String data) {

        Log.d(TAG, "onDataLoaded: " + data);

    }
}