package com.yandex.metrica.impl.ob;

import android.annotation.TargetApi;
import android.telephony.CellIdentityLte;
import android.telephony.CellInfo;
import android.telephony.CellInfoLte;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.Yj;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.kk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@TargetApi(17)
public class C0509kk extends Tj {
    private final InterfaceC0659qk<CellIdentityLte> c;

    public C0509kk() {
        this(U2.a(28) ? new C0758uk() : new C0733tk());
    }

    @Override // com.yandex.metrica.impl.ob.Tj
    public void b(@NonNull CellInfo cellInfo, @NonNull Yj.a aVar) {
        CellInfoLte cellInfoLte = (CellInfoLte) cellInfo;
        CellIdentityLte cellIdentity = cellInfoLte.getCellIdentity();
        aVar.a(4).b(Integer.valueOf(cellIdentity.getCi())).c(Integer.valueOf(cellIdentity.getTac())).k(Integer.valueOf(cellIdentity.getPci())).l(Integer.valueOf(cellInfoLte.getCellSignalStrength().getDbm())).i(this.c.b(cellIdentity)).j(this.c.a(cellIdentity));
    }

    @Override // com.yandex.metrica.impl.ob.Tj
    public void c(@NonNull CellInfo cellInfo, @NonNull Yj.a aVar) {
        CellInfoLte cellInfoLte = (CellInfoLte) cellInfo;
        if (U2.a(24)) {
            aVar.a(Integer.valueOf(C0410gk.a(cellInfoLte.getCellIdentity())));
        }
        if (U2.a(26)) {
            aVar.f(Integer.valueOf(C0435hk.b(cellInfoLte.getCellSignalStrength())));
            aVar.h(Integer.valueOf(C0435hk.c(cellInfoLte.getCellSignalStrength())));
            aVar.e(Integer.valueOf(C0435hk.a(cellInfoLte.getCellSignalStrength())));
        }
        if (U2.a(28)) {
            aVar.d(Integer.valueOf(C0459ik.a(cellInfoLte.getCellIdentity())));
        }
        if (U2.a(29)) {
            aVar.g(Integer.valueOf(C0484jk.a(cellInfoLte.getCellSignalStrength())));
        }
    }

    @VisibleForTesting
    public C0509kk(@NonNull InterfaceC0659qk<CellIdentityLte> interfaceC0659qk) {
        this.c = interfaceC0659qk;
    }
}
