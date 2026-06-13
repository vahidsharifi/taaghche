package com.yandex.metrica.impl.ob;

import android.annotation.TargetApi;
import android.telephony.CellInfo;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.Yj;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.nk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@TargetApi(17)
public class C0584nk {

    @NonNull
    private Pm a;

    public C0584nk() {
        this(new Pm());
    }

    public void a(@NonNull CellInfo cellInfo, @NonNull Yj.a aVar) {
        long timeStamp = cellInfo.getTimeStamp();
        Long lValueOf = null;
        if (timeStamp > 0) {
            Pm pm = this.a;
            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
            long jC = pm.c(timeStamp, timeUnit);
            if (jC > 0 && jC < TimeUnit.HOURS.toSeconds(1L)) {
                lValueOf = Long.valueOf(jC);
            }
            if (lValueOf == null) {
                long jA = this.a.a(timeStamp, timeUnit);
                if (jA > 0 && jA < TimeUnit.HOURS.toSeconds(1L)) {
                    lValueOf = Long.valueOf(jA);
                }
            }
        }
        aVar.a(lValueOf).a(cellInfo.isRegistered());
    }

    @VisibleForTesting
    public C0584nk(@NonNull Pm pm) {
        this.a = pm;
    }
}
