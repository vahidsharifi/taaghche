package com.google.android.gms.internal.clearcut;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes2.dex */
public class zza implements IInterface {
    public final IBinder a;
    public final String b = "com.google.android.gms.clearcut.internal.IClearcutLoggerService";

    public zza(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.a;
    }
}
