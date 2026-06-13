package defpackage;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.browser.trusted.TrustedWebActivityService;

/* JADX INFO: loaded from: classes.dex */
public interface lg1 extends IInterface {

    public static abstract class a extends Binder implements lg1 {
        public static final /* synthetic */ int a = 0;

        /* JADX INFO: renamed from: lg1$a$a, reason: collision with other inner class name */
        public static class C0159a implements lg1 {
            public IBinder a;

            public C0159a(IBinder iBinder) {
                this.a = iBinder;
            }

            @Override // defpackage.lg1
            public final int J() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("lg1");
                    this.a.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // defpackage.lg1
            public final Bundle L() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("lg1");
                    this.a.transact(7, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // defpackage.lg1
            public final Bundle P(Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("lg1");
                    parcelObtain.writeInt(1);
                    bundle.writeToParcel(parcelObtain, 0);
                    this.a.transact(6, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // defpackage.lg1
            public final void W(Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("lg1");
                    parcelObtain.writeInt(1);
                    bundle.writeToParcel(parcelObtain, 0);
                    this.a.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // defpackage.lg1
            public final Bundle Y(Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("lg1");
                    parcelObtain.writeInt(1);
                    bundle.writeToParcel(parcelObtain, 0);
                    this.a.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.a;
            }

            @Override // defpackage.lg1
            public final Bundle m() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("lg1");
                    this.a.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public a() {
            attachInterface(this, "lg1");
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i == 1598968902) {
                parcel2.writeString("lg1");
                return true;
            }
            switch (i) {
                case 2:
                    parcel.enforceInterface("lg1");
                    Bundle bundleY = ((TrustedWebActivityService.a) this).Y(parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    parcel2.writeInt(1);
                    bundleY.writeToParcel(parcel2, 1);
                    return true;
                case 3:
                    parcel.enforceInterface("lg1");
                    ((TrustedWebActivityService.a) this).W(parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 4:
                    parcel.enforceInterface("lg1");
                    TrustedWebActivityService.a aVar = (TrustedWebActivityService.a) this;
                    aVar.q0();
                    int iOnGetSmallIconId = TrustedWebActivityService.this.onGetSmallIconId();
                    parcel2.writeNoException();
                    parcel2.writeInt(iOnGetSmallIconId);
                    return true;
                case 5:
                    parcel.enforceInterface("lg1");
                    TrustedWebActivityService.a aVar2 = (TrustedWebActivityService.a) this;
                    aVar2.q0();
                    Parcelable[] parcelableArrOnGetActiveNotifications = TrustedWebActivityService.this.onGetActiveNotifications();
                    Bundle bundle = new Bundle();
                    bundle.putParcelableArray("android.support.customtabs.trusted.ACTIVE_NOTIFICATIONS", parcelableArrOnGetActiveNotifications);
                    parcel2.writeNoException();
                    parcel2.writeInt(1);
                    bundle.writeToParcel(parcel2, 1);
                    return true;
                case 6:
                    parcel.enforceInterface("lg1");
                    Bundle bundleP = ((TrustedWebActivityService.a) this).P(parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    parcel2.writeInt(1);
                    bundleP.writeToParcel(parcel2, 1);
                    return true;
                case 7:
                    parcel.enforceInterface("lg1");
                    TrustedWebActivityService.a aVar3 = (TrustedWebActivityService.a) this;
                    aVar3.q0();
                    Bundle bundleOnGetSmallIconBitmap = TrustedWebActivityService.this.onGetSmallIconBitmap();
                    parcel2.writeNoException();
                    if (bundleOnGetSmallIconBitmap != null) {
                        parcel2.writeInt(1);
                        bundleOnGetSmallIconBitmap.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }

    int J();

    Bundle L();

    Bundle P(Bundle bundle);

    void W(Bundle bundle);

    Bundle Y(Bundle bundle);

    Bundle m();
}
