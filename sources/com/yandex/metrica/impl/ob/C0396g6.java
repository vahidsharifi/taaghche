package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.g6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0396g6 {
    private final int a;

    @NonNull
    private final C0495k6 b;

    @Nullable
    private C0421h6 c;

    public C0396g6(@NonNull Context context, @NonNull C0293c4 c0293c4, int i) {
        this(new C0495k6(context, c0293c4), i);
    }

    private void b() {
        this.b.a(this.c);
    }

    @NonNull
    public N0 a(@NonNull String str) {
        if (this.c == null) {
            C0421h6 c0421h6A = this.b.a();
            this.c = c0421h6A;
            int iD = c0421h6A.d();
            int i = this.a;
            if (iD != i) {
                this.c.b(i);
                b();
            }
        }
        int iHashCode = str.hashCode();
        if (this.c.b().contains(Integer.valueOf(iHashCode))) {
            return N0.NON_FIRST_OCCURENCE;
        }
        N0 n0 = this.c.e() ? N0.FIRST_OCCURRENCE : N0.UNKNOWN;
        if (this.c.c() < 1000) {
            this.c.a(iHashCode);
        } else {
            this.c.a(false);
        }
        b();
        return n0;
    }

    @VisibleForTesting
    public C0396g6(@NonNull C0495k6 c0495k6, int i) {
        this.a = i;
        this.b = c0495k6;
    }

    public void a() {
        if (this.c == null) {
            C0421h6 c0421h6A = this.b.a();
            this.c = c0421h6A;
            int iD = c0421h6A.d();
            int i = this.a;
            if (iD != i) {
                this.c.b(i);
                b();
            }
        }
        this.c.a();
        this.c.a(true);
        b();
    }
}
