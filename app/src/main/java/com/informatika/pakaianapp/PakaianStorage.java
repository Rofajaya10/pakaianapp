package com.informatika.pakaianapp;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;

public class PakaianStorage {

    private static final String PREF_NAME = "pakaian_data";
    private static final String KEY_DATA = "data_pakaian";

    public static ArrayList<Pakaian> load(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        String json = prefs.getString(KEY_DATA, null);

        if (json == null) {
            return new ArrayList<>();
        }

        Gson gson = new Gson();
        Type type = new TypeToken<ArrayList<Pakaian>>(){}.getType();
        return gson.fromJson(json, type);
    }
    public static void save(Context context, ArrayList<Pakaian> list) {
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();

        Gson gson = new Gson();
        String json = gson.toJson(list);

        editor.putString(KEY_DATA, json);
        editor.apply();
    }
}
