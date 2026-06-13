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
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.viewbinding.ViewBindings;
import com.google.android.gms.analytics.ecommerce.Promotion;
import ir.mservices.mybook.R;
import ir.mservices.presentation.BookCoverImageView;
import ir.taaghche.player.service.AudioPlayerService;
import ir.taaghche.player.ui.activity.AudioPlayerActivity;
import ir.taaghche.player.ui.bottomsheet.PlayerDialogFragmentViewModel;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class fj2 extends sc1 {
    public static final /* synthetic */ int m = 0;
    public ir h;
    public a i;
    public AudioPlayerService j;
    public Map<Integer, View> l = new LinkedHashMap();
    public final bq1 k = FragmentViewModelLazyKt.createViewModelLazy(this, at2.a(PlayerDialogFragmentViewModel.class), new b(this), new c(this), new d(this));

    public interface a extends Serializable {
        void e(com.google.android.material.bottomsheet.b bVar);

        void j1(com.google.android.material.bottomsheet.b bVar);

        void v1(com.google.android.material.bottomsheet.b bVar);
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

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        kb.d(fragmentActivityRequireActivity, "null cannot be cast to non-null type ir.taaghche.player.ui.activity.AudioPlayerActivity");
        AudioPlayerService audioPlayerService = ((AudioPlayerActivity) fragmentActivityRequireActivity).M;
        kb.c(audioPlayerService);
        this.j = audioPlayerService;
        setStyle(0, R.style.PlayerBottomSheetDialogTheme);
        Bundle arguments = getArguments();
        if (arguments != null) {
            Serializable serializable = arguments.getSerializable("PlayerMoreBottomSheetFragment.ARGS_CLICK_LISTENER");
            kb.d(serializable, "null cannot be cast to non-null type ir.taaghche.player.ui.bottomsheet.PlayerMoreBottomSheetFragment.Callback");
            this.i = (a) serializable;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kb.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(R.layout.bottom_sheet_more, (ViewGroup) null, false);
        ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate;
        int i = R.id.layoutBtmSheetHeader;
        View viewFindChildViewById = ViewBindings.findChildViewById(viewInflate, R.id.layoutBtmSheetHeader);
        if (viewFindChildViewById != null) {
            kp1.a(viewFindChildViewById);
            i = R.id.txtBottomSheetGiftToFriends;
            if (((AppCompatTextView) ViewBindings.findChildViewById(viewInflate, R.id.txtBottomSheetGiftToFriends)) != null) {
                i = R.id.txtBottomSheetShare;
                if (((AppCompatTextView) ViewBindings.findChildViewById(viewInflate, R.id.txtBottomSheetShare)) != null) {
                    i = R.id.vBottomSeprator;
                    View viewFindChildViewById2 = ViewBindings.findChildViewById(viewInflate, R.id.vBottomSeprator);
                    if (viewFindChildViewById2 != null) {
                        this.h = new ir(constraintLayout, viewFindChildViewById2);
                        kb.e(constraintLayout, "binding.root");
                        return constraintLayout;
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
        this.l.clear();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        mc mcVarB = qk3.b();
        kb.e(mcVarB, "getCurrentTheme()");
        ir irVar = this.h;
        if (irVar == null) {
            kb.m("binding");
            throw null;
        }
        irVar.a.setBackground(mcVarB.x1(requireContext()));
        if (Build.VERSION.SDK_INT >= 21) {
            Dialog dialog = getDialog();
            Window window = dialog != null ? dialog.getWindow() : null;
            if (window != null) {
                window.setNavigationBarColor(mcVarB.Q0(getActivity()));
            }
        }
        ir irVar2 = this.h;
        if (irVar2 == null) {
            kb.m("binding");
            throw null;
        }
        irVar2.a.findViewById(R.id.imgLine).setBackgroundColor(mcVarB.r1(requireContext()));
        ir irVar3 = this.h;
        if (irVar3 == null) {
            kb.m("binding");
            throw null;
        }
        irVar3.a.findViewById(R.id.vBottomSeprator).setBackgroundColor(mcVarB.r1(requireContext()));
        int iH1 = mcVarB.H1(requireContext());
        TextView[] textViewArr = new TextView[3];
        ir irVar4 = this.h;
        if (irVar4 == null) {
            kb.m("binding");
            throw null;
        }
        textViewArr[0] = (AppCompatTextView) irVar4.a.findViewById(R.id.txtBottomSheetHeaderTitle);
        ir irVar5 = this.h;
        if (irVar5 == null) {
            kb.m("binding");
            throw null;
        }
        textViewArr[1] = (AppCompatTextView) irVar5.a.findViewById(R.id.txtBottomSheetShare);
        ir irVar6 = this.h;
        if (irVar6 == null) {
            kb.m("binding");
            throw null;
        }
        textViewArr[2] = (AppCompatTextView) irVar6.a.findViewById(R.id.txtBottomSheetGiftToFriends);
        for (int i = 0; i < 3; i++) {
            TextView textView = textViewArr[i];
            if (textView != null) {
                textView.setTextColor(iH1);
            }
        }
        int iO1 = mcVarB.o1(requireContext());
        TextView[] textViewArr2 = new TextView[1];
        ir irVar7 = this.h;
        if (irVar7 == null) {
            kb.m("binding");
            throw null;
        }
        textViewArr2[0] = (AppCompatTextView) irVar7.a.findViewById(R.id.txtBottomSheetHeaderInfo);
        for (int i2 = 0; i2 < 1; i2++) {
            TextView textView2 = textViewArr2[i2];
            if (textView2 != null) {
                textView2.setTextColor(iO1);
            }
        }
        int iO12 = mcVarB.o1(requireContext());
        ImageView[] imageViewArr = new ImageView[1];
        ir irVar8 = this.h;
        if (irVar8 == null) {
            kb.m("binding");
            throw null;
        }
        imageViewArr[0] = (AppCompatImageView) irVar8.a.findViewById(R.id.imgBtmSheetHeaderArrow);
        for (int i3 = 0; i3 < 1; i3++) {
            ImageView imageView = imageViewArr[i3];
            if (imageView != null) {
                imageView.setColorFilter(iO12);
            }
        }
    }

    @Override // defpackage.zg2, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        kb.f(view, Promotion.ACTION_VIEW);
        super.onViewCreated(view, bundle);
        ir irVar = this.h;
        if (irVar == null) {
            kb.m("binding");
            throw null;
        }
        AppCompatTextView appCompatTextView = (AppCompatTextView) irVar.a.findViewById(R.id.txtBottomSheetHeaderTitle);
        AudioPlayerService audioPlayerService = this.j;
        if (audioPlayerService == null) {
            kb.m("playerService");
            throw null;
        }
        appCompatTextView.setText(audioPlayerService.d().getTitle());
        ir irVar2 = this.h;
        if (irVar2 == null) {
            kb.m("binding");
            throw null;
        }
        ((BookCoverImageView) irVar2.a.findViewById(R.id.imgBottomSheetHeaderCover)).setAudioBookCover(true);
        ir irVar3 = this.h;
        if (irVar3 == null) {
            kb.m("binding");
            throw null;
        }
        ((BookCoverImageView) irVar3.a.findViewById(R.id.imgBottomSheetHeaderCover)).setAudioBookCover(true);
        ir irVar4 = this.h;
        if (irVar4 == null) {
            kb.m("binding");
            throw null;
        }
        BookCoverImageView bookCoverImageView = (BookCoverImageView) irVar4.a.findViewById(R.id.imgBottomSheetHeaderCover);
        om omVar = ((PlayerDialogFragmentViewModel) this.k.getValue()).a;
        AudioPlayerService audioPlayerService2 = this.j;
        if (audioPlayerService2 == null) {
            kb.m("playerService");
            throw null;
        }
        boolean zIsAudioBook = audioPlayerService2.d().isAudioBook();
        AudioPlayerService audioPlayerService3 = this.j;
        if (audioPlayerService3 == null) {
            kb.m("playerService");
            throw null;
        }
        int id = audioPlayerService3.d().getId();
        AudioPlayerService audioPlayerService4 = this.j;
        if (audioPlayerService4 == null) {
            kb.m("playerService");
            throw null;
        }
        bookCoverImageView.y(omVar.b(zIsAudioBook, id, audioPlayerService4.d().getCoverUri()), false);
        ir irVar5 = this.h;
        if (irVar5 == null) {
            kb.m("binding");
            throw null;
        }
        int i = 10;
        irVar5.a.findViewById(R.id.layoutBtmSheetHeader).setOnClickListener(new i20(this, i));
        ir irVar6 = this.h;
        if (irVar6 == null) {
            kb.m("binding");
            throw null;
        }
        ((AppCompatTextView) irVar6.a.findViewById(R.id.txtBottomSheetShare)).setOnClickListener(new kz0(this, i));
        ir irVar7 = this.h;
        if (irVar7 != null) {
            ((AppCompatTextView) irVar7.a.findViewById(R.id.txtBottomSheetGiftToFriends)).setOnClickListener(new lz0(this, 9));
        } else {
            kb.m("binding");
            throw null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.LinkedHashMap, java.util.Map<java.lang.Integer, android.view.View>] */
    @Override // defpackage.zg2
    public final void v2() {
        this.l.clear();
    }
}
