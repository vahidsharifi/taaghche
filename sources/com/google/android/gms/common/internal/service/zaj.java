package com.google.android.gms.common.internal.service;

import android.os.Parcel;
import com.google.android.gms.internal.base.zab;

/* JADX INFO: loaded from: classes.dex */
public abstract class zaj extends zab implements zak {
    public zaj() {
        super("com.google.android.gms.common.internal.service.ICommonCallbacks");
    }

    @Override // com.google.android.gms.internal.base.zab
    public final boolean q0(int i, Parcel parcel, Parcel parcel2) {
        if (i != 1) {
            return false;
        }
        zab(parcel.readInt());
        return true;
    }
}
