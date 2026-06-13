package com.yandex.metrica.impl.ob;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.tn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0736tn {

    @NonNull
    private final C0711sn a;

    @Nullable
    private volatile C0761un b;

    @Nullable
    private volatile InterfaceExecutorC0786vn c;

    @Nullable
    private volatile InterfaceExecutorC0786vn d;

    @Nullable
    private volatile Handler e;

    public C0736tn() {
        this(new C0711sn());
    }

    @NonNull
    public InterfaceExecutorC0786vn a() {
        if (this.c == null) {
            synchronized (this) {
                if (this.c == null) {
                    this.a.getClass();
                    this.c = new C0761un("YMM-APT");
                }
            }
        }
        return this.c;
    }

    @NonNull
    public C0761un b() {
        if (this.b == null) {
            synchronized (this) {
                if (this.b == null) {
                    this.a.getClass();
                    this.b = new C0761un("YMM-YM");
                }
            }
        }
        return this.b;
    }

    @NonNull
    public Handler c() {
        if (this.e == null) {
            synchronized (this) {
                if (this.e == null) {
                    this.a.getClass();
                    this.e = new Handler(Looper.getMainLooper());
                }
            }
        }
        return this.e;
    }

    @NonNull
    public InterfaceExecutorC0786vn d() {
        if (this.d == null) {
            synchronized (this) {
                if (this.d == null) {
                    this.a.getClass();
                    this.d = new C0761un("YMM-RS");
                }
            }
        }
        return this.d;
    }

    @VisibleForTesting
    public C0736tn(@NonNull C0711sn c0711sn) {
        this.a = c0711sn;
    }
}
