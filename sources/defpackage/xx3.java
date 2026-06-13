package defpackage;

import android.os.IBinder;
import android.os.Parcel;
import com.yandex.metrica.identifiers.impl.b;
import com.yandex.metrica.identifiers.impl.c;

/* JADX INFO: loaded from: classes2.dex */
public final class xx3 implements c {
    public IBinder a;

    public xx3(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.a;
    }

    @Override // com.yandex.metrica.identifiers.impl.c
    public final String b() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.yandex.android.advid.service.YandexAdvIdInterface");
            if (!this.a.transact(1, parcelObtain, parcelObtain2, 0)) {
                int i = b.a;
            }
            parcelObtain2.readException();
            return parcelObtain2.readString();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.yandex.metrica.identifiers.impl.c
    public final boolean d() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.yandex.android.advid.service.YandexAdvIdInterface");
            if (!this.a.transact(2, parcelObtain, parcelObtain2, 0)) {
                int i = b.a;
            }
            parcelObtain2.readException();
            return parcelObtain2.readInt() != 0;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
