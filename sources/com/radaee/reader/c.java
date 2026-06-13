package com.radaee.reader;

import android.content.DialogInterface;
import com.radaee.reader.GLView;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements DialogInterface.OnMultiChoiceClickListener {
    public final /* synthetic */ GLView.u a;

    public c(GLView.u uVar) {
        this.a = uVar;
    }

    @Override // android.content.DialogInterface.OnMultiChoiceClickListener
    public final void onClick(DialogInterface dialogInterface, int i, boolean z) {
        this.a.a[i] = z;
    }
}
