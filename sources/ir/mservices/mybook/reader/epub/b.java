package ir.mservices.mybook.reader.epub;

import android.view.View;
import ir.mservices.mybook.reader.epub.EpubReaderActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements View.OnClickListener {
    public final /* synthetic */ EpubReaderActivity.k a;

    public b(EpubReaderActivity.k kVar) {
        this.a = kVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        EpubReaderActivity epubReaderActivity = EpubReaderActivity.this;
        int i = EpubReaderActivity.z0;
        epubReaderActivity.W();
    }
}
