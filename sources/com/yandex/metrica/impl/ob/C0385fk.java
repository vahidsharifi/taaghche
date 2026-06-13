package com.yandex.metrica.impl.ob;

import android.annotation.TargetApi;
import android.telephony.CellIdentityGsm;
import android.telephony.CellInfo;
import android.telephony.CellInfoGsm;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.Yj;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.fk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@TargetApi(17)
public class C0385fk extends Tj {

    @NonNull
    private final InterfaceC0659qk<CellIdentityGsm> c;

    public C0385fk() {
        this(U2.a(28) ? new C0708sk() : new C0683rk());
    }

    @Override // com.yandex.metrica.impl.ob.Tj
    public void b(@NonNull CellInfo cellInfo, @NonNull Yj.a aVar) {
        CellInfoGsm cellInfoGsm = (CellInfoGsm) cellInfo;
        CellIdentityGsm cellIdentity = cellInfoGsm.getCellIdentity();
        aVar.a(1).b(Integer.valueOf(cellIdentity.getCid())).c(Integer.valueOf(cellIdentity.getLac())).l(Integer.valueOf(cellInfoGsm.getCellSignalStrength().getDbm())).i(this.c.b(cellIdentity)).j(this.c.a(cellIdentity));
    }

    @Override // com.yandex.metrica.impl.ob.Tj
    public void c(@NonNull CellInfo cellInfo, @NonNull Yj.a aVar) {
        CellInfoGsm cellInfoGsm = (CellInfoGsm) cellInfo;
        if (U2.a(24)) {
            aVar.a(Integer.valueOf(cellInfoGsm.getCellIdentity().getArfcn()));
        }
    }

    @VisibleForTesting
    public C0385fk(@NonNull InterfaceC0659qk<CellIdentityGsm> interfaceC0659qk) {
        this.c = interfaceC0659qk;
    }
}
