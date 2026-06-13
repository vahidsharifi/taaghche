package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import carbon.widget.LinearLayout;
import defpackage.ie2;
import ir.mservices.mybook.databinding.DialogFragmentSelectInterestBinding;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class y5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ y5(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.a) {
            case 0:
                View view = ((vt3) this.b).a;
                view.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                view.setScaleX(((Float) valueAnimator.getAnimatedValue()).floatValue());
                view.setScaleY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                yu3 yu3Var = (yu3) this.b;
                int[] iArr = yu3.p;
                yu3Var.b();
                ViewCompat.postInvalidateOnAnimation(yu3Var);
                break;
            case 2:
                ie2 ie2Var = (ie2) this.b;
                ie2.a aVar = ie2.c;
                kb.f(ie2Var, "this$0");
                Object animatedValue = valueAnimator.getAnimatedValue();
                kb.d(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                float fFloatValue = ((Float) animatedValue).floatValue();
                ie2Var.a.title.setAlpha(fFloatValue);
                ie2Var.a.retryButton.setAlpha(fFloatValue);
                break;
            default:
                DialogFragmentSelectInterestBinding dialogFragmentSelectInterestBinding = (DialogFragmentSelectInterestBinding) this.b;
                int i = g63.y;
                kb.f(dialogFragmentSelectInterestBinding, "$this_with");
                RecyclerView recyclerView = dialogFragmentSelectInterestBinding.recyclerView;
                Object animatedValue2 = valueAnimator.getAnimatedValue();
                kb.d(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
                recyclerView.setAlpha(((Float) animatedValue2).floatValue());
                LinearLayout linearLayout = dialogFragmentSelectInterestBinding.registerInterestRoot;
                Object animatedValue3 = valueAnimator.getAnimatedValue();
                kb.d(animatedValue3, "null cannot be cast to non-null type kotlin.Float");
                linearLayout.setAlpha(((Float) animatedValue3).floatValue());
                break;
        }
    }
}
