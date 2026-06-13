package com.yandex.metrica.impl.ob;

import android.location.Location;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.impl.ob.Zc;

/* JADX INFO: loaded from: classes2.dex */
class Cd extends AbstractC0315d0 {

    @NonNull
    private C8 b;

    @NonNull
    private Fc c;

    @NonNull
    private Qm d;

    @NonNull
    private final M e;

    @NonNull
    private final E f;

    public Cd(@Nullable AbstractC0315d0 abstractC0315d0, @NonNull C8 c8, @NonNull Fc fc, @NonNull Qm qm, @NonNull M m, @NonNull E e) {
        super(abstractC0315d0);
        this.b = c8;
        this.c = fc;
        this.d = qm;
        this.e = m;
        this.f = e;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0315d0
    public void b(@Nullable Object obj) {
        Location location = (Location) obj;
        if (location != null) {
            Zc.a aVarA = Zc.a.a(this.f.c());
            this.d.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.d.getClass();
            C0701sd c0701sd = new C0701sd(aVarA, jCurrentTimeMillis, SystemClock.elapsedRealtime(), location, this.e.b(), null);
            String strA = this.c.a(c0701sd);
            if (TextUtils.isEmpty(strA)) {
                return;
            }
            this.b.a(c0701sd.e(), strA);
        }
    }
}
