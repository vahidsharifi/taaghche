package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes.dex */
public final class zam extends com.google.android.gms.internal.base.zaa {
    public zam(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.ISignInButtonCreator");
    }

    public final IObjectWrapper zae(IObjectWrapper iObjectWrapper, zax zaxVar) {
        Parcel parcelQ0 = q0();
        com.google.android.gms.internal.base.zac.zad(parcelQ0, iObjectWrapper);
        com.google.android.gms.internal.base.zac.zac(parcelQ0, zaxVar);
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                this.a.transact(2, parcelQ0, parcelObtain, 0);
                parcelObtain.readException();
                parcelQ0.recycle();
                IObjectWrapper iObjectWrapperAsInterface = IObjectWrapper.Stub.asInterface(parcelObtain.readStrongBinder());
                parcelObtain.recycle();
                return iObjectWrapperAsInterface;
            } catch (RuntimeException e) {
                parcelObtain.recycle();
                throw e;
            }
        } catch (Throwable th) {
            parcelQ0.recycle();
            throw th;
        }
    }
}
