package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import defpackage.i0;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class zzao {
    public final String a;
    public final String b;
    public final String c;
    public final long d;
    public final long e;
    public final zzar f;

    public zzao(zzfs zzfsVar, String str, String str2, String str3, long j, Bundle bundle) {
        zzar zzarVar;
        Preconditions.checkNotEmpty(str2);
        Preconditions.checkNotEmpty(str3);
        this.a = str2;
        this.b = str3;
        this.c = true == TextUtils.isEmpty(str) ? null : str;
        this.d = j;
        this.e = 0L;
        if (bundle == null || bundle.isEmpty()) {
            zzarVar = new zzar(new Bundle());
        } else {
            Bundle bundle2 = new Bundle(bundle);
            Iterator<String> it = bundle2.keySet().iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (next == null) {
                    zzfsVar.zzay().zzd().zza("Param name can't be null");
                    it.remove();
                } else {
                    Object objE = zzfsVar.zzv().e(next, bundle2.get(next));
                    if (objE == null) {
                        zzfsVar.zzay().zzk().zzb("Param value can't be null", zzfsVar.zzj().h(next));
                        it.remove();
                    } else {
                        zzfsVar.zzv().n(bundle2, next, objE);
                    }
                }
            }
            zzarVar = new zzar(bundle2);
        }
        this.f = zzarVar;
    }

    public final zzao a(zzfs zzfsVar, long j) {
        return new zzao(zzfsVar, this.c, this.a, this.b, this.d, j, this.f);
    }

    public final String toString() {
        String str = this.a;
        String str2 = this.b;
        String strValueOf = String.valueOf(this.f);
        int length = String.valueOf(str).length();
        StringBuilder sb = new StringBuilder(length + 33 + String.valueOf(str2).length() + strValueOf.length());
        i0.d(sb, "Event{appId='", str, "', name='", str2);
        sb.append("', params=");
        sb.append(strValueOf);
        sb.append('}');
        return sb.toString();
    }

    public zzao(zzfs zzfsVar, String str, String str2, String str3, long j, long j2, zzar zzarVar) {
        Preconditions.checkNotEmpty(str2);
        Preconditions.checkNotEmpty(str3);
        Preconditions.checkNotNull(zzarVar);
        this.a = str2;
        this.b = str3;
        this.c = true == TextUtils.isEmpty(str) ? null : str;
        this.d = j;
        this.e = j2;
        if (j2 != 0 && j2 > j) {
            zzfsVar.zzay().zzk().zzc("Event created with reverse previous/current timestamps. appId, name", zzei.e(str2), zzei.e(str3));
        }
        this.f = zzarVar;
    }
}
