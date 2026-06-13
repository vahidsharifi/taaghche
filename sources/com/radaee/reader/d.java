package com.radaee.reader;

import android.content.DialogInterface;
import com.radaee.reader.GLView;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements DialogInterface.OnClickListener {
    public final /* synthetic */ int[] a;
    public final /* synthetic */ GLView.u b;

    public d(GLView.u uVar, int[] iArr) {
        this.b = uVar;
        this.a = iArr;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        boolean[] zArr = this.b.a;
        zArr[i] = true;
        zArr[this.a[0]] = false;
    }
}
