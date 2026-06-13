package com.google.android.gms.maps;

import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.internal.zzq;

/* JADX INFO: loaded from: classes2.dex */
public final class c0 extends zzq {
    public final /* synthetic */ GoogleMap.OnCameraMoveCanceledListener a;

    public c0(GoogleMap.OnCameraMoveCanceledListener onCameraMoveCanceledListener) {
        this.a = onCameraMoveCanceledListener;
    }

    @Override // com.google.android.gms.maps.internal.zzr
    public final void zzb() {
        this.a.onCameraMoveCanceled();
    }
}
