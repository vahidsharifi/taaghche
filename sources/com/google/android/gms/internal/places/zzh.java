package com.google.android.gms.internal.places;

import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.data.DataBufferSafeParcelable;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.location.places.PlacesStatusCodes;

/* JADX INFO: loaded from: classes2.dex */
@ShowFirstParty
@Deprecated
public final class zzh extends DataBufferSafeParcelable<zzi> implements Result {
    public final Status d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzh(DataHolder dataHolder) {
        super(dataHolder, zzi.CREATOR);
        Status statusZzb = PlacesStatusCodes.zzb(dataHolder.getStatusCode());
        Preconditions.checkArgument(dataHolder.getStatusCode() == statusZzb.getStatusCode());
        this.d = statusZzb;
    }

    @Override // com.google.android.gms.common.api.Result
    public final Status getStatus() {
        return this.d;
    }
}
