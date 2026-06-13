package com.yandex.metrica.impl.ob;

import android.annotation.TargetApi;
import android.telephony.CellInfo;
import android.telephony.CellInfoCdma;
import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.Yj;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.dk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@TargetApi(17)
public class C0335dk extends Tj {
    @Override // com.yandex.metrica.impl.ob.Tj
    public void b(@NonNull CellInfo cellInfo, @NonNull Yj.a aVar) {
        aVar.l(Integer.valueOf(((CellInfoCdma) cellInfo).getCellSignalStrength().getDbm()));
        aVar.a(2);
    }

    @Override // com.yandex.metrica.impl.ob.Tj
    public void c(@NonNull CellInfo cellInfo, @NonNull Yj.a aVar) {
    }
}
