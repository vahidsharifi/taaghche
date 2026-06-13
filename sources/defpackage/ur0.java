package defpackage;

import android.view.View;
import android.widget.AdapterView;
import ir.mservices.mybook.reader.epub.EpubReaderActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class ur0 implements AdapterView.OnItemSelectedListener {
    public boolean a = true;
    public final /* synthetic */ EpubReaderActivity b;

    public ur0(EpubReaderActivity epubReaderActivity) {
        this.b = epubReaderActivity;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
        String str;
        if (this.a) {
            this.a = false;
            return;
        }
        EpubReaderActivity epubReaderActivity = this.b;
        if (epubReaderActivity.C == null) {
            epubReaderActivity.C = epubReaderActivity.H.f;
        }
        epubReaderActivity.H.g(epubReaderActivity.C);
        EpubReaderActivity epubReaderActivity2 = this.b;
        int i2 = z11.e;
        switch (i) {
            case 1:
                str = "Nazanintar";
                break;
            case 2:
                str = "Zar";
                break;
            case 3:
                str = "Badr";
                break;
            case 4:
                str = "Mitra";
                break;
            case 5:
                str = "Roya";
                break;
            case 6:
                str = "Traffic";
                break;
            case 7:
                str = "Yaqout";
                break;
            case 8:
                str = "AdobeArabic";
                break;
            default:
                str = "NazanintarEpub";
                break;
        }
        epubReaderActivity2.r = str;
        epubReaderActivity2.c0.d = str;
        epubReaderActivity2.s = true;
        epubReaderActivity2.D.b(epubReaderActivity2, str);
        epubReaderActivity2.F.d(epubReaderActivity2.E);
        epubReaderActivity2.G.d(epubReaderActivity2.E);
        epubReaderActivity2.H.f();
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView<?> adapterView) {
    }
}
