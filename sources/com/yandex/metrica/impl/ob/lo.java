package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.mo;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class lo<D> implements jo<D> {

    @NonNull
    private final Comparator<D> a;
    private final int b;

    @NonNull
    private final Rm c;

    @VisibleForTesting
    public final long d;

    @Nullable
    private D e;
    private int f;
    private long g;

    public lo(@NonNull Comparator<D> comparator, @NonNull Rm rm, int i, long j) {
        this.a = comparator;
        this.b = i;
        this.c = rm;
        this.d = TimeUnit.SECONDS.toMillis(j);
    }

    private void a() {
        this.f = 0;
        this.g = this.c.c();
    }

    @Override // com.yandex.metrica.impl.ob.jo
    @NonNull
    public mo<D> get(@Nullable D d) {
        boolean z;
        D d2 = this.e;
        if (d2 == d) {
            z = false;
        } else if (this.a.compare(d2, d) == 0) {
            this.e = d;
            z = false;
        } else {
            this.e = d;
            z = true;
        }
        if (z) {
            a();
            return new mo<>(mo.a.NEW, this.e);
        }
        int i = this.f + 1;
        this.f = i;
        this.f = i % this.b;
        if (this.c.c() - this.g >= this.d) {
            a();
            return new mo<>(mo.a.REFRESH, this.e);
        }
        if (this.f != 0) {
            return new mo<>(mo.a.NOT_CHANGED, this.e);
        }
        a();
        return new mo<>(mo.a.REFRESH, this.e);
    }
}
