package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.annotation.Nullable;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.a;
import com.google.android.material.bottomsheet.b;
import ir.mservices.mybook.R;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class zg2 extends b {
    public static final /* synthetic */ int b = 0;
    public Map<Integer, View> a = new LinkedHashMap();

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        v2();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        kb.f(view, Promotion.ACTION_VIEW);
        super.onViewCreated(view, bundle);
        view.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: yg2
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                zg2 zg2Var = this.a;
                int i = zg2.b;
                kb.f(zg2Var, "this$0");
                a aVar = (a) zg2Var.getDialog();
                View viewFindViewById = aVar != null ? aVar.findViewById(R.id.design_bottom_sheet) : null;
                kb.d(viewFindViewById, "null cannot be cast to non-null type android.view.View");
                BottomSheetBehavior bottomSheetBehaviorG = BottomSheetBehavior.g(viewFindViewById);
                kb.e(bottomSheetBehaviorG, "from(bottomSheet)");
                bottomSheetBehaviorG.m(3);
            }
        });
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.LinkedHashMap, java.util.Map<java.lang.Integer, android.view.View>] */
    public void v2() {
        this.a.clear();
    }
}
