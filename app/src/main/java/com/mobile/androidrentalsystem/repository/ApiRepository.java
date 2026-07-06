package com.mobile.androidrentalsystem.repository;

import com.mobile.androidrentalsystem.api.ApiClient;
import com.mobile.androidrentalsystem.api.ApiService;

public class ApiRepository {

    private final ApiService apiService;

    public ApiRepository() {
        apiService =
                ApiClient.getClient().create(ApiService.class);
    }

    public ApiService getApiService() {
        return apiService;
    }

}