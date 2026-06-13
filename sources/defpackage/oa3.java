package defpackage;

import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.android.material.button.MaterialButton;
import ir.mservices.mybook.R;
import ir.mservices.mybook.databinding.FragmentSharedTextBinding;
import ir.mservices.mybook.reader.epub.EpubReaderActivity;
import ir.mservices.mybook.reader.epub.ui.shareText.CopiedModel;
import ir.mservices.mybook.reader.epub.ui.shareText.SharedTextViewModel;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class oa3 extends md1 {
    public static final /* synthetic */ int m = 0;
    public FragmentSharedTextBinding g;
    public final bq1 j;
    public CopiedModel k;
    public Map<Integer, View> l = new LinkedHashMap();
    public final fi3 h = (fi3) t81.o(new a());
    public boolean i = true;

    public static final class a extends fp1 implements w31<n50> {
        public a() {
            super(0);
        }

        @Override // defpackage.w31
        public final n50 invoke() {
            return new n50(new na3(oa3.this));
        }
    }

    public static final class b extends fp1 implements w31<Fragment> {
        public final /* synthetic */ Fragment a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Fragment fragment) {
            super(0);
            this.a = fragment;
        }

        @Override // defpackage.w31
        public final Fragment invoke() {
            return this.a;
        }
    }

    public static final class c extends fp1 implements w31<ViewModelStoreOwner> {
        public final /* synthetic */ w31 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(w31 w31Var) {
            super(0);
            this.a = w31Var;
        }

        @Override // defpackage.w31
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.a.invoke();
        }
    }

    public static final class d extends fp1 implements w31<ViewModelStore> {
        public final /* synthetic */ bq1 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(bq1 bq1Var) {
            super(0);
            this.a = bq1Var;
        }

        @Override // defpackage.w31
        public final ViewModelStore invoke() {
            ViewModelStore viewModelStore = FragmentViewModelLazyKt.m14viewModels$lambda1(this.a).getViewModelStore();
            kb.e(viewModelStore, "owner.viewModelStore");
            return viewModelStore;
        }
    }

    public static final class e extends fp1 implements w31<CreationExtras> {
        public final /* synthetic */ bq1 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(bq1 bq1Var) {
            super(0);
            this.a = bq1Var;
        }

        @Override // defpackage.w31
        public final CreationExtras invoke() {
            ViewModelStoreOwner viewModelStoreOwnerM14viewModels$lambda1 = FragmentViewModelLazyKt.m14viewModels$lambda1(this.a);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM14viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM14viewModels$lambda1 : null;
            CreationExtras defaultViewModelCreationExtras = hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : null;
            return defaultViewModelCreationExtras == null ? CreationExtras.Empty.INSTANCE : defaultViewModelCreationExtras;
        }
    }

    public static final class f extends fp1 implements w31<ViewModelProvider.Factory> {
        public final /* synthetic */ Fragment a;
        public final /* synthetic */ bq1 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Fragment fragment, bq1 bq1Var) {
            super(0);
            this.a = fragment;
            this.b = bq1Var;
        }

        @Override // defpackage.w31
        public final ViewModelProvider.Factory invoke() {
            ViewModelProvider.Factory defaultViewModelProviderFactory;
            ViewModelStoreOwner viewModelStoreOwnerM14viewModels$lambda1 = FragmentViewModelLazyKt.m14viewModels$lambda1(this.b);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM14viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM14viewModels$lambda1 : null;
            if (hasDefaultViewModelProviderFactory == null || (defaultViewModelProviderFactory = hasDefaultViewModelProviderFactory.getDefaultViewModelProviderFactory()) == null) {
                defaultViewModelProviderFactory = this.a.getDefaultViewModelProviderFactory();
            }
            kb.e(defaultViewModelProviderFactory, "(owner as? HasDefaultVie…tViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    public oa3() {
        bq1 bq1VarP = t81.p(new c(new b(this)));
        this.j = FragmentViewModelLazyKt.createViewModelLazy(this, at2.a(SharedTextViewModel.class), new d(bq1VarP), new e(bq1VarP), new f(this, bq1VarP));
    }

    public final void A2(boolean z) {
        ImageView imageView;
        ImageView imageView2;
        ImageView imageView3;
        ConstraintLayout constraintLayout;
        ConstraintLayout constraintLayout2;
        ImageView imageView4;
        ImageView imageView5;
        ImageView imageView6;
        ConstraintLayout constraintLayout3;
        ConstraintLayout constraintLayout4;
        ViewGroup.LayoutParams layoutParams = null;
        if (!z) {
            FragmentSharedTextBinding fragmentSharedTextBinding = this.g;
            ViewGroup.LayoutParams layoutParams2 = (fragmentSharedTextBinding == null || (constraintLayout2 = fragmentSharedTextBinding.clQuoteRoot) == null) ? null : constraintLayout2.getLayoutParams();
            kb.d(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) layoutParams2)).width = (int) getResources().getDimension(R.dimen._281sdp);
            FragmentSharedTextBinding fragmentSharedTextBinding2 = this.g;
            if (fragmentSharedTextBinding2 != null && (constraintLayout = fragmentSharedTextBinding2.clQuoteRoot) != null) {
                layoutParams = constraintLayout.getLayoutParams();
            }
            kb.d(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) layoutParams)).height = (int) getResources().getDimension(R.dimen._500sdp);
            FragmentSharedTextBinding fragmentSharedTextBinding3 = this.g;
            if (fragmentSharedTextBinding3 != null && (imageView3 = fragmentSharedTextBinding3.ivCardRoot) != null) {
                imageView3.setPadding((int) getResources().getDimension(R.dimen._10sdp), (int) getResources().getDimension(R.dimen._40sdp), (int) getResources().getDimension(R.dimen._10sdp), (int) getResources().getDimension(R.dimen._45sdp));
            }
            FragmentSharedTextBinding fragmentSharedTextBinding4 = this.g;
            if (fragmentSharedTextBinding4 != null && (imageView2 = fragmentSharedTextBinding4.ivQuoteRoot) != null) {
                je0.C(imageView2, (int) getResources().getDimension(R.dimen._35sdp));
            }
            FragmentSharedTextBinding fragmentSharedTextBinding5 = this.g;
            if (fragmentSharedTextBinding5 == null || (imageView = fragmentSharedTextBinding5.ivTaaghcheRoot) == null) {
                return;
            }
            je0.B(imageView, (int) getResources().getDimension(R.dimen._35sdp));
            return;
        }
        FragmentSharedTextBinding fragmentSharedTextBinding6 = this.g;
        ViewGroup.LayoutParams layoutParams3 = (fragmentSharedTextBinding6 == null || (constraintLayout4 = fragmentSharedTextBinding6.clQuoteRoot) == null) ? null : constraintLayout4.getLayoutParams();
        kb.d(layoutParams3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) layoutParams3)).width = (int) getResources().getDimension(R.dimen._300sdp);
        FragmentSharedTextBinding fragmentSharedTextBinding7 = this.g;
        if (fragmentSharedTextBinding7 != null && (constraintLayout3 = fragmentSharedTextBinding7.clQuoteRoot) != null) {
            layoutParams = constraintLayout3.getLayoutParams();
        }
        kb.d(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) layoutParams)).height = (int) getResources().getDimension(R.dimen._300sdp);
        FragmentSharedTextBinding fragmentSharedTextBinding8 = this.g;
        if (fragmentSharedTextBinding8 != null && (imageView6 = fragmentSharedTextBinding8.ivCardRoot) != null) {
            int dimension = (int) getResources().getDimension(R.dimen._10sdp);
            imageView6.setPadding(dimension, dimension, dimension, dimension);
        }
        FragmentSharedTextBinding fragmentSharedTextBinding9 = this.g;
        if (fragmentSharedTextBinding9 != null && (imageView5 = fragmentSharedTextBinding9.ivQuoteRoot) != null) {
            je0.C(imageView5, (int) getResources().getDimension(R.dimen._5sdp));
        }
        FragmentSharedTextBinding fragmentSharedTextBinding10 = this.g;
        if (fragmentSharedTextBinding10 == null || (imageView4 = fragmentSharedTextBinding10.ivTaaghcheRoot) == null) {
            return;
        }
        je0.B(imageView4, 0);
    }

    public final void B2(p50 p50Var) {
        FragmentSharedTextBinding fragmentSharedTextBinding = this.g;
        if (fragmentSharedTextBinding != null) {
            fragmentSharedTextBinding.ivCardRoot.setBackgroundColor(ContextCompat.getColor(requireContext(), p50Var.b));
            Drawable drawable = fragmentSharedTextBinding.ivCardRoot.getDrawable();
            kb.d(drawable, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
            ((GradientDrawable) drawable).setStroke(1, ContextCompat.getColor(requireContext(), p50Var.c));
            fragmentSharedTextBinding.ivTaaghcheRoot.setBackgroundColor(ContextCompat.getColor(requireContext(), p50Var.b));
            fragmentSharedTextBinding.ivQuoteRoot.setBackgroundColor(ContextCompat.getColor(requireContext(), p50Var.b));
            fragmentSharedTextBinding.viewRoot.setBackgroundColor(ContextCompat.getColor(requireContext(), p50Var.c));
            ImageView imageView = fragmentSharedTextBinding.ivTaaghcheRoot;
            kb.e(imageView, "ivTaaghcheRoot");
            je0.h(imageView, p50Var.c);
            ImageView imageView2 = fragmentSharedTextBinding.ivQuoteRoot;
            kb.e(imageView2, "ivQuoteRoot");
            je0.h(imageView2, p50Var.c);
            fragmentSharedTextBinding.tvBookName.setTextColor(ContextCompat.getColor(requireContext(), p50Var.c));
            fragmentSharedTextBinding.tvAuthor.setTextColor(ContextCompat.getColor(requireContext(), p50Var.c));
            fragmentSharedTextBinding.tvSelectedCharactersRoot.setTextColor(ContextCompat.getColor(requireContext(), p50Var.c));
            fragmentSharedTextBinding.tvPublisher.setTextColor(ContextCompat.getColor(requireContext(), p50Var.c));
            fragmentSharedTextBinding.tvDivider.setTextColor(ContextCompat.getColor(requireContext(), p50Var.c));
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        ConstraintLayout constraintLayout;
        kb.f(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        dismiss();
        show(requireActivity().getSupportFragmentManager(), getTag());
        FragmentSharedTextBinding fragmentSharedTextBinding = this.g;
        if (fragmentSharedTextBinding == null || (constraintLayout = fragmentSharedTextBinding.clQuoteRoot) == null) {
            return;
        }
        constraintLayout.post(new ng3(this, 5));
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.k = arguments != null ? (CopiedModel) arguments.getParcelable("data") : null;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kb.f(layoutInflater, "inflater");
        FragmentSharedTextBinding fragmentSharedTextBindingInflate = FragmentSharedTextBinding.inflate(layoutInflater, viewGroup, false);
        this.g = fragmentSharedTextBindingInflate;
        kb.c(fragmentSharedTextBindingInflate);
        ConstraintLayout root = fragmentSharedTextBindingInflate.getRoot();
        kb.e(root, "binding!!.root");
        return root;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.LinkedHashMap, java.util.Map<java.lang.Integer, android.view.View>] */
    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.g = null;
        this.l.clear();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        TextView textView;
        ConstraintLayout constraintLayout;
        ImageView imageView;
        ImageView imageView2;
        TextView textView2;
        ir.mservices.presentation.TextView textView3;
        LinearLayout linearLayout;
        Toolbar toolbar;
        MaterialButton materialButton;
        ImageView imageView3;
        ImageView imageView4;
        kb.f(view, Promotion.ACTION_VIEW);
        CopiedModel copiedModel = this.k;
        if (copiedModel != null) {
            z2().g = copiedModel.c;
            z2().h = copiedModel.b;
            z2().f = copiedModel.e;
            z2().i = copiedModel.d;
            z2().j = copiedModel.f;
        }
        super.onViewCreated(view, bundle);
        FragmentSharedTextBinding fragmentSharedTextBinding = this.g;
        if (fragmentSharedTextBinding != null && (imageView4 = fragmentSharedTextBinding.ivToggleExpand) != null) {
            imageView4.setOnClickListener(new kg3(this, 7));
        }
        FragmentSharedTextBinding fragmentSharedTextBinding2 = this.g;
        int i = 5;
        if (fragmentSharedTextBinding2 != null && (imageView3 = fragmentSharedTextBinding2.ivBack) != null) {
            imageView3.setOnClickListener(new x10(this, i));
        }
        FragmentSharedTextBinding fragmentSharedTextBinding3 = this.g;
        if (fragmentSharedTextBinding3 != null && (materialButton = fragmentSharedTextBinding3.btnShare) != null) {
            je0.D(materialButton, new ty(this, 9));
        }
        FragmentSharedTextBinding fragmentSharedTextBinding4 = this.g;
        RecyclerView recyclerView = fragmentSharedTextBinding4 != null ? fragmentSharedTextBinding4.rvColors : null;
        if (recyclerView != null) {
            recyclerView.setAdapter((n50) this.h.getValue());
        }
        ((n50) this.h.getValue()).submitList(z2().e);
        ij3 ij3VarV = EpubReaderActivity.V(z2().j);
        qk3.k(getDialog(), ij3VarV.r());
        qk3.i(getDialog(), ij3VarV.r());
        FragmentSharedTextBinding fragmentSharedTextBinding5 = this.g;
        if (fragmentSharedTextBinding5 != null && (toolbar = fragmentSharedTextBinding5.toolbar) != null) {
            toolbar.setBackgroundColor(ij3VarV.w(this.a));
        }
        FragmentSharedTextBinding fragmentSharedTextBinding6 = this.g;
        if (fragmentSharedTextBinding6 != null && (linearLayout = fragmentSharedTextBinding6.linearLayout) != null) {
            linearLayout.setBackgroundColor(ij3VarV.w(this.a));
        }
        FragmentSharedTextBinding fragmentSharedTextBinding7 = this.g;
        if (fragmentSharedTextBinding7 != null && (textView3 = fragmentSharedTextBinding7.tvPageTitle) != null) {
            textView3.setTextColor(ij3VarV.B(this.a));
        }
        FragmentSharedTextBinding fragmentSharedTextBinding8 = this.g;
        if (fragmentSharedTextBinding8 != null && (textView2 = fragmentSharedTextBinding8.tvChoseColor) != null) {
            textView2.setTextColor(ij3VarV.B(this.a));
        }
        FragmentSharedTextBinding fragmentSharedTextBinding9 = this.g;
        if (fragmentSharedTextBinding9 != null && (imageView2 = fragmentSharedTextBinding9.ivBack) != null) {
            imageView2.setColorFilter(ij3VarV.y(this.a));
        }
        FragmentSharedTextBinding fragmentSharedTextBinding10 = this.g;
        ImageView imageView5 = fragmentSharedTextBinding10 != null ? fragmentSharedTextBinding10.ivQuoteCardPreview : null;
        if (imageView5 != null) {
            imageView5.setBackground(ij3VarV.G(this.a));
        }
        FragmentSharedTextBinding fragmentSharedTextBinding11 = this.g;
        if (fragmentSharedTextBinding11 != null && (imageView = fragmentSharedTextBinding11.ivToggleExpand) != null) {
            imageView.setColorFilter(ij3VarV.y(this.a));
        }
        A2(z2().c);
        B2(z2().d);
        FragmentSharedTextBinding fragmentSharedTextBinding12 = this.g;
        if (fragmentSharedTextBinding12 != null && (constraintLayout = fragmentSharedTextBinding12.clQuoteRoot) != null) {
            constraintLayout.post(new qz0(this, 5));
        }
        String str = z2().g;
        if (str != null) {
            FragmentSharedTextBinding fragmentSharedTextBinding13 = this.g;
            TextView textView4 = fragmentSharedTextBinding13 != null ? fragmentSharedTextBinding13.tvAuthor : null;
            if (textView4 != null) {
                textView4.setText(str);
            }
        }
        String str2 = z2().h;
        if (str2 != null) {
            FragmentSharedTextBinding fragmentSharedTextBinding14 = this.g;
            TextView textView5 = fragmentSharedTextBinding14 != null ? fragmentSharedTextBinding14.tvBookName : null;
            if (textView5 != null) {
                textView5.setText(str2);
            }
        }
        String str3 = z2().i;
        if (str3 != null) {
            FragmentSharedTextBinding fragmentSharedTextBinding15 = this.g;
            TextView textView6 = fragmentSharedTextBinding15 != null ? fragmentSharedTextBinding15.tvPublisher : null;
            if (textView6 != null) {
                String string = getString(R.string.share_text_footer);
                kb.e(string, "getString(R.string.share_text_footer)");
                String str4 = String.format(string, Arrays.copyOf(new Object[]{str3}, 1));
                kb.e(str4, "format(format, *args)");
                textView6.setText(str4);
            }
        }
        String str5 = z2().f;
        if (str5 != null) {
            FragmentSharedTextBinding fragmentSharedTextBinding16 = this.g;
            TextView textView7 = fragmentSharedTextBinding16 != null ? fragmentSharedTextBinding16.tvSelectedCharactersRoot : null;
            if (textView7 != null) {
                textView7.setText(str5);
            }
        }
        if (this.i) {
            FragmentSharedTextBinding fragmentSharedTextBinding17 = this.g;
            RecyclerView recyclerView2 = fragmentSharedTextBinding17 != null ? fragmentSharedTextBinding17.rvColors : null;
            if (recyclerView2 != null) {
                recyclerView2.setVisibility(0);
            }
            FragmentSharedTextBinding fragmentSharedTextBinding18 = this.g;
            textView = fragmentSharedTextBinding18 != null ? fragmentSharedTextBinding18.tvChoseColor : null;
            if (textView == null) {
                return;
            }
            textView.setVisibility(0);
            return;
        }
        FragmentSharedTextBinding fragmentSharedTextBinding19 = this.g;
        RecyclerView recyclerView3 = fragmentSharedTextBinding19 != null ? fragmentSharedTextBinding19.rvColors : null;
        if (recyclerView3 != null) {
            recyclerView3.setVisibility(8);
        }
        FragmentSharedTextBinding fragmentSharedTextBinding20 = this.g;
        textView = fragmentSharedTextBinding20 != null ? fragmentSharedTextBinding20.tvChoseColor : null;
        if (textView == null) {
            return;
        }
        textView.setVisibility(8);
    }

    @Override // defpackage.s42
    public final CharSequence v2() {
        String string = getResources().getString(R.string.share_text);
        kb.e(string, "getResources().getString(R.string.share_text)");
        return string;
    }

    public final Bitmap x2() {
        FragmentSharedTextBinding fragmentSharedTextBinding = this.g;
        ConstraintLayout constraintLayout = fragmentSharedTextBinding != null ? fragmentSharedTextBinding.clQuoteRoot : null;
        kb.c(constraintLayout);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(constraintLayout.getWidth(), constraintLayout.getHeight(), Bitmap.Config.ARGB_8888);
        constraintLayout.draw(new Canvas(bitmapCreateBitmap));
        return bitmapCreateBitmap;
    }

    public final void y2() {
        ImageView imageView;
        Bitmap bitmapX2 = x2();
        FragmentSharedTextBinding fragmentSharedTextBinding = this.g;
        if (fragmentSharedTextBinding == null || (imageView = fragmentSharedTextBinding.ivQuoteCardPreview) == null) {
            return;
        }
        ew2<Drawable> ew2VarC = qk2.f(this.a).c();
        ew2VarC.K = bitmapX2;
        ew2VarC.M = true;
        ew2VarC.x(sw2.x(el0.a)).B(imageView);
    }

    public final SharedTextViewModel z2() {
        return (SharedTextViewModel) this.j.getValue();
    }
}
