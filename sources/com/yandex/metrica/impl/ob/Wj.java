package com.yandex.metrica.impl.ob;

import android.annotation.TargetApi;
import android.telephony.CellInfo;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.Yj;

/* JADX INFO: loaded from: classes2.dex */
@TargetApi(17)
public class Wj implements InterfaceC0634pk {

    @NonNull
    private final C0309ck a;

    @NonNull
    private final C0283bk b;

    public Wj() {
        this(new C0309ck(), new C0283bk());
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0237a0
    public void a(@NonNull C0781vi c0781vi) {
        this.a.a(c0781vi);
    }

    @VisibleForTesting
    public Wj(@NonNull C0309ck c0309ck, @NonNull C0283bk c0283bk) {
        this.a = c0309ck;
        this.b = c0283bk;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0634pk
    @NonNull
    public Yj a(@NonNull CellInfo cellInfo) {
        Yj.a aVar = new Yj.a();
        this.a.a(cellInfo, aVar);
        return this.b.a(new Yj(aVar));
    }
}
