package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import ir.mservices.mybook.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class xr1 extends ub1 {
    @Override // defpackage.es1, dg1.b
    public final void K0(jp jpVar, int i) {
        if (i != 1 || jpVar.isRead()) {
            super.K0(jpVar, i);
        } else {
            k3(jpVar);
            g3();
        }
    }

    @Override // defpackage.es1, defpackage.t42
    public final void N2(mc mcVar) {
    }

    @Override // defpackage.es1, defpackage.xq0
    public final View U2() {
        View view = new View(this.h);
        view.setLayoutParams(new AbsListView.LayoutParams(-1, (int) (this.h.getResources().getDimension(R.dimen.new_large_padding) - this.h.getResources().getDimension(R.dimen.new_medium_padding))));
        return view;
    }

    @Override // defpackage.es1, defpackage.xq0
    public final List<gv3> h3() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new gv3(this.h, 0, 1, 0));
        return arrayList;
    }

    @Override // defpackage.es1
    public final hq0 w3() {
        return new tp2();
    }

    @Override // defpackage.es1
    /* JADX INFO: renamed from: y3 */
    public final View V2(jp jpVar, View view, int i, int i2, ViewGroup viewGroup) {
        View viewA;
        wr1 wr1Var;
        if (view == null) {
            wr1Var = new wr1(this.h, this.P);
            viewA = wr1Var.a();
            viewA.setTag(wr1Var);
        } else {
            viewA = view;
            wr1Var = (wr1) view.getTag();
        }
        boolean z = i == 0;
        boolean z2 = i == X2() - 1;
        wr1Var.d.finishedBookDate.setText(tf3.b(jpVar.getDoneDate()));
        wr1Var.d.finishedBookTitle.setText(jpVar.getTitle());
        wr1Var.d.finishedBookSubtitle.setText(jpVar.getBookDetailsAuthorsStatement());
        if (jpVar.isAudioBook()) {
            wr1Var.d.finishedBookTitle.setMaxLines(1);
            wr1Var.d.finishedBookSubtitle.setMaxLines(1);
            wr1Var.d.finishedBookLinesPanel.getLayoutParams().height = qk2.c(112.0f, wr1Var.b);
        } else {
            wr1Var.d.finishedBookTitle.setMaxLines(2);
            wr1Var.d.finishedBookSubtitle.setMaxLines(2);
            wr1Var.d.finishedBookLinesPanel.getLayoutParams().height = qk2.c(148.0f, wr1Var.b);
        }
        wr1Var.c.b(jpVar, true);
        if (jpVar.isAudioBook() ? jpVar.areAudioFilesDownloaded() : jpVar.matchWithFilter(1)) {
            wr1Var.d.finishedBookCloud.setVisibility(8);
        } else {
            wr1Var.d.finishedBookCloud.setVisibility(0);
        }
        if (z) {
            wr1Var.d.finishedBookTopDateLine.setVisibility(4);
        } else {
            wr1Var.d.finishedBookTopDateLine.setVisibility(0);
        }
        if (z2) {
            wr1Var.d.finishedBookBottomDateLine.setVisibility(4);
        } else {
            wr1Var.d.finishedBookBottomDateLine.setVisibility(0);
        }
        return viewA;
    }
}
