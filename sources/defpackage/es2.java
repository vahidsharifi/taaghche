package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.widget.ImageView;
import ir.mservices.mybook.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
@ie0(c = "ir.mservices.mybook.dialogfragments.recommendationfeedback.RecommendationFeedbackBottomSheetFragment$setHeaderViewActions$2", f = "RecommendationFeedbackBottomSheetFragment.kt", l = {}, m = "invokeSuspend")
public final class es2 extends xh3 implements y31<x90<? super jq3>, Object> {
    public final /* synthetic */ fs2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public es2(fs2 fs2Var, x90<? super es2> x90Var) {
        super(1, x90Var);
        this.a = fs2Var;
    }

    @Override // defpackage.zi
    public final x90<jq3> create(x90<?> x90Var) {
        return new es2(this.a, x90Var);
    }

    @Override // defpackage.y31
    public final Object invoke(x90<? super jq3> x90Var) throws Throwable {
        es2 es2Var = (es2) create(x90Var);
        jq3 jq3Var = jq3.a;
        es2Var.invokeSuspend(jq3Var);
        return jq3Var;
    }

    @Override // defpackage.zi
    public final Object invokeSuspend(Object obj) throws Throwable {
        jk2.r(obj);
        fs2 fs2Var = this.a;
        int i = fs2.T;
        Dialog dialog = fs2Var.getDialog();
        if (dialog != null) {
            zp3 zp3Var = zp3.b;
            ArrayList<ImageView> arrayList = fs2Var.i;
            kb.e(arrayList, "itemsIconList");
            pk2 pk2Var = fs2Var.P;
            kb.e(pk2Var, "prefs");
            if (!pk2Var.a.getBoolean("PREFS_SHOW_RECOMMENDATION_FEATURE_DISCOVERY_FLAG", false)) {
                Context context = dialog.getContext();
                kb.e(context, "dialog.context");
                ImageView imageView = arrayList.get(0);
                kb.e(imageView, "iconList[0]");
                String string = context.getString(R.string.show_more_like_this);
                kb.e(string, "context.getString(R.string.show_more_like_this)");
                jj3 jj3VarF = zp3Var.f(imageView, string);
                ImageView imageView2 = arrayList.get(1);
                kb.e(imageView2, "iconList[1]");
                String string2 = context.getString(R.string.show_less_like_this);
                kb.e(string2, "context.getString(R.string.show_less_like_this)");
                kj3.h(dialog, jj3VarF, new ns2(dialog, zp3Var.f(imageView2, string2)));
                z6.b(pk2Var.a, "PREFS_SHOW_RECOMMENDATION_FEATURE_DISCOVERY_FLAG", true);
            }
        }
        return jq3.a;
    }
}
