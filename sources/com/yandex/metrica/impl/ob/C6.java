package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes2.dex */
public class C6 {

    @NonNull
    private Context a;

    @NonNull
    private B6 b;

    @NonNull
    private G6 c;

    public C6(@NonNull Context context) {
        this(context, new B6(context), new G6(context));
    }

    public void a() {
        this.a.getPackageName();
        this.c.a().a(this.b.a());
    }

    @VisibleForTesting
    public C6(@NonNull Context context, @NonNull B6 b6, @NonNull G6 g6) {
        this.a = context;
        this.b = b6;
        this.c = g6;
    }
}
