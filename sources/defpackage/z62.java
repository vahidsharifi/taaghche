package defpackage;

import android.graphics.Canvas;
import android.os.Handler;
import com.radaee.pdf.Document;
import com.radaee.pdf.Global;
import com.radaee.pdf.Page;
import com.radaee.util.PDFThumbView;
import com.radaee.view.ILayoutView;
import com.radaee.view.PDFViewThumb;
import io.realm.l;
import ir.mservices.mybook.R;
import ir.mservices.mybook.reader.pdf.NewPDFReaderActivity;
import ir.mservices.mybook.reader.pdf.layout.MyPDFLayoutView;

/* JADX INFO: loaded from: classes2.dex */
public final class z62 implements ILayoutView.PDFLayoutListener, PDFViewThumb.PDFThumbListener {
    public static int e;
    public MyPDFLayoutView a;
    public PDFThumbView b;
    public NewPDFReaderActivity c;
    public int d = 0;

    public class a implements Runnable {
        public final /* synthetic */ int a;
        public final /* synthetic */ int b;

        public a(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            z62.this.c(this.a);
            z62 z62Var = z62.this;
            int i = z62Var.d + 1;
            int i2 = this.a;
            if (i != i2) {
                z62Var.e(i2, this.b + 1);
            }
        }
    }

    public z62(MyPDFLayoutView myPDFLayoutView, PDFThumbView pDFThumbView, Document document, boolean z, int i, NewPDFReaderActivity newPDFReaderActivity) {
        int i2;
        boolean z2;
        this.c = newPDFReaderActivity;
        this.a = myPDFLayoutView;
        this.b = pDFThumbView;
        try {
            i2 = newPDFReaderActivity.getSharedPreferences("ReaderOptions", 0).getInt("defaultView", 0);
        } catch (Exception unused) {
            i2 = 0;
        }
        Global.def_view = i2;
        try {
            z2 = newPDFReaderActivity.getSharedPreferences("ReaderOptions", 0).getBoolean("darkMode", false);
        } catch (Exception unused2) {
            z2 = false;
        }
        Global.dark_mode = z2;
        Global.debug_mode = false;
        document.SetCache(String.format("%s/temp%08x.dat", Global.tmp_path, Integer.valueOf(e)));
        e++;
        this.a.a(document, z, this, this, newPDFReaderActivity);
        this.b.thumbOpen(this.a.PDFGetDoc(), this, z);
        e(i, 1);
    }

    @Override // com.radaee.view.ILayoutView.PDFLayoutListener
    public final void OnPDFAnnotTapped(int i, Page.Annotation annotation) {
        Page pageGetPage = this.a.PDFGetDoc().GetPage(i);
        if (pageGetPage == null || annotation == null) {
            return;
        }
        pageGetPage.ObjsStart();
        int iGetDest = annotation.GetDest();
        if (iGetDest >= 0) {
            this.a.PDFGotoPage(iGetDest);
        }
        pageGetPage.Close();
    }

    @Override // com.radaee.view.ILayoutView.PDFLayoutListener
    public final void OnPDFBlankTapped() {
        NewPDFReaderActivity newPDFReaderActivity = this.c;
        if (newPDFReaderActivity.searchPanel.getVisibility() == 0) {
            newPDFReaderActivity.searchPanel.p();
        } else {
            newPDFReaderActivity.K(true);
        }
    }

    @Override // com.radaee.view.ILayoutView.PDFLayoutListener
    public final boolean OnPDFDoubleTapped(float f, float f2) {
        return false;
    }

    @Override // com.radaee.view.ILayoutView.PDFLayoutListener
    public final void OnPDFLongPressed(float f, float f2) {
    }

    @Override // com.radaee.view.ILayoutView.PDFLayoutListener
    public final void OnPDFOpen3D(String str) {
    }

    @Override // com.radaee.view.ILayoutView.PDFLayoutListener
    public final void OnPDFOpenAttachment(String str) {
    }

    @Override // com.radaee.view.ILayoutView.PDFLayoutListener
    public final void OnPDFOpenJS(String str) {
    }

    @Override // com.radaee.view.ILayoutView.PDFLayoutListener
    public final void OnPDFOpenMovie(String str) {
    }

