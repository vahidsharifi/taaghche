package defpackage;

import com.radaee.pdf.Document;
import com.radaee.pdf.Page;

/* JADX INFO: loaded from: classes2.dex */
public final class ma2 extends na2 {
    public long c;

    public ma2(int i, Page page, int i2) {
        super(i, i2);
        this.c = page.GetAnnot(i2).GetRef();
    }

    @Override // defpackage.na2
    public final void b(Document document) {
        Page pageGetPage = document.GetPage(this.a);
        pageGetPage.ObjsStart();
        pageGetPage.GetAnnot(this.b).RemoveFromPage();
        pageGetPage.Close();
    }

    @Override // defpackage.na2
    public final void c(Document document) {
        Page pageGetPage = document.GetPage(this.a);
        pageGetPage.ObjsStart();
        pageGetPage.AddAnnot(this.c, this.b);
        pageGetPage.Close();
    }
}
