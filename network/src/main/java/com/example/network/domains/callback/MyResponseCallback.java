package com.example.network.domains.callback;

public interface MyResponseCallback {
    void onCompile(String result);
    void onErrod(String error);
}
