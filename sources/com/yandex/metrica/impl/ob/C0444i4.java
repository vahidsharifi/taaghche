package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import org.json.JSONException;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.i4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0444i4 {

    @NonNull
    private final F9 a;

    @NonNull
    private final J8 b;

    public C0444i4(@NonNull J8 j8) {
        this(j8, new F9(j8));
    }

    public int a() {
        int iB = this.b.b();
        this.b.a(iB + 1);
        return iB;
    }

    @VisibleForTesting
    public C0444i4(@NonNull J8 j8, @NonNull F9 f9) {
        this.b = j8;
        this.a = f9;
    }

    public int a(int i) throws JSONException {
        int iA = this.a.a(i);
        this.a.a(i, iA + 1);
        return iA;
    }
}
