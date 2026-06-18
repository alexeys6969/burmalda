package com.example.examauth;

import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.network.datas.users.UserGet;
import com.example.network.domains.callback.MyResponseCallback;

public class profile extends AppCompatActivity {

    TextView tvName;
    TextView tvEmail;
    String token ;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);
        tvName = findViewById(R.id.tvName);
        tvEmail = findViewById(R.id.tvEmail);
        token = getIntent().getStringExtra("token");
        Toast.makeText(this, token, Toast.LENGTH_SHORT).show();
        UserGet(token);
    }

    public void UserGet(String token) {
        new UserGet(token, new MyResponseCallback() {
            @Override
            public void onCompile(String result) {
                Log.d("USER GET", result);
            }

            @Override
            public void onErrod(String error) {
                Log.e("USER GET", error);
            }
        }).execute();
    }
}