package defpackage;

import android.app.Dialog;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.viewbinding.ViewBindings;
import com.google.android.gms.analytics.ecommerce.Promotion;
import ir.mservices.mybook.R;
import ir.mservices.presentation.BookCoverImageView;
import ir.taaghche.player.ui.bottomsheet.PlayerDialogFragmentViewModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class hh2 extends nc1 {
    public static final /* synthetic */ int l = 0;
    public zq h;
    public jp i;
    public Map<Integer, View> k = new LinkedHashMap();
    public final bq1 j = FragmentViewModelLazyKt.createViewModelLazy(this, at2.a(PlayerDialogFragmentViewModel.class), new a(this), new b(this), new c(this));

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

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R.style.PlayerBottomSheetDialogTheme);
        Bundle arguments = getArguments();
        if (arguments != null) {
            Serializable serializable = arguments.getSerializable("ArgsActiveBookKey");
            kb.d(serializable, "null cannot be cast to non-null type ir.taaghche.dataprovider.data.BookWrapper");
            this.i = (jp) serializable;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kb.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(R.layout.bottom_sheet_cast, (ViewGroup) null, false);
        ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate;
        int i = R.id.imgAnnouncersBSAnnouncers;
        if (((AppCompatImageView) ViewBindings.findChildViewById(viewInflate, R.id.imgAnnouncersBSAnnouncers)) != null) {
            i = R.id.imgAnnouncersBSWrites;
            if (((AppCompatImageView) ViewBindings.findChildViewById(viewInflate, R.id.imgAnnouncersBSWrites)) != null) {
                i = R.id.layoutBottomSheetHeader;
                View viewFindChildViewById = ViewBindings.findChildViewById(viewInflate, R.id.layoutBottomSheetHeader);
                if (viewFindChildViewById != null) {
                    kp1.a(viewFindChildViewById);
                    i = R.id.txtAnnouncersBSAnnounders;
                    if (((AppCompatTextView) ViewBindings.findChildViewById(viewInflate, R.id.txtAnnouncersBSAnnounders)) != null) {
                        i = R.id.txtAnnouncersBSWriters;
                        if (((AppCompatTextView) ViewBindings.findChildViewById(viewInflate, R.id.txtAnnouncersBSWriters)) != null) {
                            this.h = new zq(constraintLayout);
                            kb.e(constraintLayout, "binding.root");
                            return constraintLayout;
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.LinkedHashMap, java.util.Map<java.lang.Integer, android.view.View>] */
    @Override // defpackage.zg2, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.k.clear();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        mc mcVarB = qk3.b();
        kb.e(mcVarB, "getCurrentTheme()");
        zq zqVar = this.h;
        if (zqVar == null) {
            kb.m("binding");
            throw null;
        }
        zqVar.a.setBackground(mcVarB.x1(requireContext()));
        if (Build.VERSION.SDK_INT >= 21) {
            Dialog dialog = getDialog();
            Window window = dialog != null ? dialog.getWindow() : null;
            if (window != null) {
                window.setNavigationBarColor(mcVarB.Q0(getActivity()));
            }
        }
        zq zqVar2 = this.h;
        if (zqVar2 == null) {
            kb.m("binding");
            throw null;
        }
        zqVar2.a.findViewById(R.id.imgLine).setBackgroundColor(mcVarB.r1(requireContext()));
        int iH1 = mcVarB.H1(requireContext());
        TextView[] textViewArr = new TextView[1];
        zq zqVar3 = this.h;
        if (zqVar3 == null) {
            kb.m("binding");
            throw null;
        }
        textViewArr[0] = (AppCompatTextView) zqVar3.a.findViewById(R.id.txtBottomSheetHeaderTitle);
        zp3.m(iH1, textViewArr);
        int iO1 = mcVarB.o1(requireContext());
        TextView[] textViewArr2 = new TextView[3];
        zq zqVar4 = this.h;
        if (zqVar4 == null) {
            kb.m("binding");
            throw null;
        }
        textViewArr2[0] = (AppCompatTextView) zqVar4.a.findViewById(R.id.txtBottomSheetHeaderInfo);
        zq zqVar5 = this.h;
        if (zqVar5 == null) {
            kb.m("binding");
            throw null;
        }
        textViewArr2[1] = (AppCompatTextView) zqVar5.a.findViewById(R.id.txtAnnouncersBSWriters);
        zq zqVar6 = this.h;
        if (zqVar6 == null) {
            kb.m("binding");
            throw null;
        }
        textViewArr2[2] = (AppCompatTextView) zqVar6.a.findViewById(R.id.txtAnnouncersBSAnnounders);
        zp3.m(iO1, textViewArr2);
        int iO12 = mcVarB.o1(requireContext());
        ImageView[] imageViewArr = new ImageView[1];
        zq zqVar7 = this.h;
        if (zqVar7 == null) {
            kb.m("binding");
            throw null;
        }
        imageViewArr[0] = (AppCompatImageView) zqVar7.a.findViewById(R.id.imgBtmSheetHeaderArrow);
        zp3.k(iO12, imageViewArr);
        int iV = mcVarB.v(requireContext());
        ImageView[] imageViewArr2 = new ImageView[2];
        zq zqVar8 = this.h;
        if (zqVar8 == null) {
            kb.m("binding");
            throw null;
        }
        imageViewArr2[0] = (AppCompatImageView) zqVar8.a.findViewById(R.id.imgAnnouncersBSWrites);
        zq zqVar9 = this.h;
        if (zqVar9 == null) {
            kb.m("binding");
            throw null;
        }
        imageViewArr2[1] = (AppCompatImageView) zqVar9.a.findViewById(R.id.imgAnnouncersBSAnnouncers);
        zp3.k(iV, imageViewArr2);
    }

    @Override // defpackage.zg2, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        kb.f(view, Promotion.ACTION_VIEW);
        super.onViewCreated(view, bundle);
        jp jpVar = this.i;
        if (jpVar == null) {
            kb.m("activeBook");
            throw null;
        }
        ArrayList arrayList = (ArrayList) b50.g(jpVar).get(1);
        jp jpVar2 = this.i;
        if (jpVar2 == null) {
            kb.m("activeBook");
            throw null;
        }
        ArrayList arrayList2 = (ArrayList) b50.g(jpVar2).get(4);
        if (arrayList != null) {
            String strE = zp3.e(arrayList);
            zq zqVar = this.h;
            if (zqVar == null) {
                kb.m("binding");
                throw null;
            }
            ((AppCompatTextView) zqVar.a.findViewById(R.id.txtAnnouncersBSWriters)).setText(strE);
        }
        if (arrayList2 != null) {
            String strE2 = zp3.e(arrayList2);
            zq zqVar2 = this.h;
            if (zqVar2 == null) {
                kb.m("binding");
                throw null;
            }
            ((AppCompatTextView) zqVar2.a.findViewById(R.id.txtAnnouncersBSAnnounders)).setText(strE2);
        }
        zq zqVar3 = this.h;
        if (zqVar3 == null) {
            kb.m("binding");
            throw null;
        }
        ((BookCoverImageView) zqVar3.a.findViewById(R.id.imgBottomSheetHeaderCover)).setAudioBookCover(true);
        zq zqVar4 = this.h;
        if (zqVar4 == null) {
            kb.m("binding");
            throw null;
        }
        BookCoverImageView bookCoverImageView = (BookCoverImageView) zqVar4.a.findViewById(R.id.imgBottomSheetHeaderCover);
        om omVar = ((PlayerDialogFragmentViewModel) this.j.getValue()).a;
        jp jpVar3 = this.i;
        if (jpVar3 == null) {
            kb.m("activeBook");
            throw null;
        }
        boolean zIsAudioBook = jpVar3.isAudioBook();
        jp jpVar4 = this.i;
        if (jpVar4 == null) {
            kb.m("activeBook");
            throw null;
        }
        int id = jpVar4.getId();
        jp jpVar5 = this.i;
        if (jpVar5 == null) {
            kb.m("activeBook");
            throw null;
        }
        bookCoverImageView.y(omVar.b(zIsAudioBook, id, jpVar5.getCoverUri()), false);
        zq zqVar5 = this.h;
        if (zqVar5 == null) {
            kb.m("binding");
            throw null;
        }
        AppCompatTextView appCompatTextView = (AppCompatTextView) zqVar5.a.findViewById(R.id.txtBottomSheetHeaderTitle);
        jp jpVar6 = this.i;
        if (jpVar6 == null) {
            kb.m("activeBook");
            throw null;
        }
        appCompatTextView.setText(jpVar6.getTitle());
        zq zqVar6 = this.h;
        if (zqVar6 == null) {
            kb.m("binding");
            throw null;
        }
        int i = 8;
        ((AppCompatImageView) zqVar6.a.findViewById(R.id.imgBtmSheetHeaderArrow)).setVisibility(8);
        zq zqVar7 = this.h;
        if (zqVar7 == null) {
            kb.m("binding");
            throw null;
        }
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) zqVar7.a.findViewById(R.id.txtBottomSheetHeaderInfo);
        jp jpVar7 = this.i;
        if (jpVar7 == null) {
            kb.m("activeBook");
            throw null;
        }
        appCompatTextView2.setText(t81.k(jpVar7.getTotalDuration(false)));
        zq zqVar8 = this.h;
        if (zqVar8 != null) {
            zqVar8.a.findViewById(R.id.layoutBottomSheetHeader).setOnClickListener(new jm3(this, i));
        } else {
            kb.m("binding");
            throw null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.LinkedHashMap, java.util.Map<java.lang.Integer, android.view.View>] */
    @Override // defpackage.zg2
    public final void v2() {
        this.k.clear();
    }
}
