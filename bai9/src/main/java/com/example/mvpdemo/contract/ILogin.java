package com.example.mvpdemo.contract;

public interface ILogin {
    interface ILoginView {
        void onLoginSuccess();
        void onLoginFailure();
        void OnLoginInternetFailure();
    }
    interface ILoginPresenter {
        void onLogin(String email, String password);
    }
}
