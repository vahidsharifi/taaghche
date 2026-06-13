package defpackage;

import android.view.View;
import ir.mservices.mybook.reader.epub.EpubReaderActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class gs0 implements View.OnClickListener {
    public final /* synthetic */ EpubReaderActivity a;

    public gs0(EpubReaderActivity epubReaderActivity) {
        this.a = epubReaderActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        EpubReaderActivity epubReaderActivity = this.a;
        int i = EpubReaderActivity.z0;
        epubReaderActivity.X();
    }
}
