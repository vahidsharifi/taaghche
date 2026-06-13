package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.j8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0472j8 {
    private static final C0472j8 c = new C0472j8(new J7());

    @NonNull
    private final J7 a;
    private a b = a.BLANK;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.j8$a */
    public enum a {
        BLANK,
        LOADING_ERROR,
        LOADED
    }

    @VisibleForTesting
    public C0472j8(@NonNull J7 j7) {
        this.a = j7;
    }

    public static C0472j8 a() {
        return c;
    }

    public synchronized boolean b() {
        a aVar = this.b;
        a aVar2 = a.LOADED;
        if (aVar == aVar2) {
            return true;
        }
        if (aVar == a.LOADING_ERROR) {
            return false;
        }
        try {
            this.a.getClass();
            System.loadLibrary("appmetrica-service-native");
            this.b = aVar2;
            return true;
        } catch (Throwable unused) {
            this.b = a.LOADING_ERROR;
            return false;
        }
    }
}
