package com.example.mvpdemo.data.network;

import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class ApiClient {

    // LƯU Ý: Base URL bắt buộc phải kết thúc bằng dấu "/"
    private static final String BASE_URL = "http://10.0.2.2:8080/";

    private static Retrofit retrofit = null;

    public static Retrofit getClient() {
        if (retrofit == null) {

            // 1. Cấu hình Logging (để xem log request/response trong Logcat)
            HttpLoggingInterceptor interceptor = new HttpLoggingInterceptor();
            // Level BODY giúp xem chi tiết cả header lẫn body JSON trả về
            interceptor.setLevel(HttpLoggingInterceptor.Level.BODY);

            // 2. Cấu hình OkHttpClient (Timeout & Interceptor)
            OkHttpClient client = new OkHttpClient.Builder()
                    .addInterceptor(interceptor) // Thêm logger
                    .connectTimeout(30, TimeUnit.SECONDS) // Thời gian chờ kết nối
                    .readTimeout(30, TimeUnit.SECONDS)    // Thời gian chờ đọc dữ liệu
                    .writeTimeout(30, TimeUnit.SECONDS)   // Thời gian chờ ghi dữ liệu
                    .build();

            // 3. Tạo instance Retrofit
            retrofit = new Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    .client(client) // Gắn OkHttpClient đã cấu hình vào
                    .addConverterFactory(GsonConverterFactory.create()) // Dùng Gson để parse JSON
                    .build();
        }
        return retrofit;
    }
}