package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import ir.mservices.mybook.databinding.FragmentBasePaginationBinding;
import ir.mservices.presentation.LProgressWheel;
import ir.mservices.presentation.TextView;

/* JADX INFO: loaded from: classes2.dex */
public final class wj extends AnimatorListenerAdapter {
    public final /* synthetic */ sj<Object> a;

    public wj(sj<Object> sjVar) {
        this.a = sjVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        FragmentBasePaginationBinding fragmentBasePaginationBindingU2 = this.a.U2();
        LProgressWheel lProgressWheel = fragmentBasePaginationBindingU2.progressWheel;
        kb.e(lProgressWheel, "progressWheel");
        lProgressWheel.setVisibility(8);
        RecyclerView recyclerView = fragmentBasePaginationBindingU2.recycler;
        kb.e(recyclerView, "recycler");
        recyclerView.setVisibility(0);
        TextView textView = fragmentBasePaginationBindingU2.txtTotalCount;
        kb.e(textView, "txtTotalCount");
        textView.setVisibility(0);
        FrameLayout frameLayout = fragmentBasePaginationBindingU2.centerContainer;
        kb.e(frameLayout, "centerContainer");
        frameLayout.setVisibility(8);
    }
}
