package com.amazon.android.yatagarasu;

import retrofit2.Response;

/* JADX INFO: loaded from: classes.dex */
public interface NetworkRequestCallback<T> {
    void onPostExecute(T t2, Response<?> response, Throwable th);

    T onPreExecute(String str);
}
