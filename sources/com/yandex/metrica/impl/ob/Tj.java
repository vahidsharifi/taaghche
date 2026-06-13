package com.yandex.metrica.impl.ob;

import android.annotation.TargetApi;
import android.telephony.CellInfo;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.impl.ob.Yj;
import defpackage.p12;

/* JADX INFO: loaded from: classes2.dex */
@TargetApi(17)
public abstract class Tj implements InterfaceC0237a0 {
    private final String a;

    @Nullable
    private volatile C0781vi b;

    public Tj() {
        StringBuilder sbA = p12.a("[");
        sbA.append(getClass().getName());
        sbA.append("]");
        this.a = sbA.toString();
    }

    private boolean b(@NonNull CellInfo cellInfo) {
        C0781vi c0781vi = this.b;
        if (c0781vi == null || !c0781vi.u) {
            return false;
        }
        return !c0781vi.v || cellInfo.isRegistered();
    }

    public void a(@NonNull CellInfo cellInfo, @NonNull Yj.a aVar) {
        b(cellInfo, aVar);
        if (b(cellInfo)) {
            c(cellInfo, aVar);
        }
    }

    public abstract void b(@NonNull CellInfo cellInfo, @NonNull Yj.a aVar);

    public abstract void c(@NonNull CellInfo cellInfo, @NonNull Yj.a aVar);

    @Override // com.yandex.metrica.impl.ob.InterfaceC0237a0
    public void a(@NonNull C0781vi c0781vi) {
        this.b = c0781vi;
    }
}
