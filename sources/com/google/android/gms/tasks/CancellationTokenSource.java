package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import defpackage.r74;

/* JADX INFO: loaded from: classes2.dex */
public class CancellationTokenSource {
    public final r74 a = new r74();

    public void cancel() {
        this.a.a.d(null);
    }

    @NonNull
    public CancellationToken getToken() {
        return this.a;
    }
}
