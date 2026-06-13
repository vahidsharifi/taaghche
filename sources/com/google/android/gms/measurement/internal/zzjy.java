package com.google.android.gms.measurement.internal;

import android.os.Looper;
import androidx.annotation.WorkerThread;
import defpackage.mg4;
import defpackage.sn4;
import defpackage.vn4;
import defpackage.wn4;

/* JADX INFO: loaded from: classes2.dex */
public final class zzjy extends mg4 {
    public com.google.android.gms.internal.measurement.zzby c;
    public final wn4 d;
    public final vn4 e;
    public final sn4 f;

    public zzjy(zzfs zzfsVar) {
        super(zzfsVar);
        this.d = new wn4(this);
        this.e = new vn4(this);
        this.f = new sn4(this);
    }

    @Override // defpackage.mg4
    public final boolean b() {
        return false;
    }

    @WorkerThread
    public final void c() {
        zzg();
        if (this.c == null) {
            this.c = new com.google.android.gms.internal.measurement.zzby(Looper.getMainLooper());
        }
    }
}
