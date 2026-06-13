package com.google.android.gms.maps;

import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.internal.zzam;

/* JADX INFO: loaded from: classes2.dex */
public final class o extends zzam {
    public final /* synthetic */ GoogleMap.OnMapLoadedCallback a;

    public o(GoogleMap.OnMapLoadedCallback onMapLoadedCallback) {
        this.a = onMapLoadedCallback;
    }

    @Override // com.google.android.gms.maps.internal.zzan
    public final void zzb() {
        this.a.onMapLoaded();
    }
}
