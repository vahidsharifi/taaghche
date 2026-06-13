package com.google.android.gms.location.places;

import android.graphics.Bitmap;
import com.google.android.gms.common.api.Response;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class PlacePhotoResponse extends Response<PlacePhotoResult> {
    public Bitmap getBitmap() {
        return ((PlacePhotoResult) this.a).getBitmap();
    }
}
