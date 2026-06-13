package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.C0580ng;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.xa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0823xa implements InterfaceC0425ha {

    @NonNull
    private final C0723ta a;

    public C0823xa() {
        this(new C0723ta());
    }

    @VisibleForTesting
    public C0823xa(@NonNull C0723ta c0723ta) {
        this.a = c0723ta;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C0580ng.y b(@NonNull Hd hd) {
        C0580ng.y yVar = new C0580ng.y();
        yVar.b = hd.a;
        yVar.c = hd.b;
        List<Qc> list = hd.c;
        yVar.d = list == null ? new C0580ng.y.a[0] : this.a.b(list);
        return yVar;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public Hd a(@NonNull C0580ng.y yVar) {
        return new Hd(yVar.b, yVar.c, U2.a((Object[]) yVar.d) ? null : this.a.a(yVar.d));
    }
}
