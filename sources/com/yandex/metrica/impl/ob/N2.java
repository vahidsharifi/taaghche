package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public class N2 extends AbstractC0616p2<String> {
    public N2(@NonNull Context context, @NonNull String str) {
        super(context, str, "string");
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0616p2
    @Nullable
    public String a(int i) {
        return this.a.getString(i);
    }
}
