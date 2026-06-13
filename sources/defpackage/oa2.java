package defpackage;

import com.radaee.pdf.Document;
import com.radaee.pdf.Page;

/* JADX INFO: loaded from: classes2.dex */
public final class oa2 extends na2 {
    public int c;
    public int d;
    public float[] e;
    public float[] f;

    public oa2(int i, float[] fArr, int i2, int i3, float[] fArr2) {
        super(-1, i3);
        this.e = new float[]{fArr[0], fArr[1], fArr[2], fArr[3]};
        this.f = new float[]{fArr2[0], fArr2[1], fArr2[2], fArr2[3]};
        this.c = i;
        this.d = i2;
    }

    @Override // defpackage.na2
    public final int a(int i) {
        return i == 0 ? this.c : this.d;
    }

    @Override // defpackage.na2
    public final void b(Document document) {
        int i = this.d;
        this.a = i;
        int i2 = this.c;
        if (i == i2) {
            Page pageGetPage = document.GetPage(i);
            pageGetPage.ObjsStart();
            Page.Annotation annotationGetAnnot = pageGetPage.GetAnnot(this.b);
            float[] fArr = this.f;
            annotationGetAnnot.SetRect(fArr[0], fArr[1], fArr[2], fArr[3]);
            pageGetPage.Close();
            return;
        }
        Page pageGetPage2 = document.GetPage(i2);
        Page pageGetPage3 = document.GetPage(this.d);
        pageGetPage3.ObjsStart();
        pageGetPage2.ObjsStart();
        pageGetPage2.GetAnnot(pageGetPage2.GetAnnotCount() - 1).MoveToPage(pageGetPage3, this.f);
        pageGetPage2.Close();
        pageGetPage3.Close();
    }

    @Override // defpackage.na2
    public final void c(Document document) {
        int i = this.c;
        this.a = i;
        if (i == this.d) {
            Page pageGetPage = document.GetPage(i);
            pageGetPage.ObjsStart();
            Page.Annotation annotationGetAnnot = pageGetPage.GetAnnot(this.b);
            float[] fArr = this.e;
            annotationGetAnnot.SetRect(fArr[0], fArr[1], fArr[2], fArr[3]);
            pageGetPage.Close();
            return;
        }
        Page pageGetPage2 = document.GetPage(i);
        Page pageGetPage3 = document.GetPage(this.d);
        pageGetPage3.ObjsStart();
        pageGetPage2.ObjsStart();
        pageGetPage3.GetAnnot(this.b).MoveToPage(pageGetPage2, this.e);
        this.b = pageGetPage3.GetAnnotCount();
        pageGetPage2.Close();
        pageGetPage3.Close();
    }
}
