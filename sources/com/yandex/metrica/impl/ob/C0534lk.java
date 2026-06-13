package com.yandex.metrica.impl.ob;

import android.annotation.TargetApi;
import android.telephony.CellIdentityWcdma;
import android.telephony.CellInfo;
import android.telephony.CellInfoWcdma;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.DoNotInline;
import com.yandex.metrica.impl.ob.Yj;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.lk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@TargetApi(18)
@DoNotInline
public class C0534lk extends Tj {

    @NonNull
    private final InterfaceC0659qk<CellIdentityWcdma> c;

    public C0534lk() {
        this(U2.a(28) ? new C0808wk() : new C0783vk());
    }

    @Override // com.yandex.metrica.impl.ob.Tj
    public void b(@NonNull CellInfo cellInfo, @NonNull Yj.a aVar) {
        CellInfoWcdma cellInfoWcdma = (CellInfoWcdma) cellInfo;
        CellIdentityWcdma cellIdentity = cellInfoWcdma.getCellIdentity();
        aVar.a(3).b(Integer.valueOf(cellIdentity.getCid())).c(Integer.valueOf(cellIdentity.getLac())).k(Integer.valueOf(cellIdentity.getPsc())).l(Integer.valueOf(cellInfoWcdma.getCellSignalStrength().getDbm())).i(this.c.b(cellIdentity)).j(this.c.a(cellIdentity));
    }

    @Override // com.yandex.metrica.impl.ob.Tj
    public void c(@NonNull CellInfo cellInfo, @NonNull Yj.a aVar) {
        if (U2.a(24)) {
            aVar.a(Integer.valueOf(C0410gk.a(((CellInfoWcdma) cellInfo).getCellIdentity())));
        }
    }

    @VisibleForTesting
    public C0534lk(@NonNull InterfaceC0659qk<CellIdentityWcdma> interfaceC0659qk) {
        this.c = interfaceC0659qk;
    }
}
