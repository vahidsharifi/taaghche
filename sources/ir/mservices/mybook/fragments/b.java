package ir.mservices.mybook.fragments;

import android.os.Handler;
import android.text.format.DateFormat;
import android.widget.Toast;
import defpackage.au;
import defpackage.b60;
import defpackage.b72;
import defpackage.g1;
import defpackage.ly2;
import defpackage.ma0;
import defpackage.wv2;
import ir.mservices.mybook.fragments.QuoteCommentsListFragment;
import java.util.ArrayList;
import java.util.Calendar;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends b72<ly2> {
    public final /* synthetic */ QuoteCommentsListFragment a;

    public b(QuoteCommentsListFragment quoteCommentsListFragment) {
        this.a = quoteCommentsListFragment;
    }

    @Override // defpackage.b72
    public final void a(String str) {
        QuoteCommentsListFragment quoteCommentsListFragment = this.a;
        quoteCommentsListFragment.s = false;
        if (quoteCommentsListFragment.isAdded()) {
            this.a.btnReply.setEnabled(true);
            this.a.btnReply.setVisibility(0);
            this.a.txtComment.setEnabled(true);
            this.a.progressReply.setVisibility(8);
        }
        if (ma0.m(str)) {
            return;
        }
        Toast.makeText(this.a.h, str, 0).show();
    }

    @Override // defpackage.b72
    public final void b(ly2 ly2Var) {
        b60 b60Var;
        ly2 ly2Var2 = ly2Var;
        QuoteCommentsListFragment quoteCommentsListFragment = this.a;
        quoteCommentsListFragment.s = false;
        if (quoteCommentsListFragment.isAdded()) {
            this.a.btnReply.setVisibility(0);
            this.a.btnReply.setEnabled(true);
            this.a.txtComment.setEnabled(true);
            this.a.progressReply.setVisibility(8);
            this.a.txtComment.setText("");
            if (!(!this.a.q.e) || !wv2.l() || ly2Var2 == null || (b60Var = ly2Var2.comment) == null) {
                return;
            }
            QuoteCommentsListFragment.c cVar = this.a.q;
            if (cVar.c == null) {
                cVar.c = new ArrayList<>();
            }
            QuoteCommentsListFragment quoteCommentsListFragment2 = QuoteCommentsListFragment.this;
            quoteCommentsListFragment2.r.commentCount++;
            g1 g1VarD = quoteCommentsListFragment2.c.d();
            if (!ma0.m(g1VarD.nickname)) {
                b60Var.nickname = g1VarD.nickname;
            }
            if (!ma0.m(g1VarD.profileImageUri)) {
                b60Var.profileImageUri = g1VarD.profileImageUri;
            }
            au auVar = new au(DateFormat.format("yyyy/MM/dd", Calendar.getInstance().getTime()).toString());
            if (!ma0.m(auVar.c())) {
                b60Var.creationDate = auVar.c();
            }
            cVar.c.add(b60Var);
            cVar.notifyDataSetChanged();
            new Handler().post(new c(cVar));
        }
    }
}
