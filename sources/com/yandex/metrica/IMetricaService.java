package com.yandex.metrica;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public interface IMetricaService extends IInterface {
    void a(int i, Bundle bundle);

    void a(Bundle bundle);

    void b(Bundle bundle);

    void reportData(Bundle bundle);

    public static abstract class a extends Binder implements IMetricaService {
        public static final /* synthetic */ int a = 0;

        public a() {
            attachInterface(this, "com.yandex.metrica.IMetricaService");
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i == 1598968902) {
                parcel2.writeString("com.yandex.metrica.IMetricaService");
                return true;
            }
            if (i == 1) {
                parcel.enforceInterface("com.yandex.metrica.IMetricaService");
                MetricaService.c.a(parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                return true;
            }
            if (i == 2) {
                parcel.enforceInterface("com.yandex.metrica.IMetricaService");
                MetricaService.c.reportData(parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                return true;
            }
            if (i == 3) {
                parcel.enforceInterface("com.yandex.metrica.IMetricaService");
                MetricaService.c.b(parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                return true;
            }
            if (i == 4) {
                parcel.enforceInterface("com.yandex.metrica.IMetricaService");
                MetricaService.c.a(parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                return true;
            }
            if (i != 5) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface("com.yandex.metrica.IMetricaService");
            MetricaService.c.a(parcel.readInt(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
            return true;
        }

        /* JADX INFO: renamed from: com.yandex.metrica.IMetricaService$a$a, reason: collision with other inner class name */
        public static class C0114a implements IMetricaService {
            public IBinder a;

            public C0114a(IBinder iBinder) {
                this.a = iBinder;
            }

            @Override // com.yandex.metrica.IMetricaService
            public final void a(Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.yandex.metrica.IMetricaService");
                    parcelObtain.writeInt(1);
                    bundle.writeToParcel(parcelObtain, 0);
                    if (!this.a.transact(4, parcelObtain, null, 1)) {
                        int i = a.a;
                    }
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.a;
            }

            @Override // com.yandex.metrica.IMetricaService
            public final void b(Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.yandex.metrica.IMetricaService");
                    parcelObtain.writeInt(1);
                    bundle.writeToParcel(parcelObtain, 0);
                    if (!this.a.transact(3, parcelObtain, null, 1)) {
                        int i = a.a;
                    }
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.yandex.metrica.IMetricaService
            public final void reportData(Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.yandex.metrica.IMetricaService");
                    parcelObtain.writeInt(1);
                    bundle.writeToParcel(parcelObtain, 0);
                    if (!this.a.transact(2, parcelObtain, null, 1)) {
                        int i = a.a;
                    }
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.yandex.metrica.IMetricaService
            public final void a(int i, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.yandex.metrica.IMetricaService");
                    parcelObtain.writeInt(i);
                    if (bundle != null) {
                        parcelObtain.writeInt(1);
                        bundle.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!this.a.transact(5, parcelObtain, null, 1)) {
                        int i2 = a.a;
                    }
                } finally {
                    parcelObtain.recycle();
                }
            }
        }
    }
}
