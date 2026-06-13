package com.radaee.reader;

import android.content.Intent;
import android.view.View;
import com.radaee.reader.PDFGLViewAct;

/* JADX INFO: loaded from: classes2.dex */
public final class f implements View.OnClickListener {
    public final /* synthetic */ PDFGLViewAct.g a;

    public f(PDFGLViewAct.g gVar) {
        this.a = gVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Intent intent = new Intent();
        intent.setClass(PDFGLViewAct.this, PDFPagesAct.class);
        PDFPagesAct.ms_tran_doc = PDFGLViewAct.this.m_doc;
        PDFGLViewAct.this.startActivityForResult(intent, 10000);
    }
}
