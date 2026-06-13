package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.zx2;
import ir.mservices.mybook.R;
import ir.mservices.mybook.databinding.DialogFragmentSelectInterestBinding;
import ir.mservices.mybook.selectgenre.SelectGenreDialogFragment$configureData$3$1;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class j63 extends fp1 implements y31<zx2<? extends y51>, jq3> {
    public final /* synthetic */ g63 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j63(g63 g63Var) {
        super(1);
        this.a = g63Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v2, types: [ir.mservices.mybook.selectgenre.SelectGenreDialogFragment$configureData$3$1] */
    @Override // defpackage.y31
    public final jq3 invoke(zx2<? extends y51> zx2Var) {
        zx2<? extends y51> zx2Var2 = zx2Var;
        kb.f(zx2Var2, "genreResponse");
        if (zx2Var2 instanceof zx2.c) {
            g63 g63Var = this.a;
            y51 y51Var = (y51) ((zx2.c) zx2Var2).a;
            g63Var.j = y51Var;
            if (y51Var == null) {
                kb.m("response");
                throw null;
            }
            int i = 1;
            if (!((ArrayList) g63Var.y2().b(y51Var)).isEmpty()) {
                DialogFragmentSelectInterestBinding dialogFragmentSelectInterestBinding = g63Var.k;
                if (dialogFragmentSelectInterestBinding == null) {
                    kb.m("binding");
                    throw null;
                }
                dialogFragmentSelectInterestBinding.registerInterest.setEnabled(true);
                g63Var.p = true;
            }
            MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
            mutableLiveData.observe(g63Var.getViewLifecycleOwner(), new t0(g63Var, i));
            DialogFragmentSelectInterestBinding dialogFragmentSelectInterestBinding2 = g63Var.k;
            if (dialogFragmentSelectInterestBinding2 == null) {
                kb.m("binding");
                throw null;
            }
            Context context = g63Var.getContext();
            FragmentActivity fragmentActivity = g63Var.a;
            kb.e(fragmentActivity, "activity");
            int dimensionPixelSize = fragmentActivity.getResources().getDimensionPixelSize(R.dimen.select_small_padding);
            int dimensionPixelSize2 = fragmentActivity.getResources().getDimensionPixelSize(R.dimen.select_large_padding);
            int iC = qk2.c(120.0f, fragmentActivity);
            qk2.c(40.0f, fragmentActivity);
            int iJ = qk2.j(fragmentActivity);
            if (iJ > qk2.i(fragmentActivity)) {
                iC = qk2.c(140.0f, fragmentActivity);
            }
            g63Var.m = new GridLayoutManager(context, iJ / ((iC + dimensionPixelSize2) + dimensionPixelSize)) { // from class: ir.mservices.mybook.selectgenre.SelectGenreDialogFragment$configureData$3$1
                @Override // androidx.recyclerview.widget.LinearLayoutManager
                public final boolean isLayoutRTL() {
                    return true;
                }
            };
            d63 d63Var = new d63();
            g63Var.l = d63Var;
            dialogFragmentSelectInterestBinding2.recyclerView.setAdapter(d63Var);
            d63 d63Var2 = g63Var.l;
            if (d63Var2 == null) {
                kb.m("selectGenreAdapter");
                throw null;
            }
            d63Var2.a = y51Var;
            d63Var2.b = mutableLiveData;
            d63Var2.notifyDataSetChanged();
            RecyclerView recyclerView = dialogFragmentSelectInterestBinding2.recyclerView;
            SelectGenreDialogFragment$configureData$3$1 selectGenreDialogFragment$configureData$3$1 = g63Var.m;
            if (selectGenreDialogFragment$configureData$3$1 == null) {
                kb.m("manager");
                throw null;
            }
            recyclerView.setLayoutManager(selectGenreDialogFragment$configureData$3$1);
            g63Var.A2();
            RecyclerView recyclerView2 = dialogFragmentSelectInterestBinding2.recyclerView;
            FragmentActivity fragmentActivity2 = g63Var.a;
            kb.e(fragmentActivity2, "activity");
            FragmentActivity fragmentActivity3 = g63Var.a;
            kb.e(fragmentActivity3, "activity");
            int dimensionPixelSize3 = fragmentActivity3.getResources().getDimensionPixelSize(R.dimen.select_small_padding);
            int dimensionPixelSize4 = fragmentActivity3.getResources().getDimensionPixelSize(R.dimen.select_large_padding);
            int iC2 = qk2.c(120.0f, fragmentActivity3);
            qk2.c(40.0f, fragmentActivity3);
            int iJ2 = qk2.j(fragmentActivity3);
            if (iJ2 > qk2.i(fragmentActivity3)) {
                iC2 = qk2.c(140.0f, fragmentActivity3);
            }
            recyclerView2.addItemDecoration(new e63(fragmentActivity2, iJ2 / ((iC2 + dimensionPixelSize4) + dimensionPixelSize3)));
        } else if (zx2Var2 instanceof zx2.b) {
            g63 g63Var2 = this.a;
            int i2 = g63.y;
            g63Var2.C2();
        } else if (zx2Var2 instanceof zx2.a) {
            if (((zx2.a) zx2Var2).a) {
                DialogFragmentSelectInterestBinding dialogFragmentSelectInterestBinding3 = this.a.k;
                if (dialogFragmentSelectInterestBinding3 == null) {
                    kb.m("binding");
                    throw null;
                }
                dialogFragmentSelectInterestBinding3.recyclerView.setVisibility(8);
                dialogFragmentSelectInterestBinding3.registerInterestRoot.setVisibility(8);
                dialogFragmentSelectInterestBinding3.progressbar.setVisibility(0);
                dialogFragmentSelectInterestBinding3.empty.setVisibility(8);
            } else {
                DialogFragmentSelectInterestBinding dialogFragmentSelectInterestBinding4 = this.a.k;
                if (dialogFragmentSelectInterestBinding4 == null) {
                    kb.m("binding");
                    throw null;
                }
                dialogFragmentSelectInterestBinding4.registerInterestRoot.setVisibility(4);
                dialogFragmentSelectInterestBinding4.recyclerView.setVisibility(4);
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat.setDuration(700L);
                valueAnimatorOfFloat.addUpdateListener(new y5(dialogFragmentSelectInterestBinding4, 3));
                valueAnimatorOfFloat.addListener(new l63(dialogFragmentSelectInterestBinding4));
                valueAnimatorOfFloat.start();
            }
        }
        return jq3.a;
    }
}
