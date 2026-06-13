package ir.mservices.mybook.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.viewpager.widget.ViewPager;
import butterknife.ButterKnife;
import butterknife.InjectView;
import butterknife.Optional;
import carbon.widget.FrameLayout;
import defpackage.ap;
import defpackage.b21;
import defpackage.c60;
import defpackage.f5;
import defpackage.f8;
import defpackage.hl;
import defpackage.ma0;
import defpackage.mc;
import defpackage.on2;
import defpackage.q1;
import defpackage.qk2;
import defpackage.tc1;
import defpackage.u90;
import defpackage.uw0;
import defpackage.zo1;
import ir.mservices.mybook.R;
import ir.mservices.presentation.views.OverlayCircleView;
import ir.mservices.presentation.views.PagerSlidingTabStrip;
import ir.taaghche.generics.base.MservicesActivity;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class ProfilePagerFragment extends tc1 implements f8 {
    public static int B = 0;
    public static int C = 1;
    public u90 A;

    @Optional
    @InjectView(R.id.swipe_list_pager_indicator)
    public PagerSlidingTabStrip indicator;
    public OverlayCircleView p;
    public int q = C;
    public int r;
    public String s;

    @Optional
    @InjectView(R.id.viewPager)
    public ViewPager viewPager;
    public String y;
    public String z;

    public class a implements ViewPager.OnPageChangeListener {
        public a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageScrollStateChanged(int i) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageScrolled(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageSelected(int i) {
            ProfilePagerFragment.this.q = i;
        }
    }

    @Override // defpackage.t42
    public final void I2(View view, int i) {
        if (i == 0) {
            hl hlVar = new hl();
            hlVar.y = this;
            hlVar.y2(ap.k(this.s), ma0.d(this.s), qk2.p(view), true);
            hlVar.show(getChildFragmentManager(), "ProfileFragment");
        }
    }

    @Override // defpackage.f8
    public final void J0() {
        this.p.setVisibility(0);
    }

    @Override // defpackage.t42
    public final boolean K2() {
        return true;
    }

    @Override // defpackage.t42
    public final void N2(mc mcVar) {
        this.indicator.setBackgroundColor(mcVar.S1(this.h));
        this.indicator.setTextColor(mcVar.S(this.h));
        this.indicator.setTabTextColorSelected(mcVar.Q1(this.h));
        this.indicator.setDividerColor(mcVar.u0(this.h));
    }

    @Override // defpackage.f8
    public final void a0() {
        this.p.setVisibility(8);
    }

    @Override // defpackage.t42, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.q = arguments.getInt("DEFAULT_TAB", C);
            this.r = arguments.getInt("ACCOUNT_ID", -1);
            this.s = arguments.getString("ACCOUNT_IMAGE_ID");
            this.y = arguments.getString("ACCOUNT_NICKNAME");
            this.z = arguments.getString("PLACE_HOLDER_NAME");
            arguments.getBoolean("ACCOUNT_VERIFIED", false);
        }
        super.onCreate(bundle);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (this.r == this.c.d().id) {
            on2 on2Var = new on2();
            on2Var.setArguments(on2.u3(2, 0, 0, ""));
            on2Var.y = false;
            arrayList.add(on2Var);
            arrayList2.add(getResources().getString(R.string.liked_quotes));
            B++;
            int i = C + 1;
            C = i;
            this.q = i;
        }
        on2 on2Var2 = new on2();
        on2Var2.y = false;
        on2Var2.setArguments(on2.u3(1, this.r, 0, ""));
        arrayList.add(on2Var2);
        arrayList2.add(getResources().getString(R.string.quotes));
        c60 c60Var = new c60();
        c60Var.y = false;
        int i2 = this.r;
        Bundle bundle2 = new Bundle();
        bundle2.putInt("ACCOUNT_ID", i2);
        bundle2.putString("TITLE", "");
        c60Var.setArguments(bundle2);
        arrayList.add(c60Var);
        arrayList2.add(getResources().getString(R.string.comments));
        this.A = new u90(getChildFragmentManager(), arrayList, arrayList2);
        this.h.Z();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public final View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_pager, viewGroup, false);
        ButterKnife.inject(this, viewInflate);
        this.viewPager.setAdapter(this.A);
        this.indicator.setViewPager(this.viewPager);
        this.indicator.c(b21.a(getContext(), "Nazanintar"));
        this.viewPager.setCurrentItem(this.q);
        this.viewPager.setOffscreenPageLimit(this.A.getCount() - 1);
        this.viewPager.addOnPageChangeListener(new a());
        return viewInflate;
    }

    @Override // defpackage.t42, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        f5 f5VarA = f5.a(this.h);
        y2();
        getResources().getString(R.string.on_screen_view);
        String.valueOf(this.r);
        f5VarA.getClass();
        MservicesActivity mservicesActivity = this.h;
        if (uw0.a == null) {
            uw0.a = new uw0(mservicesActivity);
        }
        uw0 uw0Var = uw0.a;
        this.c.d().getUsername();
        String.valueOf(this.r);
        uw0Var.getClass();
    }

    @Override // defpackage.t42
    public final ArrayList<q1> w2() {
        ArrayList<q1> arrayList = new ArrayList<>();
        int i = zo1.e0;
        this.p = new OverlayCircleView(this.h);
        int iC = qk2.c(8.0f, this.h);
        int i2 = iC * 2;
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.action_bar_height) - i2;
        this.p = new OverlayCircleView(this.h);
        FrameLayout.d dVar = new FrameLayout.d(dimensionPixelSize, dimensionPixelSize);
        dVar.setMargins(iC, iC, i2, iC);
        this.p.setLayoutParams(dVar);
        this.p.getCurrentImage().b(ap.k(this.s), "", this.r, this.z, false, true, true, null);
        this.p.setElevation(qk2.c(2.0f, this.h));
        this.p.setCornerRadius(qk2.c(dimensionPixelSize / 2, this.h));
        arrayList.add(new q1(0, 1, this.p));
        return arrayList;
    }

    @Override // defpackage.t42
    public final CharSequence y2() {
        return this.r == this.c.d().id ? getResources().getString(R.string.activities_page) : getResources().getString(R.string.profile_page);
    }

    @Override // defpackage.t42
    public final CharSequence z2() {
        return this.y;
    }
}
