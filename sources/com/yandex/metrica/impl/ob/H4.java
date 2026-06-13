package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.os.Bundle;
import android.os.ResultReceiver;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public class H4 implements T, E4 {

    @NonNull
    private Z3 a;

    @Nullable
    private final ResultReceiver b;

    public H4(@NonNull Context context, @NonNull Z3 z3, @NonNull X3 x3) {
        this.a = z3;
        this.b = x3.c;
        z3.a(this);
    }

    @Override // com.yandex.metrica.impl.ob.E4
    public void a(@NonNull C0489k0 c0489k0, @NonNull X3 x3) {
        this.a.a(x3.b);
        this.a.a(c0489k0, this);
    }

    @NonNull
    public Z3 b() {
        return this.a;
    }

    @Override // com.yandex.metrica.impl.ob.T
    public void a(@NonNull U u) {
        ResultReceiver resultReceiver = this.b;
        int i = ResultReceiverC0564n0.b;
        if (resultReceiver != null) {
            Bundle bundle = new Bundle();
            u.c(bundle);
            resultReceiver.send(1, bundle);
        }
    }

    @Override // com.yandex.metrica.impl.ob.E4
    public void a() {
        this.a.b(this);
    }
}
