package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.T1;

/* JADX INFO: loaded from: classes2.dex */
public class Wd {

    @NonNull
    private final L9 a;

    @NonNull
    private final T1.a b;

    public Wd(@NonNull L9 l9, @NonNull T1.a aVar) {
        this.a = l9;
        this.b = aVar;
    }

    public long a() {
        return this.a.a(this.b, 0L);
    }

    public int b() {
        return this.a.a(this.b, 1);
    }

    public void a(int i) {
        this.a.b(this.b, i);
    }

    public void a(long j) {
        this.a.b(this.b, j);
    }
}
