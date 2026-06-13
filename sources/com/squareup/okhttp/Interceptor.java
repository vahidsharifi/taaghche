package com.squareup.okhttp;

/* JADX INFO: loaded from: classes2.dex */
public interface Interceptor {

    public interface Chain {
        Connection connection();

        Response proceed(Request request);

        Request request();
    }

    Response intercept(Chain chain);
}
