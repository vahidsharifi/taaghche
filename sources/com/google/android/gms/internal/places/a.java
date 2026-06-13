package com.google.android.gms.internal.places;

import com.google.android.gms.internal.places.zzbc;
import defpackage.k64;
import defpackage.y64;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends k64<Object> {
    @Override // defpackage.k64
    public final int a(Map.Entry<?, ?> entry) {
        entry.getKey();
        throw new NoSuchMethodError();
    }

    @Override // defpackage.k64
    public final Object b(zzap zzapVar, zzck zzckVar, int i) {
        return zzapVar.zzb(zzckVar, i);
    }

    @Override // defpackage.k64
    public final y64<Object> c(Object obj) {
        return ((zzbc.zzc) obj).zzik;
    }

    @Override // defpackage.k64
    public final void d(Map.Entry entry) {
        entry.getKey();
        throw new NoSuchMethodError();
    }

    @Override // defpackage.k64
    public final y64<Object> e(Object obj) {
        return ((zzbc.zzc) obj).h();
    }

    @Override // defpackage.k64
    public final void f(Object obj) {
        y64<Object> y64Var = ((zzbc.zzc) obj).zzik;
        if (y64Var.b) {
            return;
        }
        y64Var.a.a();
        y64Var.b = true;
    }

    @Override // defpackage.k64
    public final boolean g(zzck zzckVar) {
        return zzckVar instanceof zzbc.zzc;
    }
}
