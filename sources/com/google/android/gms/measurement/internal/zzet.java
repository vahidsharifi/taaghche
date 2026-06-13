package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.Preconditions;
import defpackage.cg4;

/* JADX INFO: loaded from: classes2.dex */
public final class zzet {
    public final String a;
    public final long b;
    public boolean c;
    public long d;
    public final /* synthetic */ cg4 e;

    public zzet(cg4 cg4Var, String str, long j) {
        this.e = cg4Var;
        Preconditions.checkNotEmpty(str);
        this.a = str;
        this.b = j;
    }

    @WorkerThread
    public final long zza() {
        if (!this.c) {
            this.c = true;
            this.d = this.e.e().getLong(this.a, this.b);
        }
        return this.d;
    }

    @WorkerThread
    public final void zzb(long j) {
        SharedPreferences.Editor editorEdit = this.e.e().edit();
        editorEdit.putLong(this.a, j);
        editorEdit.apply();
        this.d = j;
    }
}
