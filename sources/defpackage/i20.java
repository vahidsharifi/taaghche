package defpackage;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import defpackage.fj2;
import defpackage.k20;
import defpackage.oh2;
import ir.mservices.mybook.R;
import ir.mservices.mybook.dialogfragments.recommendationfeedback.RecommendationFeedbackBottomSheetViewModel;
import ir.mservices.mybook.reader.epub.ui.EpubNoteDialogFragment;
import ir.mservices.mybook.readingtime.viewmodel.ReadingDeskViewModel;
import ir.taaghche.dataprovider.data.response.CoreUrlResponse;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i20 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i20(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = 1;
        switch (this.a) {
            case 0:
                k20.a aVar = ((k20) this.b).a0;
                if (aVar != null) {
                    aVar.onDismiss();
                    return;
                }
                return;
            case 1:
                lp0 lp0Var = (lp0) this.b;
                int i2 = lp0.s;
                lp0Var.h.Q(lp0Var.getResources().getString(R.string.delete_category_title), lp0Var.getResources().getString(R.string.delete_user_category), lp0Var.getResources().getString(R.string.cancel), new kz0(lp0Var, i));
                return;
            case 2:
                fs2 fs2Var = (fs2) this.b;
                int i3 = fs2.T;
                kb.f(fs2Var, "this$0");
                RecommendationFeedbackBottomSheetViewModel recommendationFeedbackBottomSheetViewModelK2 = fs2Var.K2();
                int id = fs2Var.O.getId();
                recommendationFeedbackBottomSheetViewModelK2.getClass();
                recommendationFeedbackBottomSheetViewModelK2.c(id, true, fs2Var);
                int i4 = fs2Var.K2().d.d().id;
                int id2 = fs2Var.O.getId();
                String type = fs2Var.O.getType();
                ks2 ks2Var = je0.b;
                if (ks2Var != null) {
                    Bundle bundle = new Bundle();
                    bundle.putInt("keyBookSuggestMoreUserId", i4);
                    bundle.putInt("keyBookSuggestMoreBookId", id2);
                    bundle.putString("keyBookSuggestMoreBookType", type);
                    ks2Var.c("tg_book_suggest_more", bundle);
                }
                Toast.makeText(fs2Var.getContext(), fs2Var.getString(R.string.recommendation_feedback_toast_message), 0).show();
                return;
            case 3:
                mw3 mw3Var = (mw3) this.b;
                int i5 = mw3.L;
                mw3Var.a();
                return;
            case 4:
                w00 w00Var = (w00) this.b;
                int i6 = w00.a0;
                w00Var.getClass();
                Intent intent = new Intent();
                intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
                intent.setData(Uri.fromParts("package", w00Var.h.getPackageName(), null));
                w00Var.h.startActivity(intent);
                return;
            case 5:
                ((as1) this.b).N0.toggle();
                return;
            case 6:
                EpubNoteDialogFragment epubNoteDialogFragment = (EpubNoteDialogFragment) this.b;
                int i7 = EpubNoteDialogFragment.y;
                epubNoteDialogFragment.w2();
                return;
            case 7:
                qj0 qj0Var = (qj0) this.b;
                int i8 = qj0.m;
                kb.f(qj0Var, "this$0");
                qj0Var.dismissAllowingStateLoss();
                return;
            case 8:
                ck0 ck0Var = (ck0) this.b;
                int i9 = ck0.z;
                kb.f(ck0Var, "this$0");
                if (!wv2.m()) {
                    ck0Var.d.g0(ck0Var.i);
                    return;
                }
                ck0Var.d.W();
                ck0Var.o = ck0Var.c.k.b(c61.class).a(new bk0(ck0Var));
                ReadingDeskViewModel readingDeskViewModel = ck0Var.c;
                jp jpVar = ck0Var.j;
                if (jpVar != null) {
                    readingDeskViewModel.g(jpVar);
                    return;
                } else {
                    kb.m("item");
                    throw null;
                }
            case 9:
                dz2 dz2Var = (dz2) this.b;
                int i10 = dz2.y;
                kb.f(dz2Var, "this$0");
                CoreUrlResponse coreUrlResponseG = dz2Var.c.g();
                Boolean bool = coreUrlResponseG.rooyeshWebview;
                kb.e(bool, "urlResponse.rooyeshWebview");
                String strB = wv2.b(bool.booleanValue(), coreUrlResponseG.rooyeshUrl, dz2Var.c.i());
                Boolean bool2 = coreUrlResponseG.rooyeshWebview;
                kb.e(bool2, "urlResponse.rooyeshWebview");
                if (!bool2.booleanValue()) {
                    rt0 rt0Var = dz2Var.p;
                    kb.e(strB, "url");
                    rt0Var.d(new ow0(strB));
                    return;
                }
                cw3 cw3Var = new cw3();
                kb.e(strB, "url");
                Bundle bundle2 = new Bundle();
                bundle2.putInt("BUNDLE_KEY_TYPE", 1);
                bundle2.putString("URL", strB);
                cw3Var.setArguments(bundle2);
                dz2Var.h.V(cw3Var);
                return;
            case 10:
                fj2 fj2Var = (fj2) this.b;
                int i11 = fj2.m;
                kb.f(fj2Var, "this$0");
                fj2.a aVar2 = fj2Var.i;
                if (aVar2 != null) {
                    aVar2.j1(fj2Var);
                    return;
                } else {
                    kb.m("callback");
                    throw null;
                }
            default:
                oh2 oh2Var = (oh2) this.b;
                oh2.a aVar3 = oh2.H;
                kb.f(oh2Var, "this$0");
                oh2Var.o3();
                return;
        }
    }
}
