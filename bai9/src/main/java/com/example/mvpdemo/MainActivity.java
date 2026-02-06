package com.example.mvpdemo;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.mvpdemo.contract.ILogin;
import com.example.mvpdemo.data.network.ApiClient;
import com.example.mvpdemo.data.network.ApiService;
import com.example.mvpdemo.presenter.LoginPresenter;

public class MainActivity extends AppCompatActivity implements ILogin.ILoginView {
    private EditText etEmail;
    private EditText etPassword;

    private Button btnLogin;

    private ILogin.ILoginPresenter presenter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        initGUI();
    }

    private void initGUI() {
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);

        ApiService apiService = ApiClient.getClient().create(ApiService.class);
        presenter = new LoginPresenter(this, apiService);

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String email = etEmail.getText().toString();
                String password = etPassword.getText().toString();

                presenter.onLogin(email, password);
            }
        });
    }

    @Override
    public void onLoginSuccess() {
        Toast.makeText(MainActivity.this, "Login successful", Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onLoginFailure() {
        Toast.makeText(MainActivity.this, "Login failed", Toast.LENGTH_SHORT).show();
    }

    @Override
    public void OnLoginInternetFailure() {
        Toast.makeText(MainActivity.this, "Login Internet failed", Toast.LENGTH_SHORT).show();
    }
}