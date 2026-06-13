package com.google.android.gms.location.places;

import com.google.android.gms.common.api.Response;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class PlacePhotoMetadataResponse extends Response<PlacePhotoMetadataResult> {
    public PlacePhotoMetadataBuffer getPhotoMetadata() {
        return ((PlacePhotoMetadataResult) this.a).getPhotoMetadata();
    }
}
