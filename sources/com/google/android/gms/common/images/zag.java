package com.google.android.gms.common.images;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.annotation.Nullable;
import defpackage.d14;

/* JADX INFO: loaded from: classes.dex */
public abstract class zag {
    public final d14 a;
    public int b;

    public zag(Uri uri, int i) {
        this.a = new d14(uri);
        this.b = i;
    }

    public abstract void a(@Nullable Drawable drawable, boolean z, boolean z2, boolean z3);

    public final void b(Context context, boolean z) {
        int i = this.b;
        a(i != 0 ? context.getResources().getDrawable(i) : null, z, false, false);
    }
}
