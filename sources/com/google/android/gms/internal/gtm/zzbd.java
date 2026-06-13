package com.google.android.gms.internal.gtm;

import android.text.TextUtils;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.firebase.crashlytics.internal.common.CrashlyticsController;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
@ShowFirstParty
public final class zzbd extends com.google.android.gms.analytics.zzj<zzbd> {
    public final String toString() {
        HashMap map = new HashMap();
        map.put("description", null);
        map.put(CrashlyticsController.FIREBASE_CRASH_TYPE, Boolean.FALSE);
        return com.google.android.gms.analytics.zzj.zza(map);
    }

    @Override // com.google.android.gms.analytics.zzj
    public final /* bridge */ /* synthetic */ void zzc(com.google.android.gms.analytics.zzj zzjVar) {
        TextUtils.isEmpty(null);
    }
}
