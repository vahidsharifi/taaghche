package com.google.android.exoplayer2;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.f;
import defpackage.b50;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class BundleListRetriever extends Binder {
    private static final int REPLY_BREAK = 2;
    private static final int REPLY_CONTINUE = 1;
    private static final int REPLY_END_OF_LIST = 0;
    private static final int SUGGESTED_MAX_IPC_SIZE;
    private final com.google.common.collect.g<Bundle> list;

    static {
        SUGGESTED_MAX_IPC_SIZE = Util.SDK_INT >= 30 ? IBinder.getSuggestedMaxIpcSizeBytes() : 65536;
    }

    public BundleListRetriever(List<Bundle> list) {
        this.list = com.google.common.collect.g.y(list);
    }

    public static com.google.common.collect.g<Bundle> getList(IBinder iBinder) {
        int i;
        defpackage.x xVar = com.google.common.collect.g.b;
        b50.c(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        int i2 = 1;
        int i3 = 0;
        int i4 = 0;
        boolean z = false;
        while (i2 != 0) {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInt(i3);
                try {
                    iBinder.transact(1, parcelObtain, parcelObtain2, 0);
                    while (true) {
                        i = parcelObtain2.readInt();
                        if (i == 1) {
                            Bundle bundle = (Bundle) Assertions.checkNotNull(parcelObtain2.readBundle());
                            bundle.getClass();
                            int i5 = i4 + 1;
                            if (objArrCopyOf.length < i5) {
                                objArrCopyOf = Arrays.copyOf(objArrCopyOf, f.b.b(objArrCopyOf.length, i5));
                            } else {
                                if (z) {
                                    objArrCopyOf = (Object[]) objArrCopyOf.clone();
                                }
                                int i6 = i4 + 1;
                                objArrCopyOf[i4] = bundle;
                                i3++;
                                i4 = i6;
                            }
                            z = false;
                            int i62 = i4 + 1;
                            objArrCopyOf[i4] = bundle;
                            i3++;
                            i4 = i62;
                        }
                    }
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    i2 = i;
                } catch (RemoteException e) {
                    throw new RuntimeException(e);
                }
            } catch (Throwable th) {
                parcelObtain2.recycle();
                parcelObtain.recycle();
                throw th;
            }
        }
        return com.google.common.collect.g.j(objArrCopyOf, i4);
    }

    @Override // android.os.Binder
    public boolean onTransact(int i, Parcel parcel, @Nullable Parcel parcel2, int i2) {
        if (i != 1) {
            return super.onTransact(i, parcel, parcel2, i2);
        }
        if (parcel2 == null) {
            return false;
        }
        int size = this.list.size();
        int i3 = parcel.readInt();
        while (i3 < size && parcel2.dataSize() < SUGGESTED_MAX_IPC_SIZE) {
            parcel2.writeInt(1);
            parcel2.writeBundle(this.list.get(i3));
            i3++;
        }
        parcel2.writeInt(i3 < size ? 2 : 0);
        return true;
    }
}
