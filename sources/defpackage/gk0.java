package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import ir.mservices.mybook.R;
import ir.mservices.mybook.readingtime.viewmodel.ReadingDeskViewModel;
import ir.taaghche.generics.base.d;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class gk0 extends ab1 {
    public static final /* synthetic */ int U = 0;
    public final jp O;
    public final oj0 P;
    public final oo2 Q;
    public final bq1 R;
    public um1 S;
    public Map<Integer, View> T;

    public static final class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public final /* synthetic */ View a;
        public final /* synthetic */ gk0 b;

        public a(View view, gk0 gk0Var) {
            this.a = view;
            this.b = gk0Var;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            this.a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            com.google.android.material.bottomsheet.a aVar = (com.google.android.material.bottomsheet.a) this.b.getDialog();
            View viewFindViewById = aVar != null ? aVar.findViewById(R.id.design_bottom_sheet) : null;
            kb.d(viewFindViewById, "null cannot be cast to non-null type android.view.View");
            BottomSheetBehavior bottomSheetBehaviorG = BottomSheetBehavior.g(viewFindViewById);
            kb.e(bottomSheetBehaviorG, "from(bottomSheet)");
            bottomSheetBehaviorG.m(3);
        }
    }

    public static final class b extends fp1 implements w31<ViewModelStore> {
        public final /* synthetic */ Fragment a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Fragment fragment) {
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

    public static final class c extends fp1 implements w31<CreationExtras> {
        public final /* synthetic */ Fragment a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Fragment fragment) {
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

    public static final class d extends fp1 implements w31<ViewModelProvider.Factory> {
        public final /* synthetic */ Fragment a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Fragment fragment) {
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

    public gk0(jp jpVar, oj0 oj0Var, oo2 oo2Var) {
        kb.f(oj0Var, "actionsCallback");
        kb.f(oo2Var, "rateDialogCallback");
        this.T = new LinkedHashMap();
        this.O = jpVar;
        this.P = oj0Var;
        this.Q = oo2Var;
        this.R = FragmentViewModelLazyKt.createViewModelLazy(this, at2.a(ReadingDeskViewModel.class), new b(this), new c(this), new d(this));
    }

    public final ReadingDeskViewModel K2() {
        return (ReadingDeskViewModel) this.R.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.LinkedHashMap, java.util.Map<java.lang.Integer, android.view.View>] */
    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.T.clear();
    }

    @Override // ir.taaghche.generics.base.d, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, @Nullable Bundle bundle) {
        kb.f(view, Promotion.ACTION_VIEW);
        super.onViewCreated(view, bundle);
        view.getViewTreeObserver().addOnGlobalLayoutListener(new a(view, this));
    }

    @Override // defpackage.xq1, ir.taaghche.generics.base.d
    public final List<d.a> y2() {
        ArrayList arrayList = new ArrayList();
        int i = 3;
        d.e eVar = new d.e(getString(R.string.pin_desk_book), new xy(this, i));
        d.e eVar2 = new d.e(getString(R.string.unpin_desk_book), new uq1(this, i));
        int i2 = 5;
        d.e eVar3 = new d.e(getString(R.string.remove_from_desk), new xo(this, i2));
        d.e eVar4 = new d.e(getString(R.string.write_edit_review), new tq1(this, i2));
        int i3 = 4;
        d.e eVar5 = new d.e(getString(R.string.add_to_read), new sq1(this, i3));
        d.e eVar6 = new d.e(getString(R.string.remove_from_read), new vq1(this, i3));
        if (this.O.isPinnedToDesk()) {
            arrayList.add(eVar2);
        } else {
            arrayList.add(eVar);
        }
        arrayList.add(eVar3);
        if (this.O.isRead()) {
            arrayList.add(eVar6);
        } else {
            arrayList.add(eVar5);
        }
        arrayList.add(eVar4);
        return arrayList;
    }
}
