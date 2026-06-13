package com.google.android.gms.internal.maps;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.maps.model.Tile;

/* JADX INFO: loaded from: classes2.dex */
public final class zzah extends zza implements zzaj {
    public zzah(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.model.internal.ITileProviderDelegate");
    }

    @Override // com.google.android.gms.internal.maps.zzaj
    public final Tile zzb(int i, int i2, int i3) {
        Parcel parcelR0 = r0();
        parcelR0.writeInt(i);
        parcelR0.writeInt(i2);
        parcelR0.writeInt(i3);
        Parcel parcelQ0 = q0(1, parcelR0);
        Tile tile = (Tile) zzc.zza(parcelQ0, Tile.CREATOR);
        parcelQ0.recycle();
        return tile;
    }
}
