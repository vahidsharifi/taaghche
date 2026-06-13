package com.google.android.datatransport.cct;

import androidx.annotation.Keep;
import defpackage.iy;
import defpackage.lo3;
import defpackage.qh;
import defpackage.ub0;

/* JADX INFO: loaded from: classes.dex */
@Keep
public class CctBackendFactory implements qh {
    @Override // defpackage.qh
    public lo3 create(ub0 ub0Var) {
        return new iy(ub0Var.a(), ub0Var.d(), ub0Var.c());
    }
}
