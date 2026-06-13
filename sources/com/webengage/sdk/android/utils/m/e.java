package com.webengage.sdk.android.utils.m;

import com.google.firebase.perf.FirebasePerformance;

/* JADX INFO: loaded from: classes2.dex */
public enum e {
    GET("GET"),
    POST("POST"),
    PUT(FirebasePerformance.HttpMethod.PUT),
    DELETE(FirebasePerformance.HttpMethod.DELETE);

    private String f;

    e(String str) {
        this.f = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f;
    }
}
