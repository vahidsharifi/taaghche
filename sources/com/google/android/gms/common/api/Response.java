package com.google.android.gms.common.api;

import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Result;

/* JADX INFO: loaded from: classes.dex */
public class Response<T extends Result> {
    public T a;

    public Response() {
    }

    public Response(@NonNull T t) {
        this.a = t;
    }

    public void setResult(@NonNull T t) {
        this.a = t;
    }
}
