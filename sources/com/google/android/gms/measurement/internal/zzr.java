package com.google.android.gms.measurement.internal;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.WorkerThread;
import com.google.android.exoplayer2.text.ttml.TtmlNode;

/* JADX INFO: loaded from: classes2.dex */
public final class zzr {
    public final zzfs a;

    public zzr(zzfs zzfsVar) {
        this.a = zzfsVar;
    }

    @WorkerThread
    public final void a(String str, Bundle bundle) {
        String string;
        this.a.zzaz().zzg();
        if (this.a.zzJ()) {
            return;
        }
        if (bundle.isEmpty()) {
            string = null;
        } else {
            if (true == str.isEmpty()) {
                str = TtmlNode.TEXT_EMPHASIS_AUTO;
            }
            Uri.Builder builder = new Uri.Builder();
            builder.path(str);
            for (String str2 : bundle.keySet()) {
                builder.appendQueryParameter(str2, bundle.getString(str2));
            }
            string = builder.build().toString();
        }
        if (TextUtils.isEmpty(string)) {
            return;
        }
        this.a.zzm().t.zzb(string);
        this.a.zzm().u.zzb(this.a.zzav().currentTimeMillis());
    }

    public final boolean b() {
        return this.a.zzm().u.zza() > 0;
    }

    public final boolean c() {
        return b() && this.a.zzav().currentTimeMillis() - this.a.zzm().u.zza() > this.a.zzf().zzi(null, zzdw.zzQ);
    }
}
