package com.yandex.metrica.impl.ob;

import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.impl.ob.Zl;

/* JADX INFO: loaded from: classes2.dex */
class Zk {
    private final C0260an<C0258al, Pair<Boolean, Zl.b>> a;
    private final int b;

    public Zk(int i, int i2) {
        this.a = new C0284bl(i);
        this.b = i2;
    }

    public void a(int i, @NonNull String str, boolean z, @Nullable Zl.b bVar) {
        if (str.length() <= this.b) {
            this.a.a(new C0258al(i, str), new Pair<>(Boolean.valueOf(z), bVar));
        }
    }

    @Nullable
    public Pair<Boolean, Zl.b> a(int i, @NonNull String str) {
        if (str.length() > this.b) {
            return null;
        }
        return this.a.a(new C0258al(i, str));
    }

    public void a() {
        this.a.a();
    }
}
