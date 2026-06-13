package com.google.android.gms.maps;

import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.internal.zzu;

/* JADX INFO: loaded from: classes2.dex */
public final class a0 extends zzu {
    public final /* synthetic */ GoogleMap.OnCameraMoveStartedListener a;

    public a0(GoogleMap.OnCameraMoveStartedListener onCameraMoveStartedListener) {
        this.a = onCameraMoveStartedListener;
    }

    @Override // com.google.android.gms.maps.internal.zzv
    public final void zzb(int i) {
        this.a.onCameraMoveStarted(i);
    }
}
