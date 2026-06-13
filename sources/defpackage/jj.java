package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.FragmentKt;
import defpackage.s72;
import ir.mservices.mybook.R;
import ir.taaghche.register.base.BaseRegisterActivity;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public abstract class jj extends Fragment {
    public static final /* synthetic */ int e = 0;
    public pk2 a;
    public BaseRegisterActivity b;
    public Map<Integer, View> d = new LinkedHashMap();
    public final fi3 c = (fi3) t81.o(new a());

    public static final class a extends fp1 implements w31<qa3> {
        public a() {
            super(0);
        }

        @Override // defpackage.w31
        public final qa3 invoke() {
            return jj.this.A2();
        }
    }

    public static final class b extends fp1 implements y31<Boolean, jq3> {
        public b() {
            super(1);
        }

        @Override // defpackage.y31
        public final jq3 invoke(Boolean bool) {
            if (!bool.booleanValue()) {
                jj.this.y2().J(null, jj.this.y2().getResources().getString(R.string.network_error), null, 17, true, null);
            }
            return jq3.a;
        }
    }

    public static final class c extends fp1 implements y31<s72, jq3> {
        public c() {
            super(1);
        }

        @Override // defpackage.y31
        public final jq3 invoke(s72 s72Var) {
            s72 s72Var2 = s72Var;
            kb.f(s72Var2, "commands");
            if (s72Var2 instanceof s72.a) {
                FragmentKt.findNavController(jj.this).popBackStack();
            } else if (s72Var2 instanceof s72.b) {
                FragmentKt.findNavController(jj.this).navigate(((s72.b) s72Var2).a);
            } else if (s72Var2 instanceof s72.c) {
                FragmentKt.findNavController(jj.this).popBackStack(R.id.loginFragment, false);
            }
            return jq3.a;
        }
    }

    public static final class d extends fp1 implements y31<String, jq3> {
        public d() {
            super(1);
        }

        @Override // defpackage.y31
        public final jq3 invoke(String str) {
            String string = str;
            BaseRegisterActivity baseRegisterActivityY2 = jj.this.y2();
            if (string == null || string.length() == 0) {
                string = jj.this.y2().getResources().getString(R.string.server_error);
            }
            baseRegisterActivityY2.J(null, string, null, 17, true, null);
            return jq3.a;
        }
    }

    public abstract qa3 A2();

    public final void B2(final View view, final View view2) {
        if (view == null) {
            return;
        }
        final xs2 xs2Var = new xs2();
        final ys2 ys2Var = new ys2();
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.addOnScrollChangedListener(new ViewTreeObserver.OnScrollChangedListener() { // from class: ij
                @Override // android.view.ViewTreeObserver.OnScrollChangedListener
                public final void onScrollChanged() {
                    xs2 xs2Var2 = xs2Var;
                    ys2 ys2Var2 = ys2Var;
                    View view3 = view2;
                    View view4 = view;
                    jj jjVar = this;
                    int i = jj.e;
                    kb.f(xs2Var2, "$getHeight");
                    kb.f(ys2Var2, "$yTitle");
                    kb.f(view3, "$topView");
                    kb.f(view4, "$this_with");
                    kb.f(jjVar, "this$0");
                    if (!xs2Var2.a) {
                        ys2Var2.a = view3.getTop();
                        xs2Var2.a = true;
                    }
                    if (view4.getScrollY() > ys2Var2.a) {
                        jjVar.y2().R();
                    } else {
                        jjVar.y2().Q();
                    }
                }
            });
        }
    }

    public final void C2(String str) {
        if (str != null) {
            Toast.makeText(y2(), str, 1).show();
        }
    }

    public void D2() {
        z2().c.observe(this, new bu0(new b()));
        z2().b.observe(this, new bu0(new c()));
        z2().e.observe(this, new bu0(new d()));
    }

    public abstract void E2(mc mcVar);

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        kb.f(context, "context");
        super.onAttach(context);
        this.b = (BaseRegisterActivity) context;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        w2();
        super.onCreate(bundle);
        D2();
    }

    @Override // androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        u2();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        mc mcVarB = qk3.b();
        kb.e(mcVarB, "this");
        E2(mcVarB);
        qk3.j(y2(), mcVarB.Q0(y2()));
        qk3.h(getActivity(), mcVarB);
        String strX2 = x2();
        if (strX2 != null) {
            pa.e(y2(), strX2, jj.class.getCanonicalName());
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.LinkedHashMap, java.util.Map<java.lang.Integer, android.view.View>] */
    public void u2() {
        this.d.clear();
    }

    public boolean v2() {
        return false;
    }

    public abstract void w2();

    public abstract String x2();

    public final BaseRegisterActivity y2() {
        BaseRegisterActivity baseRegisterActivity = this.b;
        if (baseRegisterActivity != null) {
            return baseRegisterActivity;
        }
        kb.m("baseActivity");
        throw null;
    }

    public final qa3 z2() {
        return (qa3) this.c.getValue();
    }
}
