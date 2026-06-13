package com.yandex.metrica.impl.ob;

import android.util.SparseIntArray;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public class Wk implements InterfaceC0784vl {
    private final SparseIntArray a = new SparseIntArray();
    private final int b;

    public Wk(int i) {
        this.b = i;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0784vl
    public void a(@NonNull Zl zl) {
        SparseIntArray sparseIntArray = this.a;
        int i = zl.d;
        sparseIntArray.put(i, sparseIntArray.get(i) + 1);
    }

    public int a(int i) {
        int i2 = this.b;
        Integer numValueOf = Integer.valueOf(this.a.get(i));
        if (numValueOf == null) {
            numValueOf = 0;
        }
        return i2 - numValueOf.intValue();
    }
}
