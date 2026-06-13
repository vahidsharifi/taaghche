package com.yandex.metrica.impl.ob;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.fn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0388fn {

    @Nullable
    @SuppressLint({"StaticFieldLeak"})
    private static volatile C0388fn c;

    @NonNull
    private final Context a;
    private final Map<String, C0338dn> b = new HashMap();

    @VisibleForTesting
    public C0388fn(@NonNull Context context) {
        this.a = context;
    }

    @NonNull
    public static C0388fn a(@NonNull Context context) {
        if (c == null) {
            synchronized (C0388fn.class) {
                if (c == null) {
                    c = new C0388fn(context);
                }
            }
        }
        return c;
    }

    @NonNull
    public C0338dn a(@NonNull String str) {
        if (!this.b.containsKey(str)) {
            synchronized (this) {
                if (!this.b.containsKey(str)) {
                    this.b.put(str, new C0338dn(new ReentrantLock(), new C0363en(this.a, str)));
                }
            }
        }
        return this.b.get(str);
    }
}
