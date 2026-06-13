package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;
import androidx.paging.CombinedLoadStates;
import androidx.paging.LoadState;
import androidx.recyclerview.widget.RecyclerView;
import ir.mservices.mybook.databinding.FragmentBasePaginationBinding;
import ir.mservices.presentation.LProgressWheel;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.components.CustomSwipeResfresh;

/* JADX INFO: loaded from: classes2.dex */
public final class vj extends fp1 implements y31<CombinedLoadStates, jq3> {
    public final /* synthetic */ sj<Object> a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vj(sj<Object> sjVar) {
        super(1);
        this.a = sjVar;
    }

    @Override // defpackage.y31
    public final jq3 invoke(CombinedLoadStates combinedLoadStates) {
        CombinedLoadStates combinedLoadStates2 = combinedLoadStates;
        kb.f(combinedLoadStates2, "loadStates");
        boolean endOfPaginationReached = combinedLoadStates2.getSource().getAppend().getEndOfPaginationReached();
        int itemCount = this.a.V2().getItemCount();
        LoadState refresh = combinedLoadStates2.getSource().getRefresh();
        if (refresh instanceof LoadState.Loading) {
            sj<Object> sjVar = this.a;
            CustomSwipeResfresh customSwipeResfresh = sjVar.U2().swipeRefresh;
            kb.e(customSwipeResfresh, "binding.swipeRefresh");
            customSwipeResfresh.setVisibility(0);
            sjVar.T2().f.setValue(0);
            FragmentBasePaginationBinding fragmentBasePaginationBindingU2 = sjVar.U2();
            LProgressWheel lProgressWheel = fragmentBasePaginationBindingU2.progressWheel;
            kb.e(lProgressWheel, "progressWheel");
            lProgressWheel.setVisibility(0);
            RecyclerView recyclerView = fragmentBasePaginationBindingU2.recycler;
            kb.e(recyclerView, "recycler");
            recyclerView.setVisibility(8);
            TextView textView = fragmentBasePaginationBindingU2.txtTotalCount;
            kb.e(textView, "txtTotalCount");
            textView.setVisibility(8);
            FrameLayout frameLayout = fragmentBasePaginationBindingU2.centerContainer;
            kb.e(frameLayout, "centerContainer");
            frameLayout.setVisibility(8);
            sjVar.r = false;
            sjVar.s = false;
        } else if (refresh instanceof LoadState.NotLoading) {
            this.a.T2().f.setValue(8);
            if (endOfPaginationReached && itemCount < 1) {
                sj<Object> sjVar2 = this.a;
                FragmentBasePaginationBinding fragmentBasePaginationBindingU22 = sjVar2.U2();
                LProgressWheel lProgressWheel2 = fragmentBasePaginationBindingU22.progressWheel;
                kb.e(lProgressWheel2, "progressWheel");
                lProgressWheel2.setVisibility(8);
                RecyclerView recyclerView2 = fragmentBasePaginationBindingU22.recycler;
                kb.e(recyclerView2, "recycler");
                recyclerView2.setVisibility(8);
                TextView textView2 = fragmentBasePaginationBindingU22.txtTotalCount;
                kb.e(textView2, "txtTotalCount");
                textView2.setVisibility(8);
                FrameLayout frameLayout2 = fragmentBasePaginationBindingU22.centerContainer;
                kb.e(frameLayout2, "centerContainer");
                frameLayout2.setVisibility(0);
                sjVar2.Q2();
                sjVar2.s = true;
            } else if (itemCount >= 1) {
                sj<Object> sjVar3 = this.a;
                RecyclerView recyclerView3 = sjVar3.U2().recycler;
                kb.e(recyclerView3, "binding.recycler");
                if (!(recyclerView3.getVisibility() == 0)) {
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    valueAnimatorOfFloat.addListener(new wj(sjVar3));
                    valueAnimatorOfFloat.addUpdateListener(new e6(sjVar3, 2));
                    valueAnimatorOfFloat.setDuration(300L);
                    valueAnimatorOfFloat.start();
                }
                sjVar3.s = false;
            }
            this.a.r = true;
        } else if (refresh instanceof LoadState.Error) {
            this.a.T2().f.setValue(8);
            sj<Object> sjVar4 = this.a;
            sjVar4.r = false;
            sjVar4.c3();
            sjVar4.Y2();
            View root = sjVar4.X2().getRoot();
            kb.e(root, "noConnectionBinding.root");
            sjVar4.P2(root);
            LProgressWheel lProgressWheel3 = sjVar4.U2().progressWheel;
            kb.e(lProgressWheel3, "binding.progressWheel");
            lProgressWheel3.setVisibility(8);
        }
        return jq3.a;
    }
}
