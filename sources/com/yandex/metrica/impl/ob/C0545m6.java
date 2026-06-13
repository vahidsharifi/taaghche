package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.google.firebase.crashlytics.internal.settings.SettingsJsonConstants;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.m6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0545m6 extends AbstractC0520l6 {
    public C0545m6(@NonNull C0369f4 c0369f4, @NonNull C0744u6 c0744u6) {
        this(c0369f4, c0744u6, new C0844y6(c0369f4.f(), "background"), Rh.a(), new Qm());
    }

    @VisibleForTesting
    public C0545m6(@NonNull C0369f4 c0369f4, @NonNull C0744u6 c0744u6, @NonNull C0844y6 c0844y6, @NonNull W0 w0, @NonNull Qm qm) {
        super(c0369f4, c0744u6, c0844y6, C0719t6.a(EnumC0874z6.BACKGROUND).a(SettingsJsonConstants.SETTINGS_CACHE_DURATION_DEFAULT).a(), w0, qm);
    }
}
