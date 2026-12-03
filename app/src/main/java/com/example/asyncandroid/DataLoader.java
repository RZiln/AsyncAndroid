package com.example.asyncandroid;

import android.os.AsyncTask;
import android.util.Log;

import java.io.Console;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;

public class DataLoader extends AsyncTask<String, Void, ArrayList<String>> {
    private static final String TAG = "DataLoader";
    private final String API_URL = "https://www.ecb.europa.eu/stats/eurofxref/eurofxref-daily.xml";

    private final DataLoadListener listener;


    public DataLoader(DataLoadListener listener){
        Log.d(TAG, "DataLoader: started");

        this.listener = listener;

    }
    public interface DataLoadListener {
        void onDataLoaded(ArrayList<String> data);
    }

    public void DownloadRates() {
        Log.d(TAG, "DownloadRates: starts");
        execute();
    }

    protected ArrayList<String> doInBackground(String... strings) {
        Log.d(TAG, "doInBackground: starts");

        try{
            URLConnection connection = new URL(API_URL).openConnection();

            connection.setConnectTimeout(10000);
            connection.setReadTimeout(10000);

            try (InputStream inputStream = connection.getInputStream()) {
                return new Parser().parse(inputStream);
            }
        } catch (Exception e) {
            Log.e(TAG, "doInBackground: ", e);
            return null;
        }
    }
    @Override
    protected void onPostExecute(ArrayList<String> currencies) {
        Log.d(TAG, "onPostExecute: starts");
        if (listener != null) {
            listener.onDataLoaded(currencies);
        }
    }

}
