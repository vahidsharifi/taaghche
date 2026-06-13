package com.yandex.metrica.impl.ob;

import android.os.Bundle;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public class E2 {

    @NonNull
    private final InterfaceC0839y1 a;

    public E2(@NonNull InterfaceC0839y1 interfaceC0839y1) {
        this.a = interfaceC0839y1;
    }

    public void a(Bundle bundle) {
        this.a.reportData(bundle);
    }
}
