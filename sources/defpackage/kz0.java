package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import androidx.core.app.ActivityCompat;
import carbon.widget.FloatingActionButton;
import defpackage.fj2;
import defpackage.oh2;
import defpackage.xq1;
import ir.mservices.mybook.R;
import ir.mservices.mybook.dialogfragments.recommendationfeedback.RecommendationFeedbackBottomSheetViewModel;
import ir.mservices.mybook.reader.epub.ui.EpubNoteDialogFragment;
import ir.mservices.mybook.readingtime.viewmodel.ReadingDeskViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class kz0 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kz0(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = 0;
        switch (this.a) {
            case 0:
                ((FloatingActionButton) this.b).P.b();
                return;
            case 1:
                lp0 lp0Var = (lp0) this.b;
                int i2 = lp0.s;
                lp0Var.h.W();
                lp0Var.r.b.O(lp0Var.p.getId(), new kp0(lp0Var));
                return;
            case 2:
                xq1.h hVar = (xq1.h) this.b;
                hVar.y.Q(hVar.getResources().getString(R.string.remove_book_files_confirm), hVar.getResources().getString(R.string.remove), hVar.getResources().getString(R.string.cancel), new br1(hVar, i));
                return;
            case 3:
                fs2 fs2Var = (fs2) this.b;
                int i3 = fs2.T;
                kb.f(fs2Var, "this$0");
                RecommendationFeedbackBottomSheetViewModel recommendationFeedbackBottomSheetViewModelK2 = fs2Var.K2();
                int id = fs2Var.O.getId();
                recommendationFeedbackBottomSheetViewModelK2.getClass();
                recommendationFeedbackBottomSheetViewModelK2.c(id, false, fs2Var);
                int i4 = fs2Var.K2().d.d().id;
                int id2 = fs2Var.O.getId();
                String type = fs2Var.O.getType();
                ks2 ks2Var = je0.b;
                if (ks2Var != null) {
                    Bundle bundle = new Bundle();
                    bundle.putInt("keyBookSuggestLessUserId", i4);
                    bundle.putInt("keyBookSuggestLessBookId", id2);
                    bundle.putString("keyBookSuggestLessBookType", type);
                    ks2Var.c("tg_book_suggest_less", bundle);
                }
                Toast.makeText(fs2Var.getContext(), fs2Var.getString(R.string.recommendation_feedback_toast_message), 0).show();
                return;
            case 4:
                mw3 mw3Var = (mw3) this.b;
                int i5 = mw3.L;
                mw3Var.a();
                return;
            case 5:
                w00 w00Var = (w00) this.b;
                int i6 = w00.a0;
                ActivityCompat.requestPermissions(w00Var.h, w00Var.P, 1115);
                return;
            case 6:
                as1 as1Var = (as1) this.b;
                int i7 = as1.T0;
                as1Var.getClass();
                kr1 kr1Var = ic.b;
                if (kr1Var != null) {
                    kr1Var.c("lb_click_shelves", null);
                }
                as1Var.h.V(new a92());
                return;
            case 7:
                EpubNoteDialogFragment epubNoteDialogFragment = (EpubNoteDialogFragment) this.b;
                int i8 = EpubNoteDialogFragment.y;
                epubNoteDialogFragment.w2();
                return;
            case 8:
                qj0 qj0Var = (qj0) this.b;
                int i9 = qj0.m;
                kb.f(qj0Var, "this$0");
                ((ReadingDeskViewModel) qj0Var.j.getValue()).j(qj0Var.g, qj0Var.h, false);
                qj0Var.dismissAllowingStateLoss();
                return;
            case 9:
                ck0 ck0Var = (ck0) this.b;
                int i10 = ck0.z;
                kb.f(ck0Var, "this$0");
                int i11 = ck0Var.c.i.d().id;
                jp jpVar = ck0Var.j;
                if (jpVar == null) {
                    kb.m("item");
                    throw null;
                }
                kx0.e(i11, jpVar.getId());
                yj0 yj0Var = new yj0(ck0Var, null);
                fi0 fi0Var = ql0.a;
                m80.f(ic.b(lz1.a), null, 0, new gj0(60L, yj0Var, null), 3);
                return;
            case 10:
                fj2 fj2Var = (fj2) this.b;
                int i12 = fj2.m;
                kb.f(fj2Var, "this$0");
                fj2.a aVar = fj2Var.i;
                if (aVar != null) {
                    aVar.e(fj2Var);
                    return;
                } else {
                    kb.m("callback");
                    throw null;
                }
            default:
                oh2 oh2Var = (oh2) this.b;
                oh2.a aVar2 = oh2.H;
                kb.f(oh2Var, "this$0");
                oh2Var.p3();
                return;
        }
    }
}
