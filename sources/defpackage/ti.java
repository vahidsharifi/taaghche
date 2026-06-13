package defpackage;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ti extends FrameLayout implements zf {
    public LayoutInflater a;

    public ti(Context context, AttributeSet attributeSet) {
        kb.f(context, "context");
        new LinkedHashMap();
        super(context, attributeSet);
        i();
    }

    public abstract void b();

    public abstract void f(Context context, FrameLayout.LayoutParams layoutParams);

    public abstract void g(Context context, FrameLayout.LayoutParams layoutParams);

    public final LayoutInflater getLayoutInflater() {
        LayoutInflater layoutInflater = this.a;
        if (layoutInflater != null) {
            return layoutInflater;
        }
        kb.m("layoutInflater");
        throw null;
    }

    @Override // android.view.View
    public View getRootView() {
        return this;
    }

    public abstract void h(Context context, FrameLayout.LayoutParams layoutParams);

    public final void i() {
        if (this.a == null) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
            kb.e(layoutInflaterFrom, "from(context)");
            setLayoutInflater(layoutInflaterFrom);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(qk2.c(16.0f, getContext()), qk2.c(16.0f, getContext()));
        layoutParams.gravity = 17;
        Context context = getContext();
        kb.e(context, "context");
        f(context, layoutParams);
        Context context2 = getContext();
        kb.e(context2, "context");
        h(context2, layoutParams);
        Context context3 = getContext();
        kb.e(context3, "context");
        g(context3, layoutParams);
        b();
    }

    public abstract /* synthetic */ void setBuyTitle(String str);

    public final void setLayoutInflater(LayoutInflater layoutInflater) {
        kb.f(layoutInflater, "<set-?>");
        this.a = layoutInflater;
    }

    public ti(Context context, AttributeSet attributeSet, int i) {
        kb.f(context, "context");
        new LinkedHashMap();
        super(context, attributeSet, i);
        i();
    }
}
