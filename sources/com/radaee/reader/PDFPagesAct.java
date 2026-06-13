package com.radaee.reader;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import com.radaee.pdf.Document;
import com.radaee.util.PDFPageGridView;
import com.radaee.viewlib.R;

/* JADX INFO: loaded from: classes2.dex */
public class PDFPagesAct extends Activity {
    public static Document ms_tran_doc;
    private Document m_doc;
    private PDFPageGridView m_view;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PDFPagesAct.this.finish();
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (!PDFPagesAct.this.m_view.PDFIsModified()) {
                PDFPagesAct.this.finish();
                return;
            }
            Intent intent = new Intent();
            boolean[] zArrPDFGetRemoval = PDFPagesAct.this.m_view.PDFGetRemoval();
            int[] iArrPDFGetRotate = PDFPagesAct.this.m_view.PDFGetRotate();
            intent.putExtra("removal", zArrPDFGetRemoval);
            intent.putExtra("rotate", iArrPDFGetRotate);
            PDFPagesAct.this.setResult(1, intent);
            PDFPagesAct.this.finish();
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.m_doc = ms_tran_doc;
        ms_tran_doc = null;
        setContentView(R.layout.pdf_pages);
        PDFPageGridView pDFPageGridView = (PDFPageGridView) findViewById(R.id.vw_pages);
        this.m_view = pDFPageGridView;
        pDFPageGridView.PDFOpen(this.m_doc);
        setResult(0);
        ((ImageView) findViewById(R.id.btn_back)).setOnClickListener(new a());
        ((ImageView) findViewById(R.id.btn_ok)).setOnClickListener(new b());
    }

    @Override // android.app.Activity
    public void onDestroy() {
        this.m_view.PDFClose();
        super.onDestroy();
    }
}
