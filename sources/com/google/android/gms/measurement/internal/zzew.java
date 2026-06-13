package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.Preconditions;
import defpackage.cg4;

/* JADX INFO: loaded from: classes2.dex */
public final class zzew {
    public final String a;
    public boolean b;
    public String c;
    public final /* synthetic */ cg4 d;

    public zzew(cg4 cg4Var, String str, String str2) {
        this.d = cg4Var;
        Preconditions.checkNotEmpty(str);
        this.a = str;
    }

    @WorkerThread
    public final String zza() {
        if (!this.b) {
            this.b = true;
            this.c = this.d.e().getString(this.a, null);
        }
        return this.c;
    }

    @WorkerThread
    public final void zzb(String str) {
        SharedPreferences.Editor editorEdit = this.d.e().edit();
        editorEdit.putString(this.a, str);
        editorEdit.apply();
        this.c = str;
    }
}
