package com.radaee.reader;

import android.content.Intent;
import android.view.View;
import com.radaee.reader.PDFViewAct;

/* JADX INFO: loaded from: classes2.dex */
public final class g implements View.OnClickListener {
    public final /* synthetic */ PDFViewAct.h a;

    public g(PDFViewAct.h hVar) {
        this.a = hVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Intent intent = new Intent();
        intent.setClass(PDFViewAct.this, PDFPagesAct.class);
        PDFPagesAct.ms_tran_doc = PDFViewAct.this.m_doc;
        PDFViewAct.this.startActivityForResult(intent, 10000);
    }
}
