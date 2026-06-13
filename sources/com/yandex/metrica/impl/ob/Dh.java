package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.impl.ob.Td;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class Dh implements Td.a {
    public final /* synthetic */ Hh a;
    public final /* synthetic */ Bh b;
    public final /* synthetic */ Ch c;

    public Dh(Ch ch, Hh hh, Bh bh) {
        this.c = ch;
        this.a = hh;
        this.b = bh;
    }

    @Override // com.yandex.metrica.impl.ob.Td.a
    public void a(@NonNull String str, @NonNull byte[] bArr) {
        List<Kh> listA = this.c.c.a(this.c.d.a(bArr, "af9202nao18gswqp"));
        Bh bh = this.b;
        this.c.f.getClass();
        bh.a(new Hh(listA, str, System.currentTimeMillis(), true, false));
    }

    @Override // com.yandex.metrica.impl.ob.Td.a
    @Nullable
    public String b() {
        return this.a.b;
    }

    @Override // com.yandex.metrica.impl.ob.Td.a
    public void c() {
        this.b.a();
    }

    @Override // com.yandex.metrica.impl.ob.Td.a
    public void a() {
        Bh bh = this.b;
        Hh hh = this.a;
        List<Kh> list = hh.a;
        String str = hh.b;
        this.c.f.getClass();
        bh.a(new Hh(list, str, System.currentTimeMillis(), true, false));
    }
}
