package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public class N extends AbstractC0616p2<Boolean> {
    public N(@NonNull Context context, @NonNull String str) {
        super(context, str, "bool");
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0616p2
    @Nullable
    public Boolean a(int i) {
        return Boolean.valueOf(this.a.getResources().getBoolean(i));
    }
}
