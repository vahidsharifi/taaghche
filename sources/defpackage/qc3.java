package defpackage;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.ScaleAnimation;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.widget.ViewPager2;
import defpackage.sd3;
import ir.mservices.mybook.R;
import ir.mservices.mybook.slider.IntroSliderActivity;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.components.indicator.CircleIndicator3;
import ir.mservices.presentation.views.ButtonWithLoading;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class qc3 extends View {
    public static final /* synthetic */ int y = 0;
    public FragmentActivity a;
    public sd3 b;
    public m70 c;
    public ViewGroup d;
    public LinearLayout e;
    public ViewPager2 f;
    public TextView g;
    public TextView h;
    public TextView i;
    public TextView j;
    public ButtonWithLoading k;
    public ButtonWithLoading l;
    public CircleIndicator3 m;
    public int n;
    public int o;
    public int p;
    public boolean q;
    public final n70 r;
    public lc3 s;

    public qc3(FragmentActivity fragmentActivity, sd3 sd3Var) {
        View childAt;
        kb.f(fragmentActivity, "activity");
        new LinkedHashMap();
        super(fragmentActivity);
        this.a = fragmentActivity;
        this.b = sd3Var;
        this.n = 222;
        n70 n70Var = new n70();
        this.r = n70Var;
        View viewInflate = this.a.getLayoutInflater().inflate(R.layout.intro_slider_activity, (ViewGroup) null);
        kb.d(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        this.d = viewGroup;
        this.e = (LinearLayout) viewGroup.findViewById(R.id.linear);
        ViewGroup viewGroup2 = this.d;
        this.f = viewGroup2 != null ? (ViewPager2) viewGroup2.findViewById(R.id.pager_slider) : null;
        ViewGroup viewGroup3 = this.d;
        this.g = viewGroup3 != null ? (TextView) viewGroup3.findViewById(R.id.txtTitle) : null;
        ViewGroup viewGroup4 = this.d;
        this.h = viewGroup4 != null ? (TextView) viewGroup4.findViewById(R.id.txtSkip) : null;
        ViewGroup viewGroup5 = this.d;
        this.i = viewGroup5 != null ? (TextView) viewGroup5.findViewById(R.id.txtDescription) : null;
        ViewGroup viewGroup6 = this.d;
        this.j = viewGroup6 != null ? (TextView) viewGroup6.findViewById(R.id.txtLogin) : null;
        ViewGroup viewGroup7 = this.d;
        this.k = viewGroup7 != null ? (ButtonWithLoading) viewGroup7.findViewById(R.id.btnSelectGenre) : null;
        ViewGroup viewGroup8 = this.d;
        this.l = viewGroup8 != null ? (ButtonWithLoading) viewGroup8.findViewById(R.id.btnContinue) : null;
        ViewGroup viewGroup9 = this.d;
        this.m = viewGroup9 != null ? (CircleIndicator3) viewGroup9.findViewById(R.id.indicator) : null;
        if (this.c == null) {
            this.c = new m70();
            FragmentActivity fragmentActivity2 = this.a;
            kb.d(fragmentActivity2, "null cannot be cast to non-null type ir.mservices.mybook.slider.IntroSliderActivity");
            n70Var.b(((IntroSliderActivity) fragmentActivity2).N().b(mw1.class).a(new oc3(this)));
        }
        FragmentActivity fragmentActivity3 = this.a;
        kb.d(fragmentActivity3, "null cannot be cast to non-null type ir.mservices.mybook.slider.IntroSliderActivity");
        n70Var.b(((IntroSliderActivity) fragmentActivity3).N().b(i83.class).a(new pc3(this)));
        this.q = this.b.showGenresButton;
        String string = this.a.getString(R.string.login_member_before);
        kb.e(string, "activity.getString(R.string.login_member_before)");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this.a, R.color.green)), spannableStringBuilder.length() - 4, spannableStringBuilder.length(), 33);
        TextView textView = this.j;
        if (textView != null) {
            textView.setSpannableStringBuilder(spannableStringBuilder);
        }
        this.s = new lc3();
        nc3 nc3Var = new nc3(this);
        lc3 lc3Var = this.s;
        if (lc3Var != null) {
            List<sd3.a> list = this.b.slides;
            kb.e(list, "splashResponse.slides");
            lc3Var.c = list;
            lc3Var.notifyDataSetChanged();
        }
        ViewPager2 viewPager2 = this.f;
        if (viewPager2 != null) {
            viewPager2.setAdapter(this.s);
        }
        ViewPager2 viewPager22 = this.f;
        if (viewPager22 != null) {
            viewPager22.registerOnPageChangeCallback(nc3Var);
        }
        ViewPager2 viewPager23 = this.f;
        if (viewPager23 != null) {
            viewPager23.setCurrentItem(0);
        }
        CircleIndicator3 circleIndicator3 = this.m;
        if (circleIndicator3 != null) {
            circleIndicator3.setViewPager(this.f);
        }
        ButtonWithLoading buttonWithLoading = this.k;
        int i = 6;
        if (buttonWithLoading != null) {
            buttonWithLoading.setOnClickListener(new br1(this, i));
        }
        ButtonWithLoading buttonWithLoading2 = this.l;
        if (buttonWithLoading2 != null) {
            buttonWithLoading2.setOnClickListener(new xx(this, 5));
        }
        TextView textView2 = this.j;
        if (textView2 != null) {
            textView2.setOnClickListener(new lg3(this, i));
        }
        TextView textView3 = this.h;
        if (textView3 != null) {
            textView3.setOnClickListener(new kg3(this, 9));
        }
        ViewPager2 viewPager24 = this.f;
        if (viewPager24 == null || (childAt = viewPager24.getChildAt(0)) == null) {
            return;
        }
        childAt.setOnTouchListener(new View.OnTouchListener() { // from class: mc3
            /* JADX WARN: Removed duplicated region for block: B:32:0x006c  */
            @Override // android.view.View.OnTouchListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final boolean onTouch(android.view.View r4, android.view.MotionEvent r5) {
                /*
                    r3 = this;
                    qc3 r4 = r3.a
                    java.lang.String r0 = "this$0"
                    defpackage.kb.f(r4, r0)
                    float r0 = r5.getX()
                    androidx.fragment.app.FragmentActivity r1 = r4.a
                    int r1 = defpackage.qk2.j(r1)
                    ir.mservices.presentation.TextView r2 = r4.h
                    if (r2 == 0) goto L1e
                    int r2 = r2.getWidth()
                    java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                    goto L1f
                L1e:
                    r2 = 0
                L1f:
                    defpackage.kb.c(r2)
                    int r2 = r2.intValue()
                    int r1 = r1 - r2
                    float r1 = (float) r1
                    r2 = 0
                    int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                    if (r0 <= 0) goto L6f
                    float r5 = r5.getY()
                    ir.mservices.presentation.TextView r0 = r4.h
                    if (r0 == 0) goto L3a
                    int r0 = r0.getHeight()
                    goto L3b
                L3a:
                    r0 = 0
                L3b:
                    float r0 = (float) r0
                    int r5 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
                    if (r5 >= 0) goto L6f
                    sd3 r5 = r4.b
                    java.util.List<sd3$a> r5 = r5.slides
                    r0 = 1
                    if (r5 == 0) goto L50
                    int r5 = r5.size()
                    r1 = 3
                    if (r5 != r1) goto L50
                    r5 = 1
                    goto L51
                L50:
                    r5 = 0
                L51:
                    if (r5 == 0) goto L58
                    int r5 = r4.p
                    r1 = 2
                    if (r5 == r1) goto L6c
                L58:
                    sd3 r5 = r4.b
                    java.util.List<sd3$a> r5 = r5.slides
                    if (r5 == 0) goto L65
                    int r5 = r5.size()
                    if (r5 != r0) goto L65
                    goto L66
                L65:
                    r0 = 0
                L66:
                    if (r0 == 0) goto L6f
                    int r5 = r4.p
                    if (r5 != 0) goto L6f
                L6c:
                    r4.b()
                L6f:
                    return r2
                */
                throw new UnsupportedOperationException("Method not decompiled: defpackage.mc3.onTouch(android.view.View, android.view.MotionEvent):boolean");
            }
        });
    }

    public final void a() {
        m70 m70Var = this.c;
        if (m70Var != null) {
            if (m70Var == null) {
                kb.m("compositeDisposable");
                throw null;
            }
            m70Var.dispose();
        }
        this.r.a();
    }

    public final void b() {
        FragmentActivity fragmentActivity = this.a;
        kb.d(fragmentActivity, "null cannot be cast to non-null type ir.mservices.mybook.slider.IntroSliderActivity");
        ((IntroSliderActivity) fragmentActivity).R();
    }

    public final void c(float f) {
        if (this.q) {
            ButtonWithLoading buttonWithLoading = this.k;
            if (buttonWithLoading != null) {
                buttonWithLoading.setVisibility(0);
            }
            ScaleAnimation scaleAnimation = new ScaleAnimation(f, f, f, f, 1, 0.5f, 1, 0.5f);
            scaleAnimation.setDuration(0L);
            scaleAnimation.setFillAfter(true);
            ButtonWithLoading buttonWithLoading2 = this.k;
            if (buttonWithLoading2 != null) {
                buttonWithLoading2.startAnimation(scaleAnimation);
            }
        }
    }

    public final void d(float f) {
        if (wv2.l()) {
            return;
        }
        TextView textView = this.j;
        if (textView != null) {
            textView.setVisibility(0);
        }
        AlphaAnimation alphaAnimation = new AlphaAnimation(f, f);
        alphaAnimation.setDuration(0L);
        alphaAnimation.setFillAfter(true);
        TextView textView2 = this.j;
        if (textView2 != null) {
            textView2.startAnimation(alphaAnimation);
        }
    }

    public final void e(float f) {
        if (wv2.l()) {
            return;
        }
        TextView textView = this.h;
        if (textView != null) {
            textView.setVisibility(0);
        }
        AlphaAnimation alphaAnimation = new AlphaAnimation(f, f);
        alphaAnimation.setDuration(0L);
        alphaAnimation.setFillAfter(true);
        TextView textView2 = this.h;
        if (textView2 != null) {
            textView2.startAnimation(alphaAnimation);
        }
    }

    public final FragmentActivity getActivity() {
        return this.a;
    }

    public final int getCurrentState() {
        return this.n;
    }

    public final View getRoot() {
        ViewGroup viewGroup = this.d;
        kb.c(viewGroup);
        return viewGroup;
    }

    public final sd3 getSplashResponse() {
        return this.b;
    }

    public final void setActivity(FragmentActivity fragmentActivity) {
        kb.f(fragmentActivity, "<set-?>");
        this.a = fragmentActivity;
    }

    public final void setSplashResponse(sd3 sd3Var) {
        kb.f(sd3Var, "<set-?>");
        this.b = sd3Var;
    }
}
