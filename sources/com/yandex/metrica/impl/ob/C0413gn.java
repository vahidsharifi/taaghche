package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.gn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0413gn {

    @NonNull
    private final Context a;

    public C0413gn(@NonNull Context context) {
        this.a = context;
    }

    public byte[] a() {
        try {
            return Bm.b(new StringBuilder(this.a.getPackageName()).reverse().toString());
        } catch (Throwable unused) {
            return new byte[16];
        }
    }

    public byte[] b() {
        try {
            return Bm.b(this.a.getPackageName());
        } catch (Throwable unused) {
            return new byte[16];
        }
    }
}
