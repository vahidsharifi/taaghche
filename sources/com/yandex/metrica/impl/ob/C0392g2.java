package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import defpackage.ty3;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.g2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class C0392g2 {
    private final InterfaceC0839y1 a;
    private final ty3 b;

    public C0392g2(@NonNull InterfaceC0839y1 interfaceC0839y1, @NonNull Context context) {
        this(interfaceC0839y1, new Ah().b(context));
    }

    public void a(int i, Bundle bundle) {
        if (i == 1) {
            this.a.reportData(bundle);
        } else {
            if (i != 2) {
                return;
            }
            this.b.reportData(bundle);
        }
    }

    @VisibleForTesting
    public C0392g2(@NonNull InterfaceC0839y1 interfaceC0839y1, @NonNull ty3 ty3Var) {
        this.a = interfaceC0839y1;
        this.b = ty3Var;
    }
}
