package com.example.asyncandroid;

import android.os.Bundle;
import android.provider.ContactsContract;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Locale;

public class MainActivity extends AppCompatActivity{

    String TAG = "MainActivity";

    private DataLoader dataLoader;
    private ArrayAdapter<String> adapter;
    private EditText currencyCode;

    private ArrayList<String> currencies = new ArrayList<>();



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        Log.d(TAG, "onCreate: starts");
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main), (view, insets) -> {
                    Log.d("MainActivity", "Window insets applied");

                    Insets bars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars());

                    int padding = (int) (16 * getResources()
                            .getDisplayMetrics().density);

                    view.setPadding(
                            bars.left + padding,
                            bars.top + padding,
                            bars.right + padding,
                            bars.bottom + padding);

                    return insets;
                });
        ListView currencyList = findViewById(R.id.currencyList);
        currencyCode = findViewById(R.id.currencyCode);

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1);
        currencyList.setAdapter(adapter);

        currencyCode.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                Log.d(TAG, "beforeTextChanged: starts");
            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                Log.d(TAG, "onTextChanged: starts");

                filterCurrencies(charSequence.toString());
            }
            @Override
            public void afterTextChanged(Editable editable) {
                Log.d(TAG, "afterTextChanged: starts");
            }
        });

        dataLoader = new DataLoader(this::onDataLoaded);
        dataLoader.DownloadRates();

    }

    private void onDataLoaded(ArrayList<String> result) {
        Log.d("MainActivity", "onDataLoaded() called");

        if (result == null) {
            Toast.makeText(this, "Download failed",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        currencies = result;

        filterCurrencies(currencyCode.getText().toString());
    }

    private void filterCurrencies(String query){
        Log.d(TAG, "filterCurrencies: starts");
        query = query.trim().toUpperCase(Locale.ROOT);

        adapter.clear();

        for (String currency : currencies){
            if (currency.startsWith(query)){
                adapter.add(currency);
            }
        }
    }

    @Override
    protected void onDestroy() {
        Log.d(TAG, "onDestroy: starts");
        if (dataLoader != null) {
            dataLoader.cancel(true);
        }

        super.onDestroy();
    }
}

