package com.yandex.metrica.impl.ob;

import android.annotation.SuppressLint;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.c0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0289c0 {
    private static final Object f = new Object();

    @SuppressLint({"StaticFieldLeak"})
    private static volatile C0289c0 g;
    public final String a = Build.MANUFACTURER;
    public final String b = Build.MODEL;
    public final String c = Build.VERSION.RELEASE;
    public final int d = Build.VERSION.SDK_INT;

    @NonNull
    public final String e = String.valueOf(C0665r2.a());

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.c0$a */
    public class a extends ArrayList<String> {
        public a(C0289c0 c0289c0) {
            if (C0665r2.b()) {
                add("Superuser.apk");
            }
            if (C0665r2.c()) {
                add("su.so");
            }
        }
    }

    @VisibleForTesting
    public C0289c0() {
        Collections.unmodifiableList(new a(this));
    }

    public static C0289c0 a() {
        if (g == null) {
            synchronized (f) {
                if (g == null) {
                    g = new C0289c0();
                }
            }
        }
        return g;
    }
}
