package com.google.android.gms.location.places;

import androidx.annotation.Nullable;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.data.AbstractDataBuffer;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.location.places.internal.zzar;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class PlaceBuffer extends AbstractDataBuffer<Place> implements Result {
    public final Status b;
    public final String c;

    public PlaceBuffer(DataHolder dataHolder) {
        super(dataHolder);
        this.b = PlacesStatusCodes.zzb(dataHolder.getStatusCode());
        if (dataHolder.getMetadata() != null) {
            this.c = dataHolder.getMetadata().getString("com.google.android.gms.location.places.PlaceBuffer.ATTRIBUTIONS_EXTRA_KEY");
        } else {
            this.c = null;
        }
    }

    @Override // com.google.android.gms.common.data.AbstractDataBuffer, com.google.android.gms.common.data.DataBuffer
    public Place get(int i) {
        return new zzar(this.a, i);
    }

    @Nullable
    public CharSequence getAttributions() {
        return this.c;
    }

    @Override // com.google.android.gms.common.api.Result
    public Status getStatus() {
        return this.b;
    }
}
