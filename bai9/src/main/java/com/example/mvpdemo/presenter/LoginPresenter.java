package com.example.mvpdemo.presenter;

import android.util.Log;

import com.example.mvpdemo.contract.ILogin;
import com.example.mvpdemo.data.model.LoginRequest;
import com.example.mvpdemo.data.model.LoginResponse;
import com.example.mvpdemo.data.network.ApiService;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LoginPresenter implements ILogin.ILoginPresenter{
    private ILogin.ILoginView view;
    private ApiService apiService;
    public LoginPresenter(ILogin.ILoginView view, ApiService apiService) {
        this.view = view;
        this.apiService = apiService;
    }
    @Override
    public void onLogin(String email, String password) {
        LoginRequest request = new LoginRequest(email, password);
        apiService.login(request).enqueue(new Callback<LoginResponse>() {
            @Override
            public void onResponse(Call<LoginResponse> call, Response<LoginResponse> response) {
                if (view == null) return;
//                view.hideLoading();
                LoginResponse loginResponse = response.body();

                if (response.isSuccessful() && response.body() != null) {
                    view.onLoginSuccess();
//                    view.navigateToHome();
                } else {
                    view.onLoginFailure();
                }
            }

            @Override
            public void onFailure(Call<LoginResponse> call, Throwable t) {
                if (view == null) return;
                view.OnLoginInternetFailure();
//                view.hideLoading();
            }
        });
    }
}
