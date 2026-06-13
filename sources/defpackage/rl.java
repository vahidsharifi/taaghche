package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.widget.ImageView;
import androidx.databinding.BindingAdapter;
import com.google.android.gms.analytics.ecommerce.Promotion;
import ir.mservices.presentation.TextView;

/* JADX INFO: loaded from: classes2.dex */
public final class rl {

    public static final class a extends AnimatorListenerAdapter {
        public final /* synthetic */ View a;

        public a(View view) {
            this.a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            this.a.setVisibility(0);
        }
    }

    @BindingAdapter({"animateLayout"})
    public static final void a(View view, boolean z) {
        kb.f(view, Promotion.ACTION_VIEW);
        if (z) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            kb.e(valueAnimatorOfFloat, "ofFloat(0f, 1f)");
            valueAnimatorOfFloat.setDuration(300L);
            valueAnimatorOfFloat.addListener(new a(view));
            valueAnimatorOfFloat.addUpdateListener(new qs(view, 5));
            valueAnimatorOfFloat.start();
        }
    }

    @BindingAdapter({"descInvitation"})
    public static final void b(TextView textView, dl1 dl1Var) {
        kb.f(textView, "<this>");
        if (dl1Var != null) {
            textView.setText(dl1Var.getDescription());
        }
    }

    @BindingAdapter({"imageInvitation"})
    public static final void c(ImageView imageView, dl1 dl1Var) {
        kb.f(imageView, "<this>");
        if (dl1Var != null) {
            qk2.f(imageView.getContext()).n(dl1Var.getImageUrl()).B(imageView);
        }
    }

    @BindingAdapter({"linkInvitation"})
    public static final void d(TextView textView, dl1 dl1Var) {
        kb.f(textView, "<this>");
        if (dl1Var != null) {
            textView.setText(dl1Var.getLink());
        }
    }

    @BindingAdapter({"titleInvitation"})
    public static final void e(TextView textView, dl1 dl1Var) {
        kb.f(textView, "<this>");
        if (dl1Var != null) {
            textView.setText(dl1Var.getTitle());
        }
    }

    @BindingAdapter({"android:visibility"})
    public static final void f(View view, boolean z) {
        kb.f(view, Promotion.ACTION_VIEW);
        view.setVisibility(z ? 0 : 8);
    }
}
