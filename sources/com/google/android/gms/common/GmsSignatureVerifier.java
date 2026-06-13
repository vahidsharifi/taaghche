package com.google.android.gms.common;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.internal.common.zzag;
import defpackage.aq4;
import defpackage.di4;
import defpackage.zj4;

/* JADX INFO: loaded from: classes.dex */
@ShowFirstParty
@KeepForSdk
public class GmsSignatureVerifier {
    static {
        zzag.zzl();
        zzag.zzl();
        zj4 zj4Var = aq4.d;
        zzag zzagVarZzn = zzag.zzn(zj4Var.s0(), aq4.b.s0());
        Preconditions.checkNotNull(zzagVarZzn);
        zzag zzagVarZzk = zzag.zzk(zzagVarZzn);
        di4 di4Var = aq4.c;
        zzag zzagVarZzn2 = zzag.zzn(di4Var.s0(), aq4.a.s0());
        Preconditions.checkNotNull(zzagVarZzn2);
        zzag zzagVarZzk2 = zzag.zzk(zzagVarZzn2);
        if (zzagVarZzk.isEmpty() && zzagVarZzk2.isEmpty()) {
            throw new IllegalStateException("Either orderedTestCerts or orderedProdCerts must have at least one cert");
        }
        zzag.zzl();
        zzag.zzl();
        zzag zzagVarZzm = zzag.zzm(zj4Var.s0());
        Preconditions.checkNotNull(zzagVarZzm);
        zzag zzagVarZzk3 = zzag.zzk(zzagVarZzm);
        zzag zzagVarZzm2 = zzag.zzm(di4Var.s0());
        Preconditions.checkNotNull(zzagVarZzm2);
        zzag zzagVarZzk4 = zzag.zzk(zzagVarZzm2);
        if (zzagVarZzk3.isEmpty() && zzagVarZzk4.isEmpty()) {
            throw new IllegalStateException("Either orderedTestCerts or orderedProdCerts must have at least one cert");
        }
    }
}
