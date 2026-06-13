package com.google.android.gms.maps;

import com.google.android.gms.internal.maps.zzl;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.internal.zzw;
import com.google.android.gms.maps.model.Circle;

/* JADX INFO: loaded from: classes2.dex */
public final class t extends zzw {
    public final /* synthetic */ GoogleMap.OnCircleClickListener a;

    public t(GoogleMap.OnCircleClickListener onCircleClickListener) {
        this.a = onCircleClickListener;
    }

    @Override // com.google.android.gms.maps.internal.zzx
    public final void zzb(zzl zzlVar) {
        this.a.onCircleClick(new Circle(zzlVar));
    }
}
