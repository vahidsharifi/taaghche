package com.google.android.gms.tagmanager;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class zzfm implements zzav {
    public final /* synthetic */ TagManager zza;

    public zzfm(TagManager tagManager) {
        this.zza = tagManager;
    }

    @Override // com.google.android.gms.tagmanager.zzav
    public final void zza(Map<String, Object> map) {
        Object obj = map.get("event");
        if (obj != null) {
            TagManager.zzb(this.zza, obj.toString());
        }
    }
}