    @Override // com.radaee.view.ILayoutView.PDFLayoutListener
    public final void OnPDFOpenSound(int[] iArr, String str) {
    }

    @Override // com.radaee.view.ILayoutView.PDFLayoutListener
    public final void OnPDFOpenURI(String str) {
    }

    @Override // com.radaee.view.ILayoutView.PDFLayoutListener
    public final void OnPDFPageChanged(int i) {
        boolean z;
        this.d = i;
        PDFThumbView pDFThumbView = this.b;
        if (pDFThumbView != null) {
            pDFThumbView.thumbGotoPage(i);
        }
        NewPDFReaderActivity newPDFReaderActivity = this.c;
        newPDFReaderActivity.pageCount.setText(tf3.b(String.format("%d %s %d", Integer.valueOf(newPDFReaderActivity.p.d + 1), newPDFReaderActivity.getResources().getString(R.string.from), Integer.valueOf(newPDFReaderActivity.p.b()))));
        dg1 dg1Var = newPDFReaderActivity.d.c;
        zn znVar = newPDFReaderActivity.j;
        int i2 = newPDFReaderActivity.p.d + 1;
        he0 he0Var = (he0) dg1Var;
        synchronized (he0Var) {
            l lVarB = he0Var.a.b();
            try {
                vr2 vr2VarM0 = lVarB.m0(zn.class);
                vr2VarM0.h("id", Integer.valueOf(znVar.getId()));
                vr2VarM0.h(zn.COL_PAGE_LINK_QUERY, Integer.valueOf(i2));
                z = vr2VarM0.d() > 0;
                lVarB.close();
            } catch (Throwable th) {
                if (lVarB != null) {
                    try {
                        lVarB.close();
                    } catch (Throwable unused) {
                    }
                }
                throw th;
            }
        }
        newPDFReaderActivity.k = z;
        newPDFReaderActivity.G();
    }

    @Override // com.radaee.view.ILayoutView.PDFLayoutListener
    public final void OnPDFPageDisplayed(Canvas canvas, ILayoutView.IVPage iVPage) {
    }

    @Override // com.radaee.view.ILayoutView.PDFLayoutListener
    public final void OnPDFPageModified(int i) {
    }

    @Override // com.radaee.view.ILayoutView.PDFLayoutListener
    public final void OnPDFPageRendered(ILayoutView.IVPage iVPage) {
    }

    @Override // com.radaee.view.ILayoutView.PDFLayoutListener
    public final void OnPDFSearchFinished(boolean z) {
    }

    @Override // com.radaee.view.ILayoutView.PDFLayoutListener
    public final void OnPDFSelectEnd(String str) {
    }

    @Override // com.radaee.view.ILayoutView.PDFLayoutListener
    public final void OnPDFZoomEnd() {
    }

    @Override // com.radaee.view.ILayoutView.PDFLayoutListener
    public final void OnPDFZoomStart() {
    }

    @Override // com.radaee.view.PDFViewThumb.PDFThumbListener
    public final void OnPageClicked(int i) {
        c(i + 1);
    }

    public final void a(String str, int i) {
        if (str == null) {
            this.a.PDFFind(i);
        } else {
            if (str.length() == 0) {
                return;
            }
            this.a.PDFFindEnd();
            this.a.PDFFindStart(str, false, false);
            this.a.PDFFind(i);
        }
    }

    public final int b() {
        return this.a.PDFGetDoc().GetPageCount();
    }

    public final void c(int i) {
        int iB = i - 1;
        if (iB < 0) {
            iB = 0;
        } else if (iB >= b()) {
            iB = b() - 1;
        }
        try {
            this.a.PDFGotoPage(iB);
        } catch (Exception unused) {
        }
    }

    public final boolean d(int i) {
        if (i != 1 && i != 0 && i != 6) {
            return false;
        }
        int i2 = this.d + 1;
        Global.def_view = i;
        this.a.PDFSetView(i);
        c(i2);
        return true;
    }

    public final void e(int i, int i2) {
        if (i != 0 && i2 <= 5) {
            new Handler().postDelayed(new a(i, i2), 0L);
        }
    }
}
