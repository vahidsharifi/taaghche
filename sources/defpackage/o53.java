package defpackage;

import android.content.Context;
import android.widget.SectionIndexer;
import ir.mservices.presentation.components.stickyListHeaders.a;

/* JADX INFO: loaded from: classes3.dex */
public final class o53 extends a implements SectionIndexer {
    public SectionIndexer i;

    public o53(Context context, ff3 ff3Var) {
        super(context, ff3Var);
        this.i = (SectionIndexer) ff3Var;
    }

    @Override // android.widget.SectionIndexer
    public final int getPositionForSection(int i) {
        return this.i.getPositionForSection(i);
    }

    @Override // android.widget.SectionIndexer
    public final int getSectionForPosition(int i) {
        return this.i.getSectionForPosition(i);
    }

    @Override // android.widget.SectionIndexer
    public final Object[] getSections() {
        return this.i.getSections();
    }
}
