package defpackage;

import android.content.Context;
import android.view.View;
import androidx.core.content.ContextCompat;
import carbon.widget.ImageView;
import defpackage.hl1;
import defpackage.rr1;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.components.ThemeLayout;
import ir.mservices.presentation.theme.ThemeActivity;
import ir.taaghche.generics.base.d;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class t31 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ t31(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i;
        int i2 = 1;
        switch (this.a) {
            case 0:
                u31 u31Var = (u31) this.b;
                ei eiVar = (ei) this.c;
                u31Var.getClass();
                pk0 destination = eiVar.getDestination();
                if (wv2.m() || ((i = destination.type) != 3 && i != 15)) {
                    i2 = 0;
                }
                if (i2 != 0) {
                    d.c(u31Var.c, R.string.network_error, null, null, null);
                    return;
                } else {
                    u31Var.c.l0(destination, view, false);
                    return;
                }
            case 1:
                fk1 fk1Var = (fk1) this.b;
                jl1 jl1Var = (jl1) this.c;
                int i3 = gp.b;
                kb.f(fk1Var, "$listener");
                kb.f(jl1Var, "$item");
                fk1Var.h(new hl1.b(jl1Var));
                return;
            case 2:
                rr1 rr1Var = (rr1) this.b;
                qr1 qr1Var = (qr1) this.c;
                int i4 = rr1.a.f;
                kb.f(rr1Var, "this$0");
                kb.f(qr1Var, "$category");
                Context context = rr1Var.a;
                kb.d(context, "null cannot be cast to non-null type ir.mservices.mybook.core.MainActivity");
                MainActivity mainActivity = (MainActivity) context;
                int i5 = qr1Var.a;
                if (i5 == 8) {
                    mainActivity.V(new pp());
                    return;
                } else {
                    mainActivity.U0(i5, qr1Var.b);
                    return;
                }
            case 3:
                ti3 ti3Var = (ti3) this.b;
                ut1 ut1Var = (ut1) this.c;
                int i6 = ti3.Q;
                ti3Var.getClass();
                ArrayList arrayList = new ArrayList();
                for (int i7 = 0; i7 < ut1Var.b.size(); i7++) {
                    md3 md3Var = ut1Var.b.get(i7);
                    arrayList.add(new d.C0154d(md3Var.title, md3Var.id == ti3Var.G, new w62(ti3Var, md3Var, i2)));
                }
                ti3Var.h.P(arrayList);
                return;
            default:
                ThemeLayout themeLayout = (ThemeLayout) this.b;
                Context context2 = (Context) this.c;
                int i8 = ThemeLayout.j;
                kb.f(themeLayout, "this$0");
                kb.f(context2, "$context");
                ImageView imageView = themeLayout.b;
                if (imageView == null) {
                    kb.m("imgClassic");
                    throw null;
                }
                imageView.setImageDrawable(ContextCompat.getDrawable(context2, R.drawable.ic_classic_not_selected));
                ImageView imageView2 = themeLayout.e;
                if (imageView2 == null) {
                    kb.m("imgNight");
                    throw null;
                }
                imageView2.setImageDrawable(ContextCompat.getDrawable(context2, R.drawable.ic_night_selected));
                ImageView imageView3 = themeLayout.c;
                if (imageView3 == null) {
                    kb.m("imgLight");
                    throw null;
                }
                imageView3.setImageDrawable(ContextCompat.getDrawable(context2, R.drawable.ic_light_not_selected));
                ImageView imageView4 = themeLayout.b;
                if (imageView4 == null) {
                    kb.m("imgClassic");
                    throw null;
                }
                imageView4.setElevation(qk2.c(3.0f, context2));
                ImageView imageView5 = themeLayout.e;
                if (imageView5 == null) {
                    kb.m("imgNight");
                    throw null;
                }
                imageView5.setElevation(qk2.c(6.0f, context2));
                ImageView imageView6 = themeLayout.c;
                if (imageView6 == null) {
                    kb.m("imgLight");
                    throw null;
                }
                imageView6.setElevation(qk2.c(3.0f, context2));
                TextView textView = themeLayout.g;
                if (textView == null) {
                    kb.m("txtLight");
                    throw null;
                }
                textView.setTextColor(qk3.b().S(context2));
                TextView textView2 = themeLayout.h;
                if (textView2 == null) {
                    kb.m("txtNight");
                    throw null;
                }
                textView2.setTextColor(qk3.b().Q1(context2));
                TextView textView3 = themeLayout.i;
                if (textView3 == null) {
                    kb.m("txtClassic");
                    throw null;
                }
                textView3.setTextColor(qk3.b().S(context2));
                ThemeActivity themeActivityA = themeLayout.a(context2);
                if (themeActivityA != null) {
                    qk3.l(themeActivityA, 2, qk2.p(view));
                }
                bl2.h("Night");
                return;
        }
    }
}
