package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.viewbinding.ViewBinding;
import com.dolatkia.horizontallycardslibrary.databinding.ActionbarBinding;

/* JADX INFO: loaded from: classes.dex */
public class j1 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;

    public /* synthetic */ j1() {
    }

    public /* synthetic */ j1(Context context, View view) {
        this.a = view;
        ActionbarBinding actionbarBindingInflate = ActionbarBinding.inflate(LayoutInflater.from(context));
        kb.e(actionbarBindingInflate, "inflate(LayoutInflater.from(context))");
        this.d = actionbarBindingInflate;
        actionbarBindingInflate.actionBarBg.setVisibility(4);
        ((ActionbarBinding) this.d).actionBarBg.addView((View) this.a);
        ViewCompat.setTranslationZ(((ActionbarBinding) this.d).closeImage, 70.0f);
        ((ActionbarBinding) this.d).actionBarBg.setTranslationY(-r1.getRoot().getHeight());
    }

    public final mc a() {
        mc mcVar = (mc) this.a;
        if (mcVar != null) {
            return mcVar;
        }
        kb.m("appTheme");
        throw null;
    }

    public final ViewBinding b() {
        ViewBinding viewBinding = (ViewBinding) this.b;
        if (viewBinding != null) {
            return viewBinding;
        }
        kb.m("binding");
        throw null;
    }

    public final Context c() {
        Context context = (Context) this.d;
        if (context != null) {
            return context;
        }
        kb.m("context");
        throw null;
    }

    public void d(ViewBinding viewBinding, FragmentActivity fragmentActivity) {
        kb.f(viewBinding, "binding");
        kb.f(fragmentActivity, "activity");
        this.b = viewBinding;
        this.c = fragmentActivity;
        mc mcVarB = qk3.b();
        kb.e(mcVarB, "getCurrentTheme()");
        this.a = mcVarB;
        Context context = viewBinding.getRoot().getContext();
        kb.e(context, "binding.root.context");
        this.d = context;
    }
}
