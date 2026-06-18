package com.example.examauth;

import android.content.Intent;
import android.os.Bundle;
import android.util.JsonToken;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.network.datas.users.UserLogin;
import com.example.network.domains.callback.MyResponseCallback;
import com.example.network.domains.model.User;

import org.json.JSONException;
import org.json.JSONObject;

public class MainActivity extends AppCompatActivity {

    EditText login;
    EditText password;
    Button auth;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        login = findViewById(R.id.login);
        password = findViewById(R.id.password);
        auth = findViewById(R.id.authButton);
        auth.setOnClickListener(v -> {
            Login();
        });
    }
    public void Login() {
        String Login = login.getText().toString();
        String Password = password.getText().toString();


        if (Login.isEmpty()) {
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setTitle("Некорректная почта")
                    .setMessage("Введите почту в корректном формате")
                    .show();
            return;
        }
        if (Password.isEmpty()) {
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setTitle("Не введен пароль")
                    .setMessage("Введите пароль")
                    .show();
            return;
        }
        User user = new User();
        user.email = Login;
        user.password = Password;

        new UserLogin(user, new MyResponseCallback() {
            @Override
            public void onCompile(String result) {
                Log.d("USER LOGIN", result);
                try {
                    JSONObject json = new JSONObject();
                    String token = json.getString("token");
                    GoToProfile(token);
                } catch (JSONException e) {
                    Log.e("AUTH", "Ошибка парсинга", e);
                }
            }

            @Override
            public void onErrod(String error) {
                Log.d("USER LOGIN", error);
                AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
                builder.setTitle("Неопознанный пользователь")
                        .setMessage("Введите пароль")
                        .show();
                return;
            }
        }).execute();
    }

    public void GoToProfile(String token) {
        Intent intent = new Intent(MainActivity.this, profile.class);
        intent.putExtra("token", token);
        startActivity(intent);
    }
}