package com.radaee.util;

import android.app.Activity;
import android.os.Bundle;
import androidx.annotation.Nullable;
import com.radaee.pdf.Document;
import com.radaee.pdf.Global;
import com.radaee.view.PDFViewThumb;
import com.radaee.viewlib.R;

/* JADX INFO: loaded from: classes2.dex */
public class PDFThumbGrid extends Activity {
    public static Document mDoc;

    public class a implements PDFViewThumb.PDFThumbListener {
        public a() {
        }

        @Override // com.radaee.view.PDFViewThumb.PDFThumbListener
        public final void OnPageClicked(int i) {
            RadaeePluginCallback.getInstance().onThumbPageClick(i);
            PDFThumbGrid.this.finish();
        }
    }

    @Override // android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.thumb_grid_view);
        ((PDFThumbView) findViewById(R.id.thumb_view)).thumbOpen(mDoc, new a(), (int) (Global.thumbGridElementHeight * getResources().getDisplayMetrics().density), 3, Global.thumbGridBgColor, Global.thumbGridElementGap);
    }
}
