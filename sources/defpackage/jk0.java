package defpackage;

import android.content.DialogInterface;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.google.android.material.card.MaterialCardView;
import ir.mservices.mybook.R;
import ir.mservices.mybook.databinding.DialogDeskRateBookBinding;
import ir.mservices.mybook.readingtime.ui.view.ReadingDeskRatebar;
import ir.mservices.mybook.readingtime.viewmodel.ReadingDeskViewModel;
import ir.mservices.presentation.BookCoverImageView;
import ir.taaghche.generics.base.MservicesActivity;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class jk0 extends bb1 {
    public static final /* synthetic */ int p = 0;
    public final jp g;
    public final b60 h;
    public final oo2 i;
    public final oj0 j;
    public lk0 k;
    public final bq1 l;
    public DialogDeskRateBookBinding m;
    public um1 n;
    public Map<Integer, View> o;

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

    public static final class d extends fp1 implements y31<u73, jq3> {
        public final /* synthetic */ boolean a;
        public final /* synthetic */ jk0 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z, jk0 jk0Var) {
            super(1);
            this.a = z;
            this.b = jk0Var;
        }

        @Override // defpackage.y31
        public final jq3 invoke(u73 u73Var) {
            b60 b60Var;
            u73 u73Var2 = u73Var;
            kb.f(u73Var2, "event");
            if (u73Var2.a && this.a && (b60Var = u73Var2.c) != null) {
                this.b.i.b(b60Var, b60Var.rate > 0.0f);
            }
            um1 um1Var = this.b.n;
            if (um1Var != null) {
                st0.a(um1Var);
            }
            return jq3.a;
        }
    }

    public jk0(jp jpVar, b60 b60Var, oo2 oo2Var, oj0 oj0Var) {
        kb.f(jpVar, "book");
        kb.f(oo2Var, "rateBookCallback");
        kb.f(oj0Var, "bookActionsCallback");
        this.o = new LinkedHashMap();
        this.g = jpVar;
        this.h = b60Var;
        this.i = oo2Var;
        this.j = oj0Var;
        this.l = FragmentViewModelLazyKt.createViewModelLazy(this, at2.a(ReadingDeskViewModel.class), new a(this), new b(this), new c(this));
    }

    public final void A2() {
        String str;
        if (ma0.m(this.h.comment)) {
            str = "";
        } else {
            str = this.h.comment;
            kb.e(str, "commentWrapper.comment");
        }
        b60 b60Var = this.h;
        DialogDeskRateBookBinding dialogDeskRateBookBinding = this.m;
        if (dialogDeskRateBookBinding == null) {
            kb.m("binding");
            throw null;
        }
        b60Var.rate = ((ReadingDeskRatebar) dialogDeskRateBookBinding.getRoot().findViewById(R.id.deskBookRatingBar)).getRating();
        jp jpVar = this.g;
        DialogDeskRateBookBinding dialogDeskRateBookBinding2 = this.m;
        if (dialogDeskRateBookBinding2 == null) {
            kb.m("binding");
            throw null;
        }
        jpVar.setRating(((ReadingDeskRatebar) dialogDeskRateBookBinding2.getRoot().findViewById(R.id.deskBookRatingBar)).getRating());
        this.h.comment = str;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.LinkedHashMap, java.util.Map<java.lang.Integer, android.view.View>] */
    @Override // defpackage.gq2, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.o.clear();
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        kb.f(dialogInterface, "dialog");
        super.onDismiss(dialogInterface);
        y2().j(this.g, this.j, false);
        this.i.a(this.g);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.LinkedHashMap, java.util.Map<java.lang.Integer, android.view.View>] */
    @Override // defpackage.gq2
    public final void u2() {
        this.o.clear();
    }

    @Override // defpackage.gq2
    public final View v2() {
        DialogDeskRateBookBinding dialogDeskRateBookBindingInflate = DialogDeskRateBookBinding.inflate(getLayoutInflater());
        kb.e(dialogDeskRateBookBindingInflate, "inflate(layoutInflater)");
        this.m = dialogDeskRateBookBindingInflate;
        ((ReadingDeskRatebar) dialogDeskRateBookBindingInflate.getRoot().findViewById(R.id.deskBookRatingBar)).setRating(this.h.rate);
        if (this.g.isAudioBook()) {
            DialogDeskRateBookBinding dialogDeskRateBookBinding = this.m;
            if (dialogDeskRateBookBinding == null) {
                kb.m("binding");
                throw null;
            }
            ((BookCoverImageView) dialogDeskRateBookBinding.getRoot().findViewById(R.id.imgRateDialogBookCover)).setAudioBookCover(true);
        }
        DialogDeskRateBookBinding dialogDeskRateBookBinding2 = this.m;
        if (dialogDeskRateBookBinding2 == null) {
            kb.m("binding");
            throw null;
        }
        ((BookCoverImageView) dialogDeskRateBookBinding2.getRoot().findViewById(R.id.imgRateDialogBookCover)).y(y2().h.b(this.g.isAudioBook(), this.g.getId(), this.g.getCoverUri()), false);
        DialogDeskRateBookBinding dialogDeskRateBookBinding3 = this.m;
        if (dialogDeskRateBookBinding3 == null) {
            kb.m("binding");
            throw null;
        }
        int i = 4;
        ((MaterialCardView) dialogDeskRateBookBinding3.getRoot().findViewById(R.id.cvSubmitRate)).setOnClickListener(new ul3(this, i));
        DialogDeskRateBookBinding dialogDeskRateBookBinding4 = this.m;
        if (dialogDeskRateBookBinding4 == null) {
            kb.m("binding");
            throw null;
        }
        ((AppCompatTextView) dialogDeskRateBookBinding4.getRoot().findViewById(R.id.txtWriteComment)).setOnClickListener(new br1(this, i));
        DialogDeskRateBookBinding dialogDeskRateBookBinding5 = this.m;
        if (dialogDeskRateBookBinding5 == null) {
            kb.m("binding");
            throw null;
        }
        ((AppCompatImageView) dialogDeskRateBookBinding5.getRoot().findViewById(R.id.imgCancelDialog)).setOnClickListener(new xx(this, i));
        FragmentActivity activity = getActivity();
        kb.d(activity, "null cannot be cast to non-null type ir.taaghche.generics.base.MservicesActivity");
        ((MservicesActivity) activity).Y();
        DialogDeskRateBookBinding dialogDeskRateBookBinding6 = this.m;
        if (dialogDeskRateBookBinding6 == null) {
            kb.m("binding");
            throw null;
        }
        NestedScrollView root = dialogDeskRateBookBinding6.getRoot();
        kb.e(root, "binding.root");
        return root;
    }

    @Override // defpackage.gq2
    public final void w2(mc mcVar) {
        lk0 lk0Var = this.k;
        if (lk0Var == null) {
            kb.m("themeSyncer");
            throw null;
        }
        DialogDeskRateBookBinding dialogDeskRateBookBinding = this.m;
        if (dialogDeskRateBookBinding == null) {
            kb.m("binding");
            throw null;
        }
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        kb.e(fragmentActivityRequireActivity, "requireActivity()");
        lk0Var.d(dialogDeskRateBookBinding, fragmentActivityRequireActivity);
    }

    public final ReadingDeskViewModel y2() {
        return (ReadingDeskViewModel) this.l.getValue();
    }

    public final void z2(boolean z) {
        this.n = y2().k.b(u73.class).a(new d(z, this));
    }
}
