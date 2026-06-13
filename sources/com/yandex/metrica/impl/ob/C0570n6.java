package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.offline.DownloadService;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.n6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0570n6 extends AbstractC0520l6 {
    public C0570n6(@NonNull C0369f4 c0369f4, @NonNull C0744u6 c0744u6) {
        this(c0369f4, c0744u6, new C0844y6(c0369f4.f(), DownloadService.KEY_FOREGROUND), Rh.a(), new Qm());
    }

    @VisibleForTesting
    public C0570n6(@NonNull C0369f4 c0369f4, @NonNull C0744u6 c0744u6, @NonNull C0844y6 c0844y6, @NonNull W0 w0, @NonNull Qm qm) {
        super(c0369f4, c0744u6, c0844y6, C0719t6.a(EnumC0874z6.FOREGROUND).a(), w0, qm);
    }
}
