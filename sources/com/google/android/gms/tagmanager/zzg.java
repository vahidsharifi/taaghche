package com.google.android.gms.tagmanager;

import android.content.Context;
import android.net.Uri;
import io.adtrace.sdk.Constants;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class zzg implements zzav {
    private final Context zza;

    public zzg(Context context) {
        this.zza = context;
    }

    @Override // com.google.android.gms.tagmanager.zzav
    public final void zza(Map<String, Object> map) {
        String queryParameter;
        Object obj;
        Object obj2 = map.get("gtm.url");
        if (obj2 == null && (obj = map.get("gtm")) != null && (obj instanceof Map)) {
            obj2 = ((Map) obj).get("url");
        }
        if (obj2 == null || !(obj2 instanceof String) || (queryParameter = Uri.parse((String) obj2).getQueryParameter(Constants.REFERRER)) == null) {
            return;
        }
        zzcx.zzc(this.zza, queryParameter);
    }
}
