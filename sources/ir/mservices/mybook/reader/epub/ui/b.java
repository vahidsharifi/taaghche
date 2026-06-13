package ir.mservices.mybook.reader.epub.ui;

import android.view.View;
import defpackage.Cdo;
import defpackage.ak2;
import defpackage.e91;
import defpackage.he0;
import defpackage.ma0;
import ir.mservices.mybook.reader.epub.EpubReaderActivity;
import ir.mservices.mybook.reader.epub.ui.EpubNoteDialogFragment;
import java.util.Date;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements View.OnClickListener {
    public final /* synthetic */ EpubNoteDialogFragment a;

    public b(EpubNoteDialogFragment epubNoteDialogFragment) {
        this.a = epubNoteDialogFragment;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        e91 e91Var;
        EpubNoteDialogFragment epubNoteDialogFragment = this.a;
        EpubNoteDialogFragment.b bVar = epubNoteDialogFragment.p;
        if (bVar != null) {
            int i = epubNoteDialogFragment.j;
            String string = epubNoteDialogFragment.txtNote.getText().toString();
            EpubReaderActivity epubReaderActivity = (EpubReaderActivity) bVar;
            e91 e91Var2 = epubReaderActivity.l0;
            if (e91Var2 != null) {
                e91Var2.a(epubReaderActivity.l.j()[i]);
            }
            Cdo cdo = epubReaderActivity.k0;
            if (cdo == null && (e91Var = epubReaderActivity.l0) != null) {
                ak2 ak2VarH = e91Var.h();
                ak2 ak2VarF = epubReaderActivity.l0.f();
                Cdo cdo2 = new Cdo(epubReaderActivity.H.f.g, ak2VarH.b, ak2VarH.c, ak2VarF.b, ak2VarF.c);
                epubReaderActivity.k0 = cdo2;
                cdo2.setColorIndex(i);
                epubReaderActivity.k0.setCreationDate(new Date());
                epubReaderActivity.k0.setNote(string);
                ((he0) epubReaderActivity.d.c).e(epubReaderActivity.e0, epubReaderActivity.k0);
                epubReaderActivity.l0.u(epubReaderActivity.k0.getId());
            } else if (cdo != null && (cdo.getColorIndex() != i || ((epubReaderActivity.k0.getNote() != null && string.compareTo(epubReaderActivity.k0.getNote()) != 0) || (epubReaderActivity.k0.getNote() == null && !ma0.m(string))))) {
                epubReaderActivity.k0.setNote(string);
                epubReaderActivity.k0.setColorIndex(i);
                epubReaderActivity.l0.a(epubReaderActivity.l.j()[i]);
                ((he0) epubReaderActivity.d.c).d0(epubReaderActivity.k0);
            }
            if (epubReaderActivity.k0 != null) {
                epubReaderActivity.T(epubReaderActivity.H.d.getEpubReaderView(), epubReaderActivity.l0, epubReaderActivity.k0);
            }
            epubReaderActivity.c0.f = i;
            epubReaderActivity.f0();
        }
        this.a.w2();
    }
}
