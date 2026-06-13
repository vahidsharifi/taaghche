package defpackage;

import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.hl1;
import defpackage.zx2;
import ir.mservices.mybook.R;
import ir.mservices.mybook.databinding.FragmentBasePaginationBinding;
import ir.mservices.mybook.invitation.history.InvitationHistoryViewModel;
import ir.mservices.presentation.databinding.NoItemPaginationBinding;
import ir.taaghche.generics.base.MservicesActivity;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class nk1 extends qb1<jl1> implements fk1 {
    public static final /* synthetic */ int J = 0;
    public final bq1 F;
    public final fi3 G;
    public NoItemPaginationBinding H;
    public Map<Integer, View> I = new LinkedHashMap();

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[t6.c(3).length];
            iArr[0] = 1;
            iArr[1] = 2;
            a = iArr;
        }
    }

    public static final class b extends fp1 implements w31<gk1> {
        public static final b a = new b();

        public b() {
            super(0);
        }

        @Override // defpackage.w31
        public final gk1 invoke() {
            return new gk1();
        }
    }

    public static final class c extends fp1 implements w31<Fragment> {
        public final /* synthetic */ Fragment a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Fragment fragment) {
            super(0);
            this.a = fragment;
        }

        @Override // defpackage.w31
        public final Fragment invoke() {
            return this.a;
        }
    }

    public static final class d extends fp1 implements w31<ViewModelStoreOwner> {
        public final /* synthetic */ w31 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(w31 w31Var) {
            super(0);
            this.a = w31Var;
        }

        @Override // defpackage.w31
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.a.invoke();
        }
    }

    public static final class e extends fp1 implements w31<ViewModelStore> {
        public final /* synthetic */ bq1 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(bq1 bq1Var) {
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

    public static final class f extends fp1 implements w31<CreationExtras> {
        public final /* synthetic */ bq1 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(bq1 bq1Var) {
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

    public static final class g extends fp1 implements w31<ViewModelProvider.Factory> {
        public final /* synthetic */ Fragment a;
        public final /* synthetic */ bq1 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Fragment fragment, bq1 bq1Var) {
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

    public nk1() {
        bq1 bq1VarP = t81.p(new d(new c(this)));
        this.F = FragmentViewModelLazyKt.createViewModelLazy(this, at2.a(InvitationHistoryViewModel.class), new e(bq1VarP), new f(bq1VarP), new g(this, bq1VarP));
        this.G = (fi3) t81.o(b.a);
    }

    @Override // defpackage.t42
    public final void N2(mc mcVar) {
        kb.f(mcVar, "appTheme");
        U2().progressWheel.setBarColor(mcVar.l2(this.h));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.LinkedHashMap, java.util.Map<java.lang.Integer, android.view.View>] */
    @Override // defpackage.sj
    public final void O2() {
        this.I.clear();
    }

    @Override // defpackage.sj
    public final void Q2() {
        NoItemPaginationBinding noItemPaginationBindingInflate = NoItemPaginationBinding.inflate(W2());
        kb.e(noItemPaginationBindingInflate, "inflate(inflater)");
        this.H = noItemPaginationBindingInflate;
        mc mcVarB = qk3.b();
        NoItemPaginationBinding noItemPaginationBinding = this.H;
        if (noItemPaginationBinding == null) {
            kb.m("itemBinding");
            throw null;
        }
        noItemPaginationBinding.getRoot().setBackgroundColor(mcVarB.S1(this.h));
        noItemPaginationBinding.icon.setImageDrawable(mcVarB.e2(this.h));
        noItemPaginationBinding.title.setTextColor(mcVarB.Q1(this.h));
        NoItemPaginationBinding noItemPaginationBinding2 = this.H;
        if (noItemPaginationBinding2 == null) {
            kb.m("itemBinding");
            throw null;
        }
        View root = noItemPaginationBinding2.getRoot();
        kb.e(root, "itemBinding.root");
        P2(root);
    }

    @Override // defpackage.sj
    public final yj<jl1> R2() {
        return new ek1((DiffUtil.ItemCallback) this.G.getValue(), this);
    }

    @Override // defpackage.sj
    public final RecyclerView.ItemDecoration S2() {
        float dimensionPixelOffset = getResources().getDimensionPixelOffset(R.dimen.new_medium_padding);
        float dimensionPixelOffset2 = getResources().getDimensionPixelOffset(R.dimen.new_extra_large_padding);
        float dimensionPixelOffset3 = getResources().getDimensionPixelOffset(R.dimen.new_extra_large_padding);
        DisplayMetrics displayMetricsE = qk2.e(this.h);
        float f2 = displayMetricsE.widthPixels / displayMetricsE.xdpi;
        float f3 = displayMetricsE.heightPixels / displayMetricsE.ydpi;
        double dSqrt = Math.sqrt((f3 * f3) + (f2 * f2));
        int i = a.a[t6.b(dSqrt >= 9.5d ? 2 : dSqrt >= 6.5d ? 1 : 3)];
        if (i == 1) {
            MservicesActivity mservicesActivity = this.h;
            kb.e(mservicesActivity, "activity");
            return new qk1(mservicesActivity, (int) dimensionPixelOffset2);
        }
        if (i != 2) {
            MservicesActivity mservicesActivity2 = this.h;
            kb.e(mservicesActivity2, "activity");
            return new qk1(mservicesActivity2, (int) dimensionPixelOffset);
        }
        MservicesActivity mservicesActivity3 = this.h;
        kb.e(mservicesActivity3, "activity");
        return new qk1(mservicesActivity3, (int) dimensionPixelOffset3);
    }

    @Override // defpackage.sj
    public final xj Z2() {
        return e3();
    }

    @Override // defpackage.sj
    public final void a3() {
        super.a3();
        e3().k.observe(this, new Observer() { // from class: mk1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                nk1 nk1Var = this.a;
                Integer num = (Integer) obj;
                int i = nk1.J;
                kb.f(nk1Var, "this$0");
                nk1Var.h.Y();
                if (num != null && num.intValue() == -1) {
                    return;
                }
                yj<jl1> yjVarV2 = nk1Var.V2();
                kb.d(yjVarV2, "null cannot be cast to non-null type ir.mservices.mybook.invitation.history.adapters.InvitationAdapter");
                ek1 ek1Var = (ek1) yjVarV2;
                kb.e(num, "id");
                int iIntValue = num.intValue();
                List<jl1> items = ek1Var.snapshot().getItems();
                for (jl1 jl1Var : items) {
                    if (jl1Var.getId() == iIntValue) {
                        int iIndexOf = items.indexOf(jl1Var);
                        ek1Var.snapshot().getItems().get(iIndexOf).setUsed(true);
                        ek1Var.notifyItemChanged(iIndexOf);
                    }
                }
            }
        });
        e3().g.observe(this, new Observer() { // from class: jk1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                nk1 nk1Var = this.a;
                int i = nk1.J;
                kb.f(nk1Var, "this$0");
                nk1Var.h.Y();
            }
        });
        e3().a.observe(this, new Observer() { // from class: lk1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                nk1 nk1Var = this.a;
                int i = nk1.J;
                kb.f(nk1Var, "this$0");
                if (nk1Var.r) {
                    if (nk1Var.s) {
                        nk1Var.c3();
                        nk1Var.Q2();
                        return;
                    } else {
                        FragmentBasePaginationBinding fragmentBasePaginationBindingU2 = nk1Var.U2();
                        while (fragmentBasePaginationBindingU2.recycler.getItemDecorationCount() > 0) {
                            fragmentBasePaginationBindingU2.recycler.removeItemDecorationAt(0);
                        }
                        nk1Var.U2().recycler.addItemDecoration((RecyclerView.ItemDecoration) nk1Var.m.getValue());
                        return;
                    }
                }
                nk1Var.e3().getClass();
                if (wv2.m()) {
                    nk1Var.c3();
                    nk1Var.b3();
                    return;
                }
                nk1Var.c3();
                nk1Var.Y2();
                View root = nk1Var.X2().getRoot();
                kb.e(root, "noConnectionBinding.root");
                nk1Var.P2(root);
            }
        });
        e3().l.observe(this, new Observer() { // from class: kk1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                nk1 nk1Var = this.a;
                zx2 zx2Var = (zx2) obj;
                int i = nk1.J;
                kb.f(nk1Var, "this$0");
                if (zx2Var instanceof zx2.a) {
                    if (((zx2.a) zx2Var).a) {
                        nk1Var.M2();
                        return;
                    } else {
                        nk1Var.v2();
                        return;
                    }
                }
                if (zx2Var instanceof zx2.c) {
                    nk1Var.L2((String) ((zx2.c) zx2Var).a, null);
                } else {
                    boolean z = zx2Var instanceof zx2.b;
                }
            }
        });
    }

    public final InvitationHistoryViewModel e3() {
        return (InvitationHistoryViewModel) this.F.getValue();
    }

    @Override // defpackage.fk1
    public final void h(hl1 hl1Var) {
        boolean z;
        if (hl1Var instanceof hl1.b) {
            ma0.c(this.h, "Taaghche Coupon", ((hl1.b) hl1Var).a.getCoupon());
            MservicesActivity mservicesActivity = this.h;
            Toast.makeText(mservicesActivity, mservicesActivity.getString(R.string.copy_coupon), 1).show();
            return;
        }
        if (hl1Var instanceof hl1.a) {
            e3().getClass();
            if (wv2.m()) {
                this.h.Q(tf3.b(((hl1.a) hl1Var).a.getActivationTitle()), getResources().getString(R.string.confirm), getResources().getString(R.string.cancel), new ro(this, hl1Var, 2));
                return;
            } else {
                MservicesActivity mservicesActivity2 = this.h;
                mservicesActivity2.a(mservicesActivity2.getResources().getString(R.string.network_error), null);
                return;
            }
        }
        if (!wv2.m()) {
            L2(getResources().getString(R.string.network_error), null);
            return;
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(getResources().getString(R.string.google_play)));
        List<String> listH = ma0.h(this.h, intent);
        intent.setData(Uri.parse(getResources().getString(R.string.myket)));
        List<String> listH2 = ma0.h(this.h, intent);
        int i = 0;
        while (true) {
            try {
                ArrayList arrayList = (ArrayList) listH2;
                if (i >= arrayList.size()) {
                    break;
                }
                ArrayList arrayList2 = (ArrayList) listH;
                int size = arrayList2.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        z = false;
                        break;
                    }
                    String str = (String) arrayList2.get(i2);
                    String str2 = (String) arrayList.get(i);
                    if (str == null ? str2 == null : str.equalsIgnoreCase(str2)) {
                        z = true;
                        break;
                    }
                    i2++;
                }
                if (z) {
                    int i3 = i - 1;
                    arrayList.remove(i);
                    i = i3;
                }
                i++;
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        ((ArrayList) listH).addAll(listH2);
        InvitationHistoryViewModel invitationHistoryViewModelE3 = e3();
        invitationHistoryViewModelE3.getClass();
        invitationHistoryViewModelE3.l.setValue(new zx2.a(true));
        invitationHistoryViewModelE3.i.e(listH, new tk1(invitationHistoryViewModelE3));
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        kb.f(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        InvitationHistoryViewModel invitationHistoryViewModelE3 = e3();
        invitationHistoryViewModelE3.getClass();
        invitationHistoryViewModelE3.a.setValue(configuration);
    }

    @Override // defpackage.sj, defpackage.t42, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        U2().txtTotalCount.setBackgroundColor(qk3.b().S1(this.h));
        InvitationHistoryViewModel invitationHistoryViewModelE3 = e3();
        ok1 ok1Var = new ok1(this);
        invitationHistoryViewModelE3.getClass();
        invitationHistoryViewModelE3.j = ok1Var;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.LinkedHashMap, java.util.Map<java.lang.Integer, android.view.View>] */
    @Override // defpackage.sj, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.I.clear();
    }
}
