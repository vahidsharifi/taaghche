package com.google.android.finsky.externalreferrer;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import defpackage.dy3;
import defpackage.ky3;
import defpackage.zx3;

/* JADX INFO: loaded from: classes.dex */
public interface IGetInstallReferrerService extends IInterface {

    public static abstract class Stub extends dy3 implements IGetInstallReferrerService {

        public static class Proxy extends zx3 implements IGetInstallReferrerService {
            public Proxy(IBinder iBinder) {
                super(iBinder);
            }

            @Override // com.google.android.finsky.externalreferrer.IGetInstallReferrerService
            public final Bundle c(Bundle bundle) {
                Parcel parcelA = a();
                int i = ky3.a;
                parcelA.writeInt(1);
                bundle.writeToParcel(parcelA, 0);
                Parcel parcelB = b(parcelA);
                Bundle bundle2 = (Bundle) (parcelB.readInt() == 0 ? null : (Parcelable) Bundle.CREATOR.createFromParcel(parcelB));
                parcelB.recycle();
                return bundle2;
            }
        }

        public static IGetInstallReferrerService b(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
            return iInterfaceQueryLocalInterface instanceof IGetInstallReferrerService ? (IGetInstallReferrerService) iInterfaceQueryLocalInterface : new Proxy(iBinder);
        }

        @Override // defpackage.dy3
        public final boolean a(int i, Parcel parcel, Parcel parcel2) {
            if (i != 1) {
                return false;
            }
            Parcelable.Creator creator = Bundle.CREATOR;
            int i2 = ky3.a;
            Bundle bundleC = c((Bundle) (parcel.readInt() == 0 ? null : (Parcelable) creator.createFromParcel(parcel)));
            parcel2.writeNoException();
            if (bundleC == null) {
                parcel2.writeInt(0);
            } else {
                parcel2.writeInt(1);
                bundleC.writeToParcel(parcel2, 1);
            }
            return true;
        }
    }

    Bundle c(Bundle bundle);
}
