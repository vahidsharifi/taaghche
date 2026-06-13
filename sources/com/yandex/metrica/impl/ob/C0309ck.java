package com.yandex.metrica.impl.ob;

import android.annotation.TargetApi;
import android.telephony.CellInfo;
import android.telephony.CellInfoCdma;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoLte;
import android.telephony.CellInfoWcdma;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.Yj;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ck, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@TargetApi(17)
public class C0309ck implements InterfaceC0237a0 {

    @NonNull
    private final C0584nk a;

    @NonNull
    private final Tj b;

    @NonNull
    private final Tj c;

    @NonNull
    private final Tj d;

    @NonNull
    private final Tj e;

    @NonNull
    private final InterfaceC0237a0[] f;

    public C0309ck() {
        this(new C0360ek());
    }

    public void a(CellInfo cellInfo, Yj.a aVar) {
        this.a.a(cellInfo, aVar);
        if (cellInfo instanceof CellInfoGsm) {
            this.b.a((CellInfoGsm) cellInfo, aVar);
            return;
        }
        if (cellInfo instanceof CellInfoCdma) {
            this.c.a((CellInfoCdma) cellInfo, aVar);
            return;
        }
        if (cellInfo instanceof CellInfoLte) {
            this.d.a((CellInfoLte) cellInfo, aVar);
        } else if (U2.a(18) && (cellInfo instanceof CellInfoWcdma)) {
            this.e.a((CellInfoWcdma) cellInfo, aVar);
        }
    }

    private C0309ck(@NonNull Tj tj) {
        this(new C0584nk(), new C0385fk(), new C0335dk(), new C0509kk(), U2.a(18) ? new C0534lk() : tj);
    }

    @VisibleForTesting
    public C0309ck(@NonNull C0584nk c0584nk, @NonNull Tj tj, @NonNull Tj tj2, @NonNull Tj tj3, @NonNull Tj tj4) {
        this.a = c0584nk;
        this.b = tj;
        this.c = tj2;
        this.d = tj3;
        this.e = tj4;
        this.f = new InterfaceC0237a0[]{tj, tj2, tj4, tj3};
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0237a0
    public void a(@NonNull C0781vi c0781vi) {
        for (InterfaceC0237a0 interfaceC0237a0 : this.f) {
            interfaceC0237a0.a(c0781vi);
        }
    }
}
