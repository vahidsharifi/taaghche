package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.core.content.ContextCompat;
import carbon.widget.ImageView;
import defpackage.vl1;
import ir.mservices.mybook.R;
import ir.mservices.mybook.fragments.bookDetails.viewHolders.BookDetailsCommentViewHolder;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.components.ThemeLayout;
import ir.mservices.presentation.theme.ThemeActivity;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class mn implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ mn(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                ((nn) this.b).c((qy0) this.c);
                return;
            case 1:
                je jeVar = (je) this.b;
                an anVar = (an) this.c;
                int i = je.r;
                jeVar.getClass();
                if (anVar.eventName != null) {
                    da.b(jeVar.j.getId(), jeVar.i.e.d().id);
                }
                jeVar.i.H(anVar.destination);
                return;
            case 2:
                BookDetailsCommentViewHolder bookDetailsCommentViewHolder = (BookDetailsCommentViewHolder) this.b;
                jp jpVar = (jp) this.c;
                int i2 = BookDetailsCommentViewHolder.h;
                bookDetailsCommentViewHolder.getClass();
                String str = jpVar.isAudioBook() ? "Audio" : "Text";
                int id = jpVar.getId();
                int i3 = bookDetailsCommentViewHolder.d.g.d().id;
                xm xmVar = da.e;
                if (xmVar != null) {
                    xmVar.c("bd_click_review", xmVar.d(id, i3, str));
                }
                c60 c60Var = new c60();
                Bundle bundle = new Bundle();
                bundle.putSerializable("BOOK_WRAPPER_KEY", jpVar);
                c60Var.setArguments(bundle);
                bookDetailsCommentViewHolder.b.V(c60Var);
                return;
            case 3:
                ThemeLayout themeLayout = (ThemeLayout) this.b;
                Context context = (Context) this.c;
                int i4 = ThemeLayout.j;
                kb.f(themeLayout, "this$0");
                kb.f(context, "$context");
                ImageView imageView = themeLayout.b;
                if (imageView == null) {
                    kb.m("imgClassic");
                    throw null;
                }
                imageView.setImageDrawable(ContextCompat.getDrawable(context, R.drawable.ic_classic_not_selected));
                ImageView imageView2 = themeLayout.e;
                if (imageView2 == null) {
                    kb.m("imgNight");
                    throw null;
                }
                imageView2.setImageDrawable(ContextCompat.getDrawable(context, R.drawable.ic_night_not_selected));
                ImageView imageView3 = themeLayout.c;
                if (imageView3 == null) {
                    kb.m("imgLight");
                    throw null;
                }
                imageView3.setImageDrawable(ContextCompat.getDrawable(context, R.drawable.ic_light_selected));
                ImageView imageView4 = themeLayout.b;
                if (imageView4 == null) {
                    kb.m("imgClassic");
                    throw null;
                }
                imageView4.setElevation(qk2.c(3.0f, context));
                ImageView imageView5 = themeLayout.e;
                if (imageView5 == null) {
                    kb.m("imgNight");
                    throw null;
                }
                imageView5.setElevation(qk2.c(3.0f, context));
                ImageView imageView6 = themeLayout.c;
                if (imageView6 == null) {
                    kb.m("imgLight");
                    throw null;
                }
                imageView6.setElevation(qk2.c(6.0f, context));
                TextView textView = themeLayout.g;
                if (textView == null) {
                    kb.m("txtLight");
                    throw null;
                }
                textView.setTextColor(qk3.b().Q1(context));
                TextView textView2 = themeLayout.h;
                if (textView2 == null) {
                    kb.m("txtNight");
                    throw null;
                }
                textView2.setTextColor(qk3.b().S(context));
                TextView textView3 = themeLayout.i;
                if (textView3 == null) {
                    kb.m("txtClassic");
                    throw null;
                }
                textView3.setTextColor(qk3.b().S(context));
                ThemeActivity themeActivityA = themeLayout.a(context);
                if (themeActivityA != null) {
                    qk3.l(themeActivityA, 1, qk2.p(view));
                }
                bl2.h("Light");
                return;
            default:
                en0 en0Var = (en0) this.b;
                vi2 vi2Var = (vi2) this.c;
                int i5 = vi2.j;
                kb.f(en0Var, "$dlStateSwitcher");
                kb.f(vi2Var, "this$0");
                dn0 dn0VarB = en0Var.b();
                if (dn0VarB instanceof cn0) {
                    vi2Var.f.z1(vl1.c.a, en0Var, vi2Var.getAdapterPosition());
                    return;
                } else if (dn0VarB instanceof qm0) {
                    vi2Var.f.z1(vl1.a.a, en0Var, vi2Var.getAdapterPosition());
                    return;
                } else {
                    if (dn0VarB instanceof fn0) {
                        vi2Var.f.z1(vl1.b.a, en0Var, vi2Var.getAdapterPosition());
                        return;
                    }
                    return;
                }
        }
    }
}
