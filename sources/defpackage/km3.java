package defpackage;

import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StyleSpan;
import android.view.View;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.mybook.databinding.ItemMemberTopInfinityBinding;

/* JADX INFO: loaded from: classes2.dex */
public final class km3 extends eu3 {
    public final View b;
    public final MainActivity c;
    public kh3 d;
    public ItemMemberTopInfinityBinding e;

    public km3(View view, MainActivity mainActivity) {
        super(mainActivity);
        this.b = view;
        this.c = mainActivity;
        this.e = ItemMemberTopInfinityBinding.inflate(this.a);
        mc mcVarB = qk3.b();
        if (this.e != null) {
            c(mcVarB);
        }
    }

    @Override // defpackage.eu3
    public final View a() {
        return this.b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0053, code lost:
    
        r0 = new android.util.Pair(java.lang.Boolean.TRUE, java.lang.Integer.valueOf(r1.length() + 1));
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0044 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0050 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(android.text.SpannableStringBuilder r10, defpackage.mc r11) {
        /*
            Method dump skipped, instruction units count: 222
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.km3.b(android.text.SpannableStringBuilder, mc):void");
    }

    public final void c(mc mcVar) {
        kh3 kh3Var = this.d;
        if (kh3Var == null) {
            return;
        }
        int i = 0;
        if (kh3Var != null) {
            this.e.rootStateNormal.setVisibility(8);
            ((LinearLayout) this.b).removeAllViews();
            this.b.setPadding(0, 0, 0, 0);
            this.e.mainRoot.setVisibility(0);
            this.e.mainRoot.setBackgroundColor(mcVar.C(this.c));
            this.e.divider.setBackgroundColor(mcVar.u0(this.c));
            String strValueOf = String.valueOf(this.d.subscriptionBooksCount);
            String string = this.b.getResources().getString(R.string.infinity_books);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tf3.b(String.format(string, strValueOf)));
            spannableStringBuilder.setSpan(new ForegroundColorSpan(mcVar.r2(this.c)), 0, strValueOf.length(), 17);
            spannableStringBuilder.setSpan(new StyleSpan(1), 0, strValueOf.length(), 17);
            spannableStringBuilder.setSpan(new RelativeSizeSpan(1.4f), 0, strValueOf.length() + 1, 18);
            int length = (string.length() + strValueOf.length()) - 2;
            spannableStringBuilder.setSpan(new ForegroundColorSpan(mcVar.r2(this.c)), strValueOf.length(), length, 17);
            spannableStringBuilder.setSpan(new RelativeSizeSpan(0.9f), strValueOf.length(), length, 17);
            this.e.txtBookInfinity.setSpannableStringBuilder(spannableStringBuilder);
            this.e.imageBookInfinity.setColorFilter(mcVar.I0(this.c));
            ((LinearLayout) this.b).addView(this.e.getRoot());
        }
        kh3 kh3Var2 = this.d;
        int i2 = kh3Var2.deskState;
        if ((i2 == 1 || i2 == 2 || i2 == 3) && kh3Var2 != null) {
            ((LinearLayout) this.b).removeAllViews();
            this.e.divider.setBackgroundColor(mcVar.u0(this.c));
            int i3 = this.d.deskState;
            if (i3 == 1) {
                this.e.rootStateNormal.setVisibility(0);
                this.e.rootStateNormal.setBackground(mcVar.L(this.c));
                Drawable drawable = ContextCompat.getDrawable(this.c, R.drawable.ic_arrow_left_green);
                if (drawable != null) {
                    DrawableCompat.setTint(DrawableCompat.wrap(drawable).mutate(), ContextCompat.getColor(this.c, R.color.dark_orange));
                    SpannableString spannableStringL = qk2.l(this.c, ma0.m(this.d.subscriptionExtendTitle) ? this.c.getResources().getString(R.string.renewal) : this.d.subscriptionExtendTitle, drawable);
                    spannableStringL.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this.c, R.color.dark_orange)), 0, spannableStringL.length() - 1, 17);
                    this.e.txtRenewSubscription.setText(spannableStringL);
                    this.e.txtRenewSubscription.setOnClickListener(new hm3(this, 0));
                }
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(this.d.subscriptionMessage);
                b(spannableStringBuilder2, mcVar);
                this.e.txtSubscriptionRemainingTime.setSpannableStringBuilder(spannableStringBuilder2);
            } else if (i3 == 2) {
                this.e.rootStateNormal.setVisibility(0);
                this.e.rootStateNormal.setBackground(mcVar.L(this.c));
                Drawable drawable2 = ContextCompat.getDrawable(this.c, R.drawable.ic_arrow_left_green);
                if (drawable2 != null) {
                    DrawableCompat.setTint(DrawableCompat.wrap(drawable2).mutate(), ContextCompat.getColor(this.c, R.color.dark_orange));
                    SpannableString spannableStringL2 = qk2.l(this.c, ma0.m(this.d.subscriptionExtendTitle) ? this.c.getResources().getString(R.string.renewal) : this.d.subscriptionExtendTitle, drawable2);
                    spannableStringL2.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this.c, R.color.dark_orange)), 0, spannableStringL2.length() - 1, 17);
                    this.e.txtRenewSubscription.setText(spannableStringL2);
                    this.e.txtRenewSubscription.setOnClickListener(new jm3(this, i));
                }
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(this.d.subscriptionMessage);
                b(spannableStringBuilder3, mcVar);
                this.e.txtSubscriptionRemainingTime.setSpannableStringBuilder(spannableStringBuilder3);
            } else if (i3 == 3) {
                this.e.rootStateNormal.setVisibility(0);
                this.e.rootStateNormal.setBackground(mcVar.L(this.c));
                Drawable drawable3 = ContextCompat.getDrawable(this.c, R.drawable.ic_arrow_left_green);
                if (drawable3 != null) {
                    DrawableCompat.setTint(DrawableCompat.wrap(drawable3).mutate(), ContextCompat.getColor(this.c, R.color.cl_critical_subscription));
                    SpannableString spannableStringL3 = qk2.l(this.c, ma0.m(this.d.subscriptionExtendTitle) ? this.c.getResources().getString(R.string.renewal) : this.d.subscriptionExtendTitle, drawable3);
                    spannableStringL3.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this.c, R.color.cl_critical_subscription)), 0, spannableStringL3.length() - 1, 17);
                    this.e.txtRenewSubscription.setText(spannableStringL3);
                    this.e.txtRenewSubscription.setOnClickListener(new im3(this, i));
                }
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(this.d.subscriptionMessage);
                b(spannableStringBuilder4, mcVar);
                this.e.txtSubscriptionRemainingTime.setSpannableStringBuilder(spannableStringBuilder4);
            }
            ((LinearLayout) this.b).addView(this.e.getRoot());
        }
    }

    public final void d() {
        this.c.Z0(false, null);
    }
}
