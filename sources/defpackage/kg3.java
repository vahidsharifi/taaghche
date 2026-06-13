package defpackage;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.exoplayer2.ui.StyledPlayerControlView;
import defpackage.dk;
import defpackage.ie2;
import defpackage.me;
import defpackage.w10;
import ir.mservices.mybook.adapters.checkInBox.CheckInTimerViewHolder;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.mybook.databinding.FragmentSharedTextBinding;
import ir.mservices.mybook.fragments.SendCommentNewFragment;
import ir.taaghche.features.search.ui.SearchHistoryView;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class kg3 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kg3(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ConstraintLayout constraintLayout;
        ConstraintLayout constraintLayout2;
        switch (this.a) {
            case 0:
                ((StyledPlayerControlView) this.b).onFullScreenButtonClicked(view);
                break;
            case 1:
                w10.a aVar = (w10.a) this.b;
                int i = CheckInTimerViewHolder.f;
                if (aVar != null) {
                    t00 t00Var = t00.this;
                    w00 w00Var = t00Var.b;
                    int i2 = w00.a0;
                    ((MainActivity) w00Var.h).H(t00Var.a.getDestination());
                }
                break;
            case 2:
                xq1 xq1Var = (xq1) this.b;
                xq1Var.y.d(new pj0(xq1Var.B.getId()));
                break;
            case 3:
                SendCommentNewFragment sendCommentNewFragment = (SendCommentNewFragment) this.b;
                sendCommentNewFragment.F = false;
                sendCommentNewFragment.f.a.edit().putBoolean("PREFS_SEND_COMMENT_HINT", false).apply();
                sendCommentNewFragment.U2();
                sendCommentNewFragment.layout3.post(new ud2(sendCommentNewFragment, 4));
                break;
            case 4:
                ((um) this.b).c();
                break;
            case 5:
                es1 es1Var = (es1) this.b;
                int i3 = es1.x0;
                es1Var.getClass();
                fs1 fs1Var = new fs1(es1Var);
                if (!wv2.l()) {
                    ((MainActivity) es1Var.h).w(fs1Var);
                } else {
                    es1Var.n3();
                    es1Var.h.M();
                }
                break;
            case 6:
                ie2 ie2Var = (ie2) this.b;
                ie2.a aVar2 = ie2.c;
                kb.f(ie2Var, "this$0");
                ie2Var.b.invoke();
                break;
            case 7:
                oa3 oa3Var = (oa3) this.b;
                int i4 = oa3.m;
                kb.f(oa3Var, "this$0");
                oa3Var.B2(oa3Var.z2().d);
                oa3Var.z2().c = !oa3Var.z2().c;
                oa3Var.A2(oa3Var.z2().c);
                FragmentSharedTextBinding fragmentSharedTextBinding = oa3Var.g;
                if (fragmentSharedTextBinding != null && (constraintLayout2 = fragmentSharedTextBinding.clQuoteRoot) != null) {
                    constraintLayout2.post(new w1(oa3Var, 5));
                }
                FragmentSharedTextBinding fragmentSharedTextBinding2 = oa3Var.g;
                if (fragmentSharedTextBinding2 != null && (constraintLayout = fragmentSharedTextBinding2.clQuoteRoot) != null) {
                    constraintLayout.requestLayout();
                    break;
                }
                break;
            case 8:
                eb3 eb3Var = (eb3) this.b;
                int i5 = eb3.d;
                kb.f(eb3Var, "this$0");
                dk.a aVar3 = eb3Var.c;
                if (aVar3 != null) {
                    aVar3.i1(eb3Var.getAdapterPosition(), view);
                }
                break;
            case 9:
                qc3 qc3Var = (qc3) this.b;
                int i6 = qc3.y;
                kb.f(qc3Var, "this$0");
                qc3Var.b();
                break;
            case 10:
                jr1 jr1Var = (jr1) this.b;
                if (!jr1Var.n.isAudioBook()) {
                    jr1Var.d.h(jr1Var.n, false, false, true, false, false, null);
                    jr1Var.d.e();
                } else {
                    pq1 pq1Var = jr1Var.e;
                    jp jpVar = jr1Var.n;
                    pq1Var.getClass();
                    kb.f(jpVar, "book");
                    pq1Var.m(jpVar, me.b.a, null);
                    jr1Var.e.j();
                }
                break;
            case 11:
                SearchHistoryView searchHistoryView = (SearchHistoryView) this.b;
                int i7 = SearchHistoryView.s;
                kb.f(searchHistoryView, "this$0");
                y31<? super View, jq3> y31Var = searchHistoryView.m;
                if (y31Var != null) {
                    kb.e(view, "v");
                    y31Var.invoke(view);
                }
                break;
            default:
                wh1.a((wh1) this.b);
                break;
        }
    }
}
