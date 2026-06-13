package ir.mservices.mybook.reader.epub.ui;

import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import butterknife.ButterKnife;
import butterknife.InjectView;
import butterknife.OnClick;
import butterknife.Optional;
import defpackage.Cdo;
import defpackage.a21;
import defpackage.am1;
import defpackage.eb1;
import defpackage.fm1;
import defpackage.fr0;
import defpackage.hr0;
import defpackage.ij3;
import defpackage.ir0;
import defpackage.l8;
import defpackage.ma0;
import defpackage.my1;
import defpackage.or0;
import defpackage.pr0;
import defpackage.qs0;
import defpackage.rs0;
import defpackage.u90;
import defpackage.yd2;
import defpackage.ze;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MyBookApplication;
import ir.mservices.mybook.reader.epub.EpubReaderActivity;
import ir.mservices.presentation.views.PagerSlidingTabStrip;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class EpubContentDialogFragment extends eb1 {

    @Optional
    @InjectView(R.id.epubTocBack)
    public ImageView back;
    public u90 f;
    public pr0 g;
    public yd2 h;
    public qs0 i;

    @Optional
    @InjectView(R.id.swipe_list_pager_indicator)
    public PagerSlidingTabStrip indicator;
    public String j;
    public String k;
    public ij3 l;
    public int o;
    public String p;
    public hr0 q;
    public f s;

    @Optional
    @InjectView(R.id.epubTocTitle)
    public TextView title;

    @Optional
    @InjectView(R.id.epubTocTopPanel)
    public View topPanel;

    @Optional
    @InjectView(R.id.epubTocList)
    public ViewPager viewPager;
    public boolean m = true;
    public boolean n = false;
    public int r = 1;
    public boolean y = false;
    public boolean z = false;
    public boolean A = false;

    public class a implements am1<qs0> {
        public a() {
        }

        @Override // defpackage.am1
        public final void a(qs0 qs0Var) {
            qs0 qs0Var2 = qs0Var;
            f fVar = EpubContentDialogFragment.this.s;
            if (fVar != null) {
                EpubReaderActivity epubReaderActivity = (EpubReaderActivity) fVar;
                epubReaderActivity.g0();
                EpubReaderActivity.n nVar = epubReaderActivity.H;
                nVar.h = null;
                or0 or0Var = nVar.b;
                fr0 fr0Var = (fr0) or0Var;
                nVar.f = fr0Var.r(fr0Var.k(qs0Var2), nVar.d.getEpubReaderView());
                l8 l8Var = nVar.c;
                if (l8Var != null) {
                    ((EpubReaderActivity.l) l8Var).b();
                }
                epubReaderActivity.L = true;
            }
            EpubContentDialogFragment.this.close();
        }
    }

    public class b implements am1<Cdo> {
        public b() {
        }

        @Override // defpackage.am1
        public final void a(Cdo cdo) {
            Cdo cdo2 = cdo;
            f fVar = EpubContentDialogFragment.this.s;
            if (fVar != null) {
                EpubReaderActivity epubReaderActivity = (EpubReaderActivity) fVar;
                epubReaderActivity.g0();
                epubReaderActivity.H.e(new yd2(cdo2.getChapterIndex(), cdo2.getStartAtomId(), cdo2.getStartOffset()));
                epubReaderActivity.L = true;
            }
            EpubContentDialogFragment.this.close();
        }
    }

    public class c implements Runnable {

        public class a implements Animation.AnimationListener {

            /* JADX INFO: renamed from: ir.mservices.mybook.reader.epub.ui.EpubContentDialogFragment$c$a$a, reason: collision with other inner class name */
            public class AnimationAnimationListenerC0147a implements Animation.AnimationListener {
                public AnimationAnimationListenerC0147a() {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationEnd(Animation animation) {
                    EpubContentDialogFragment.this.A = true;
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationStart(Animation animation) {
                    EpubContentDialogFragment.this.topPanel.setVisibility(0);
                }
            }

            public a() {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                alphaAnimation.setDuration(200L);
                alphaAnimation.setAnimationListener(new AnimationAnimationListenerC0147a());
                EpubContentDialogFragment.this.topPanel.startAnimation(alphaAnimation);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation) {
                EpubContentDialogFragment.this.z = true;
            }
        }

        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, -EpubContentDialogFragment.this.viewPager.getHeight(), 0.0f);
            translateAnimation.setDuration(400L);
            translateAnimation.setAnimationListener(new a());
            EpubContentDialogFragment.this.viewPager.startAnimation(translateAnimation);
        }
    }

    public class d implements ViewPager.OnPageChangeListener {
        public d() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageScrollStateChanged(int i) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageScrolled(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageSelected(int i) {
            EpubContentDialogFragment.this.r = i;
        }
    }

    public class e implements DialogInterface.OnKeyListener {
        public e() {
        }

        @Override // android.content.DialogInterface.OnKeyListener
        public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
            if (i != 4 || keyEvent.getAction() != 1) {
                return false;
            }
            EpubContentDialogFragment.this.close();
            return true;
        }
    }

    public interface f {
    }

    @OnClick({R.id.epubTocBack})
    public void close() {
        if (!this.z) {
            f fVar = this.s;
            if (fVar != null) {
                EpubReaderActivity epubReaderActivity = (EpubReaderActivity) fVar;
                if (epubReaderActivity.L) {
                    MyBookApplication.k(new my1(epubReaderActivity, 2));
                }
            }
            dismiss();
        }
        if (!this.A || this.y) {
            return;
        }
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, 0.0f, -this.viewPager.getHeight());
        translateAnimation.setDuration(300L);
        translateAnimation.setAnimationListener(new ir.mservices.mybook.reader.epub.ui.a(this));
        this.topPanel.setVisibility(4);
        this.viewPager.startAnimation(translateAnimation);
        this.y = true;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.i = fm1.g(this.h);
        Bundle arguments = getArguments();
        this.j = arguments.getString("CURRENT_THEME");
        this.k = arguments.getString("CURRENT_FONT");
        this.m = arguments.getBoolean("IS_RTL");
        this.o = arguments.getInt("BOOK_ID");
        this.p = arguments.getString("BOOK_TITLE");
        this.n = arguments.getBoolean("USE_TYPEFACE");
        this.l = EpubReaderActivity.V(this.j);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        rs0 rs0Var = new rs0();
        String str = this.j;
        String str2 = this.k;
        boolean z = this.m;
        Bundle bundle2 = new Bundle();
        bundle2.putString("CURRENT_THEME", str);
        bundle2.putString("CURRENT_FONT", str2);
        bundle2.putBoolean("IS_RTL", z);
        bundle2.putBoolean("USE_TYPEFACE", str2 == null);
        rs0Var.setArguments(bundle2);
        rs0Var.h = this.i;
        rs0Var.n = new a();
        rs0Var.o = this.g;
        ir0 ir0Var = new ir0();
        int i = this.o;
        String str3 = this.j;
        String str4 = this.k;
        boolean z2 = this.m;
        Bundle bundleC = ze.c("BOOK_ID", i, "CURRENT_THEME", str3);
        bundleC.putString("CURRENT_FONT", str4);
        bundleC.putBoolean("IS_RTL", z2);
        bundleC.putBoolean("USE_TYPEFACE", ma0.m(str4));
        ir0Var.setArguments(bundleC);
        pr0 pr0Var = this.g;
        hr0 hr0Var = this.q;
        ir0Var.o = this.h;
        ir0Var.n = pr0Var;
        ir0Var.p = hr0Var;
        ir0Var.q = new b();
        arrayList.add(ir0Var);
        arrayList2.add(getResources().getString(R.string.highlights));
        arrayList.add(rs0Var);
        arrayList2.add(getResources().getString(R.string.content));
        this.f = new u90(getChildFragmentManager(), arrayList, arrayList2);
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialog = new Dialog(getActivity(), android.R.style.Theme.Translucent.NoTitleBar);
        dialog.setOnKeyListener(new e());
        if (Build.VERSION.SDK_INT >= 21) {
            dialog.getWindow().addFlags(Integer.MIN_VALUE);
            Window window = dialog.getWindow();
            ij3 ij3Var = this.l;
            getActivity();
            window.setStatusBarColor(ij3Var.z());
            Window window2 = dialog.getWindow();
            ij3 ij3Var2 = this.l;
            getActivity();
            window2.setNavigationBarColor(ij3Var2.r());
        }
        return dialog;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_epub_toc, viewGroup, false);
        viewInflate.setBackgroundColor(this.l.k(getContext()));
        ButterKnife.inject(this, viewInflate);
        this.back.setColorFilter(this.l.h(getContext()));
        this.title.setTextColor(this.l.Q(getContext()));
        this.title.setTypeface(this.n ? Typeface.DEFAULT : a21.a(getContext(), this.k));
        this.title.setText(this.p);
        this.topPanel.setBackgroundColor(this.l.k(getContext()));
        this.viewPager.setBackgroundColor(this.l.k(getContext()));
        this.viewPager.post(new c());
        this.viewPager.setAdapter(this.f);
        this.indicator.setViewPager(this.viewPager);
        this.indicator.c(this.n ? Typeface.DEFAULT : a21.a(getActivity(), this.k));
        this.indicator.setBackgroundColor(this.l.k(getContext()));
        PagerSlidingTabStrip pagerSlidingTabStrip = this.indicator;
        ij3 ij3Var = this.l;
        getContext();
        pagerSlidingTabStrip.setTextColor(ij3Var.n());
        this.indicator.setTabTextColorSelected(this.l.P(getContext()));
        this.indicator.setIndicatorColor(this.l.P(getContext()));
        if (this.j.equals("Gray")) {
            this.indicator.setTextColor(Color.rgb(200, 200, 200));
            this.indicator.setTabTextColorSelected(-1);
            this.indicator.setIndicatorColor(-1);
        }
        this.viewPager.setCurrentItem(this.r);
        this.viewPager.addOnPageChangeListener(new d());
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.s = null;
        super.onDismiss(dialogInterface);
    }
}
