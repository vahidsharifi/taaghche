package com.google.android.gms.location.places;

import androidx.annotation.Nullable;
import com.google.android.gms.common.api.DataBufferResponse;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class PlaceBufferResponse extends DataBufferResponse<Place, PlaceBuffer> {
    @Nullable
    public CharSequence getAttributions() {
        return ((PlaceBuffer) this.a).getAttributions();
    }
}
