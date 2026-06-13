package com.google.android.gms.location.places;

import androidx.annotation.Nullable;
import com.google.android.gms.common.api.DataBufferResponse;
import com.google.android.gms.common.internal.ShowFirstParty;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class PlaceLikelihoodBufferResponse extends DataBufferResponse<PlaceLikelihood, PlaceLikelihoodBuffer> {
    @Nullable
    public CharSequence getAttributions() {
        return ((PlaceLikelihoodBuffer) this.a).getAttributions();
    }

    @ShowFirstParty
    public String toString() {
        return ((PlaceLikelihoodBuffer) this.a).toString();
    }
}
