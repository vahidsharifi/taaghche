package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.me, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0553me {
    @Nullable
    public List<C0528le> a(Context context, @Nullable List<C0528le> list) {
        List<C0528le> listA = new C0578ne(context, new Zn()).a();
        if (C0439i.a(listA, list)) {
            return null;
        }
        return listA;
    }
}
