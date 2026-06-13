package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public class R6 extends P6 {

    @NonNull
    private final N6 a;

    public R6(@NonNull Context context, @NonNull N6 n6) {
        super(context);
        this.a = n6;
    }

    @Override // com.yandex.metrica.impl.ob.P6
    public void a(@Nullable Bundle bundle, @Nullable O6 o6) {
        this.a.a();
        if (o6 != null) {
            o6.a();
        }
    }
}
