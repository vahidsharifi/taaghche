package com.google.android.gms.common.internal.service;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.base.zac;

/* JADX INFO: loaded from: classes.dex */
public final class zal extends com.google.android.gms.internal.base.zaa {
    public zal(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.service.ICommonService");
    }

    public final void zae(zak zakVar) {
        Parcel parcelQ0 = q0();
        zac.zad(parcelQ0, zakVar);
        try {
            this.a.transact(1, parcelQ0, null, 1);
        } finally {
            parcelQ0.recycle();
        }
    }
}
