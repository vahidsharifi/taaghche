package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import android.util.Pair;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;
import defpackage.cg4;

/* JADX INFO: loaded from: classes2.dex */
public final class zzev {

    @VisibleForTesting
    public final String a;
    public final String b;
    public final String c;
    public final long d;
    public final /* synthetic */ cg4 e;

    public /* synthetic */ zzev(cg4 cg4Var, long j) {
        this.e = cg4Var;
        Preconditions.checkNotEmpty("health_monitor");
        Preconditions.checkArgument(j > 0);
        this.a = "health_monitor:start";
        this.b = "health_monitor:count";
        this.c = "health_monitor:value";
        this.d = j;
    }

    @WorkerThread
    public final void a() {
        this.e.zzg();
        long jCurrentTimeMillis = this.e.a.zzav().currentTimeMillis();
        SharedPreferences.Editor editorEdit = this.e.e().edit();
        editorEdit.remove(this.b);
        editorEdit.remove(this.c);
        editorEdit.putLong(this.a, jCurrentTimeMillis);
        editorEdit.apply();
    }

    @WorkerThread
    public final Pair<String, Long> zza() {
        long jAbs;
        this.e.zzg();
        this.e.zzg();
        long j = this.e.e().getLong(this.a, 0L);
        if (j == 0) {
            a();
            jAbs = 0;
        } else {
            jAbs = Math.abs(j - this.e.a.zzav().currentTimeMillis());
        }
        long j2 = this.d;
        if (jAbs < j2) {
            return null;
        }
        if (jAbs > j2 + j2) {
            a();
            return null;
        }
        String string = this.e.e().getString(this.c, null);
        long j3 = this.e.e().getLong(this.b, 0L);
        a();
        return (string == null || j3 <= 0) ? cg4.w : new Pair<>(string, Long.valueOf(j3));
    }

    @WorkerThread
    public final void zzb(String str, long j) {
        this.e.zzg();
        if (this.e.e().getLong(this.a, 0L) == 0) {
            a();
        }
        if (str == null) {
            str = "";
        }
        long j2 = this.e.e().getLong(this.b, 0L);
        if (j2 <= 0) {
            SharedPreferences.Editor editorEdit = this.e.e().edit();
            editorEdit.putString(this.c, str);
            editorEdit.putLong(this.b, 1L);
            editorEdit.apply();
            return;
        }
        long jNextLong = this.e.a.zzv().h().nextLong();
        long j3 = j2 + 1;
        long j4 = Long.MAX_VALUE / j3;
        SharedPreferences.Editor editorEdit2 = this.e.e().edit();
        if ((jNextLong & Long.MAX_VALUE) < j4) {
            editorEdit2.putString(this.c, str);
        }
        editorEdit2.putLong(this.b, j3);
        editorEdit2.apply();
    }
}
