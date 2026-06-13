package defpackage;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.mybook.dialogfragments.recommendationfeedback.RecommendationFeedbackBottomSheetViewModel;
import ir.taaghche.generics.base.d;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class fs2 extends wc1 implements RecommendationFeedbackBottomSheetViewModel.b {
    public static final /* synthetic */ int T = 0;
    public final jp O;
    public pk2 P;
    public final bq1 Q;
    public View R;
    public Map<Integer, View> S;

    public static final class a extends fp1 implements w31<ViewModelStore> {
        public final /* synthetic */ Fragment a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Fragment fragment) {
            super(0);
            this.a = fragment;
        }

        @Override // defpackage.w31
        public final ViewModelStore invoke() {
            ViewModelStore viewModelStore = this.a.requireActivity().getViewModelStore();
            kb.e(viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }

    public static final class b extends fp1 implements w31<CreationExtras> {
        public final /* synthetic */ Fragment a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Fragment fragment) {
            super(0);
            this.a = fragment;
        }

        @Override // defpackage.w31
        public final CreationExtras invoke() {
            CreationExtras defaultViewModelCreationExtras = this.a.requireActivity().getDefaultViewModelCreationExtras();
            kb.e(defaultViewModelCreationExtras, "requireActivity().defaultViewModelCreationExtras");
            return defaultViewModelCreationExtras;
        }
    }

    public static final class c extends fp1 implements w31<ViewModelProvider.Factory> {
        public final /* synthetic */ Fragment a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Fragment fragment) {
            super(0);
            this.a = fragment;
        }

        @Override // defpackage.w31
        public final ViewModelProvider.Factory invoke() {
            ViewModelProvider.Factory defaultViewModelProviderFactory = this.a.requireActivity().getDefaultViewModelProviderFactory();
            kb.e(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    public fs2(jp jpVar) {
        kb.f(jpVar, "book");
        this.S = new LinkedHashMap();
        this.O = jpVar;
        this.Q = FragmentViewModelLazyKt.createViewModelLazy(this, at2.a(RecommendationFeedbackBottomSheetViewModel.class), new a(this), new b(this), new c(this));
    }

    public final RecommendationFeedbackBottomSheetViewModel K2() {
        return (RecommendationFeedbackBottomSheetViewModel) this.Q.getValue();
    }

    @Override // ir.mservices.mybook.dialogfragments.recommendationfeedback.RecommendationFeedbackBottomSheetViewModel.b
    public final void R() {
        Toast.makeText(getActivity(), R.string.server_error, 0).show();
    }

    @Override // ir.mservices.mybook.dialogfragments.recommendationfeedback.RecommendationFeedbackBottomSheetViewModel.b
    public final void m() {
        Toast.makeText(getActivity(), R.string.recommendation_feedback_received_message, 0).show();
    }

    @Override // ir.taaghche.generics.base.d, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int i = K2().d.d().id;
        int id = this.O.getId();
        String type = this.O.getType();
        ks2 ks2Var = je0.b;
        if (ks2Var != null) {
            Bundle bundle2 = new Bundle();
            bundle2.putInt("keyMainBookLongPressUserId", i);
            bundle2.putInt("keyMainBookLongPressBookId", id);
            bundle2.putString("keyMainBookLongPressBookType", type);
            ks2Var.c("tg_main_book_long_press", bundle2);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.LinkedHashMap, java.util.Map<java.lang.Integer, android.view.View>] */
    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.S.clear();
    }

    @Override // defpackage.xq1, ir.taaghche.generics.base.d
    public final View x2(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewX2 = super.x2(layoutInflater, viewGroup);
        kb.e(viewX2, "super.onCreateHeaderView(inflater, container)");
        this.R = viewX2;
        RecommendationFeedbackBottomSheetViewModel recommendationFeedbackBottomSheetViewModelK2 = K2();
        MainActivity mainActivity = this.J;
        kb.e(mainActivity, "activity");
        recommendationFeedbackBottomSheetViewModelK2.getClass();
        is2 is2Var = new is2(mainActivity, recommendationFeedbackBottomSheetViewModelK2);
        js2 js2Var = new js2(mainActivity, recommendationFeedbackBottomSheetViewModelK2);
        oi3 oi3Var = mainActivity.a;
        kb.e(oi3Var, "activity.repository");
        pk2 pk2Var = mainActivity.f;
        kb.e(pk2Var, "activity.prefs");
        recommendationFeedbackBottomSheetViewModelK2.g = new pq1(mainActivity, oi3Var, pk2Var, is2Var, 5, 0);
        recommendationFeedbackBottomSheetViewModelK2.h = new p62<>(mainActivity, mainActivity.a, mainActivity.c, mainActivity.f, js2Var, 5);
        this.H = new jp0(this, 1);
        if (!this.z) {
            D2(true);
        }
        es2 es2Var = new es2(this, null);
        fi0 fi0Var = ql0.a;
        m80.f(ic.b(lz1.a), null, 0, new gj0(100L, es2Var, null), 3);
        View view = this.R;
        if (view != null) {
            return view;
        }
        kb.m("headerView");
        throw null;
    }

    @Override // defpackage.xq1, ir.taaghche.generics.base.d
    public final List<d.a> y2() {
        ArrayList arrayList = new ArrayList();
        d.c cVar = new d.c(R.drawable.ic_suggest_more, getString(R.string.show_more_like_this), new i20(this, 2));
        d.c cVar2 = new d.c(R.drawable.ic_suggest_less, getString(R.string.show_less_like_this), new kz0(this, 3));
        arrayList.add(cVar);
        arrayList.add(cVar2);
        return arrayList;
    }
}
