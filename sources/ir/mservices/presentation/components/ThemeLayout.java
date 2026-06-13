package ir.mservices.presentation.components;

import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import carbon.widget.ImageView;
import defpackage.kb;
import defpackage.mn;
import defpackage.qk2;
import defpackage.qk3;
import defpackage.t31;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.components.ThemeLayout;
import ir.mservices.presentation.theme.ThemeActivity;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class ThemeLayout extends FrameLayout {
    public static final /* synthetic */ int j = 0;
    public LinearLayout a;
    public ImageView b;
    public ImageView c;
    public android.widget.ImageView d;
    public ImageView e;
    public TextView f;
    public TextView g;
    public TextView h;
    public TextView i;

    public ThemeLayout(Context context, AttributeSet attributeSet) {
        kb.f(context, "context");
        new LinkedHashMap();
        super(context, attributeSet);
        b(context);
    }

    public final ThemeActivity a(Context context) {
        if (context == null) {
            return null;
        }
        if (context instanceof AppCompatActivity) {
            return (ThemeActivity) context;
        }
        if (context instanceof ContextWrapper) {
            return a(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    public final void b(final Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.theme_setting, (ViewGroup) this, true);
        View viewFindViewById = viewInflate.findViewById(R.id.themeFrame);
        kb.e(viewFindViewById, "root.findViewById(R.id.themeFrame)");
        this.a = (LinearLayout) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.themeSettingIcon);
        kb.e(viewFindViewById2, "root.findViewById(R.id.themeSettingIcon)");
        this.d = (android.widget.ImageView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.imgClassic);
        kb.e(viewFindViewById3, "root.findViewById(R.id.imgClassic)");
        this.b = (ImageView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R.id.imgNight);
        kb.e(viewFindViewById4, "root.findViewById(R.id.imgNight)");
        this.e = (ImageView) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(R.id.imgLight);
        kb.e(viewFindViewById5, "root.findViewById(R.id.imgLight)");
        this.c = (ImageView) viewFindViewById5;
        View viewFindViewById6 = viewInflate.findViewById(R.id.themeSetting);
        kb.e(viewFindViewById6, "root.findViewById(R.id.themeSetting)");
        this.f = (TextView) viewFindViewById6;
        View viewFindViewById7 = viewInflate.findViewById(R.id.txtLight);
        kb.e(viewFindViewById7, "root.findViewById(R.id.txtLight)");
        this.g = (TextView) viewFindViewById7;
        View viewFindViewById8 = viewInflate.findViewById(R.id.txtNight);
        kb.e(viewFindViewById8, "root.findViewById(R.id.txtNight)");
        this.h = (TextView) viewFindViewById8;
        View viewFindViewById9 = viewInflate.findViewById(R.id.txtClassic);
        kb.e(viewFindViewById9, "root.findViewById(R.id.txtClassic)");
        this.i = (TextView) viewFindViewById9;
        c(context);
        d(context);
        ImageView imageView = this.c;
        if (imageView == null) {
            kb.m("imgLight");
            throw null;
        }
        imageView.setOnClickListener(new mn(this, context, 3));
        ImageView imageView2 = this.e;
        if (imageView2 == null) {
            kb.m("imgNight");
            throw null;
        }
        imageView2.setOnClickListener(new t31(this, context, 4));
        ImageView imageView3 = this.b;
        if (imageView3 != null) {
            imageView3.setOnClickListener(new View.OnClickListener() { // from class: pk3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ThemeLayout themeLayout = this.a;
                    Context context2 = context;
                    int i = ThemeLayout.j;
                    kb.f(themeLayout, "this$0");
                    kb.f(context2, "$context");
                    ImageView imageView4 = themeLayout.b;
                    if (imageView4 == null) {
                        kb.m("imgClassic");
                        throw null;
                    }
                    imageView4.setImageDrawable(ContextCompat.getDrawable(context2, R.drawable.ic_classic_selected));
                    ImageView imageView5 = themeLayout.e;
                    if (imageView5 == null) {
                        kb.m("imgNight");
                        throw null;
                    }
                    imageView5.setImageDrawable(ContextCompat.getDrawable(context2, R.drawable.ic_night_not_selected));
                    ImageView imageView6 = themeLayout.c;
                    if (imageView6 == null) {
                        kb.m("imgLight");
                        throw null;
                    }
                    imageView6.setImageDrawable(ContextCompat.getDrawable(context2, R.drawable.ic_light_not_selected));
                    ImageView imageView7 = themeLayout.b;
                    if (imageView7 == null) {
                        kb.m("imgClassic");
                        throw null;
                    }
                    imageView7.setElevation(qk2.c(6.0f, context2));
                    ImageView imageView8 = themeLayout.e;
                    if (imageView8 == null) {
                        kb.m("imgNight");
                        throw null;
                    }
                    imageView8.setElevation(qk2.c(3.0f, context2));
                    ImageView imageView9 = themeLayout.c;
                    if (imageView9 == null) {
                        kb.m("imgLight");
                        throw null;
                    }
                    imageView9.setElevation(qk2.c(3.0f, context2));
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
                    textView2.setTextColor(qk3.b().S(context2));
                    TextView textView3 = themeLayout.i;
                    if (textView3 == null) {
                        kb.m("txtClassic");
                        throw null;
                    }
                    textView3.setTextColor(qk3.b().Q1(context2));
                    ThemeActivity themeActivityA = themeLayout.a(context2);
                    if (themeActivityA != null) {
                        qk3.l(themeActivityA, 3, qk2.p(view));
                    }
                    bl2.h("Classic");
                }
            });
        } else {
            kb.m("imgClassic");
            throw null;
        }
    }

    public final void c(Context context) {
        LinearLayout linearLayout = this.a;
        if (linearLayout == null) {
            kb.m("themeFrame");
            throw null;
        }
        linearLayout.setBackgroundColor(qk3.b().B(context));
        TextView textView = this.g;
        if (textView == null) {
            kb.m("txtLight");
            throw null;
        }
        textView.setTextColor(qk3.b().S(context));
        TextView textView2 = this.h;
        if (textView2 == null) {
            kb.m("txtNight");
            throw null;
        }
        textView2.setTextColor(qk3.b().S(context));
        TextView textView3 = this.i;
        if (textView3 == null) {
            kb.m("txtClassic");
            throw null;
        }
        textView3.setTextColor(qk3.b().S(context));
        TextView textView4 = this.f;
        if (textView4 == null) {
            kb.m("themeSetting");
            throw null;
        }
        textView4.setTextColor(qk3.b().Q1(context));
        android.widget.ImageView imageView = this.d;
        if (imageView == null) {
            kb.m("themeSettingIcon");
            throw null;
        }
        imageView.setColorFilter(qk3.b().F1(context));
        TextView textView5 = this.g;
        if (textView5 == null) {
            kb.m("txtLight");
            throw null;
        }
        textView5.setTextColor(1 == qk3.b().id() ? qk3.b().Q1(context) : qk3.b().S(context));
        TextView textView6 = this.h;
        if (textView6 == null) {
            kb.m("txtNight");
            throw null;
        }
        textView6.setTextColor(2 == qk3.b().id() ? qk3.b().Q1(context) : qk3.b().S(context));
        TextView textView7 = this.i;
        if (textView7 != null) {
            textView7.setTextColor(3 == qk3.b().id() ? qk3.b().Q1(context) : qk3.b().S(context));
        } else {
            kb.m("txtClassic");
            throw null;
        }
    }

    public final void d(Context context) {
        Drawable drawable;
        ImageView imageView = this.b;
        if (imageView == null) {
            kb.m("imgClassic");
            throw null;
        }
        imageView.setElevation(3 == qk3.b().id() ? qk2.c(6.0f, context) : qk2.c(3.0f, context));
        ImageView imageView2 = this.e;
        if (imageView2 == null) {
            kb.m("imgNight");
            throw null;
        }
        imageView2.setElevation(2 == qk3.b().id() ? qk2.c(6.0f, context) : qk2.c(3.0f, context));
        ImageView imageView3 = this.c;
        if (imageView3 == null) {
            kb.m("imgLight");
            throw null;
        }
        imageView3.setElevation(1 == qk3.b().id() ? qk2.c(6.0f, context) : qk2.c(3.0f, context));
        ImageView imageView4 = this.c;
        if (imageView4 == null) {
            kb.m("imgLight");
            throw null;
        }
        if (1 == qk3.b().id()) {
            kb.c(context);
            drawable = ContextCompat.getDrawable(context, R.drawable.ic_light_selected);
        } else {
            kb.c(context);
            drawable = ContextCompat.getDrawable(context, R.drawable.ic_light_not_selected);
        }
        imageView4.setImageDrawable(drawable);
        ImageView imageView5 = this.e;
        if (imageView5 == null) {
            kb.m("imgNight");
            throw null;
        }
        imageView5.setImageDrawable(2 == qk3.b().id() ? ContextCompat.getDrawable(context, R.drawable.ic_night_selected) : ContextCompat.getDrawable(context, R.drawable.ic_night_not_selected));
        ImageView imageView6 = this.b;
        if (imageView6 != null) {
            imageView6.setImageDrawable(3 == qk3.b().id() ? ContextCompat.getDrawable(context, R.drawable.ic_classic_selected) : ContextCompat.getDrawable(context, R.drawable.ic_classic_not_selected));
        } else {
            kb.m("imgClassic");
            throw null;
        }
    }

    public ThemeLayout(Context context, AttributeSet attributeSet, int i) {
        kb.f(context, "context");
        new LinkedHashMap();
        super(context, attributeSet, i);
        b(context);
    }
}
