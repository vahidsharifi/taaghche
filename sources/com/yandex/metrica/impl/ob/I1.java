package com.yandex.metrica.impl.ob;

import android.content.Intent;
import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.M1;

/* JADX INFO: loaded from: classes2.dex */
class I1 implements M1.e {
    public final /* synthetic */ B1 a;

    public I1(B1 b1) {
        this.a = b1;
    }

    @Override // com.yandex.metrica.impl.ob.M1.e
    public void a(@NonNull Intent intent) {
        B1.a(this.a, intent);
    }
}
