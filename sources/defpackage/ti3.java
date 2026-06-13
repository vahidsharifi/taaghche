package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewpager.widget.ViewPager;
import carbon.widget.ImageView;
import defpackage.to;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.views.PagerSlidingTabStrip;
import ir.taaghche.core.session.ConnectivityMonitor;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class ti3 extends od1 implements ConnectivityMonitor.a {
    public static final /* synthetic */ int Q = 0;
    public TextView A;
    public View B;
    public ImageView C;
    public ImageView D;
    public u90 E;
    public ry0 F;
    public String H;
    public int I;
    public kh3 J;
    public to L;
    public to M;
    public ConnectivityMonitor N;
    public View p;
    public View q;
    public View r;
    public PagerSlidingTabStrip s;
    public View y;
    public android.widget.ImageView z;
    public int G = 0;
    public int K = 1;
    public boolean O = false;
    public boolean P = true;

    public class a implements to.b {
        public a() {
            int i = ti3.Q;
            ti3.this.h.getResources().getDimension(R.dimen.action_bar_height);
        }
    }

    public class b implements ViewPager.OnPageChangeListener {
        public b() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageScrollStateChanged(int i) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageScrolled(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageSelected(int i) {
            ti3.this.K = i;
        }
    }

    public class c extends AnimatorListenerAdapter {
        public c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            ti3.this.q.setVisibility(0);
            ti3.this.s.setVisibility(0);
        }
    }

    public class d extends AnimatorListenerAdapter {
        public d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            ti3.this.q.setVisibility(8);
            ti3.this.s.setVisibility(8);
        }
    }

    @Override // ir.taaghche.core.session.ConnectivityMonitor.a
    public final void E0() {
        if (this.P) {
            return;
        }
        this.L.n3();
        this.M.n3();
        Q2();
    }

    @Override // defpackage.t42
    public final void N2(mc mcVar) {
        this.p.setBackgroundColor(mcVar.S1(this.h));
        this.s.setBackgroundColor(mcVar.S1(this.h));
        this.s.setTextColor(mcVar.S(this.h));
        this.s.setTabTextColorSelected(mcVar.Q1(this.h));
        this.s.setDividerColor(mcVar.u0(this.h));
        View view = this.y;
        if (view != null) {
            view.setBackground(mcVar.P(this.h));
            this.A.setTextColor(mcVar.A(this.h));
            this.z.setColorFilter(mcVar.A(this.h));
            this.C.setColorFilter(mcVar.A(this.h));
            this.D.setColorFilter(mcVar.A(this.h));
            this.r.setBackgroundColor(mcVar.u0(this.h));
        }
    }

    public final void P2() {
        this.P = false;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(100L);
        valueAnimatorOfFloat.addListener(new d());
        valueAnimatorOfFloat.addUpdateListener(new qs(this, 6));
        valueAnimatorOfFloat.start();
    }

    public final void Q2() {
        this.P = true;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(700L);
        valueAnimatorOfFloat.addListener(new c());
        valueAnimatorOfFloat.addUpdateListener(new gv(this, 6));
        valueAnimatorOfFloat.start();
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (wv2.m()) {
            return;
        }
        P2();
    }

    @Override // defpackage.t42, androidx.fragment.app.Fragment
    public final void onCreate(@Nullable Bundle bundle) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.G = arguments.getInt("ORDER");
            this.F = (ry0) arguments.getSerializable("FILTERS");
            this.H = arguments.getString("TITLE", "");
            this.I = arguments.getInt("DESTINATION");
            this.J = (kh3) arguments.getSerializable("GET_EVERYTHING_RESPONSE");
            this.F.getFiltersString();
            if (this.F == null) {
                this.F = new ry0();
            }
        }
        super.onCreate(bundle);
        a aVar = new a();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        to toVar = new to();
        this.M = toVar;
        ry0 ry0Var = new ry0();
        ry0Var.addAll(this.F);
        ry0Var.addItem(21, 1, null);
        toVar.setArguments(to.w3(ry0Var, this.G, this.H, this.I, null));
        to toVar2 = this.M;
        toVar2.U = aVar;
        arrayList.add(toVar2);
        arrayList2.add(this.h.getString(R.string.audioBooks));
        to toVar3 = new to();
        this.L = toVar3;
        ry0 ry0Var2 = new ry0();
        ry0Var2.addAll(this.F);
        ry0Var2.addItem(21, 0, null);
        toVar3.setArguments(to.w3(ry0Var2, this.G, this.H, this.I, this.J));
        to toVar4 = this.L;
        toVar4.U = aVar;
        arrayList.add(toVar4);
        arrayList2.add(this.h.getString(R.string.textBooks));
        this.E = new u90(getChildFragmentManager(), arrayList, arrayList2);
        this.h.Z();
        this.N.a(this);
        this.h.registerReceiver(this.N, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public final View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View view = this.p;
        if (view != null) {
            return view;
        }
        View viewInflate = layoutInflater.inflate(R.layout.tab_booklist_fragment, viewGroup, false);
        this.p = viewInflate;
        this.q = viewInflate.findViewById(R.id.topPanel);
        ViewPager viewPager = (ViewPager) this.p.findViewById(R.id.viewPager);
        this.s = (PagerSlidingTabStrip) this.p.findViewById(R.id.indicator);
        this.y = this.p.findViewById(R.id.sortBtn);
        this.z = (android.widget.ImageView) this.p.findViewById(R.id.itemListFilterBtnIcon);
        this.A = (TextView) this.p.findViewById(R.id.itemListFilterBtnTitle);
        this.B = this.p.findViewById(R.id.typeBtn);
        this.C = (ImageView) this.p.findViewById(R.id.rowIcon);
        this.D = (ImageView) this.p.findViewById(R.id.cellIcon);
        this.r = this.p.findViewById(R.id.divider);
        viewPager.setAdapter(this.E);
        this.s.setViewPager(viewPager);
        viewPager.setCurrentItem(this.K);
        viewPager.addOnPageChangeListener(new b());
        return this.p;
    }

    @Override // ir.taaghche.core.session.ConnectivityMonitor.a
    public final void s1() {
    }

    @Override // defpackage.t42
    public final CharSequence z2() {
        return this.H;
    }
}
