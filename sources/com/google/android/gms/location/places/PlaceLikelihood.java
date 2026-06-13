package com.google.android.gms.location.places;

import com.google.android.gms.common.data.Freezable;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public interface PlaceLikelihood extends Freezable<PlaceLikelihood> {
    float getLikelihood();

    Place getPlace();
}
