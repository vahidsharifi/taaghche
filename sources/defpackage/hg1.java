package defpackage;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import defpackage.ag1;

/* JADX INFO: loaded from: classes.dex */
public interface hg1 extends IInterface {

    public static abstract class a extends Binder implements hg1 {
        public static final /* synthetic */ int a = 0;

        /* JADX INFO: renamed from: hg1$a$a, reason: collision with other inner class name */
        public static class C0138a implements hg1 {
            public IBinder a;

            public C0138a(IBinder iBinder) {
                this.a = iBinder;
            }

            @Override // defpackage.hg1
            public final void Z(ag1 ag1Var, String str, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("hg1");
                    parcelObtain.writeStrongBinder(ag1Var != null ? ag1Var.asBinder() : null);
                    parcelObtain.writeString(str);
                    if (bundle != null) {
                        parcelObtain.writeInt(1);
                        bundle.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    this.a.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.a;
            }

            @Override // defpackage.hg1
            public final void l0(ag1 ag1Var, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("hg1");
                    parcelObtain.writeStrongBinder(ag1Var != null ? ag1Var.asBinder() : null);
                    if (bundle != null) {
                        parcelObtain.writeInt(1);
                        bundle.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    this.a.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public a() {
            attachInterface(this, "hg1");
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i == 2) {
                parcel.enforceInterface("hg1");
                ag1.a.q0(parcel.readStrongBinder()).j0(parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                parcel2.writeNoException();
                return true;
            }
            if (i != 3) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString("hg1");
                return true;
            }
            parcel.enforceInterface("hg1");
            ag1.a.q0(parcel.readStrongBinder()).onPostMessage(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
            parcel2.writeNoException();
            return true;
        }
    }

    void Z(ag1 ag1Var, String str, Bundle bundle);

    void l0(ag1 ag1Var, Bundle bundle);
}
