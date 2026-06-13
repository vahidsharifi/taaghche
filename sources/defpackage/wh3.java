package defpackage;

import android.content.Context;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class wh3 extends Fragment {
    public final a2 a;
    public final a b;
    public final Set<wh3> c;

    @Nullable
    public wh3 d;

    @Nullable
    public ow2 e;

    @Nullable
    public Fragment f;

    public class a implements rw2 {
        public a() {
        }

        public final String toString() {
            return super.toString() + "{fragment=" + wh3.this + "}";
        }
    }

    public wh3() {
        a2 a2Var = new a2();
        this.b = new a();
        this.c = new HashSet();
        this.a = a2Var;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        super.onAttach(context);
        Fragment parentFragment = this;
        while (parentFragment.getParentFragment() != null) {
            parentFragment = parentFragment.getParentFragment();
        }
        FragmentManager fragmentManager = parentFragment.getFragmentManager();
        if (fragmentManager == null) {
            return;
        }
        try {
            v2(getContext(), fragmentManager);
        } catch (IllegalStateException unused) {
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.a.a();
        w2();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDetach() {
        super.onDetach();
        this.f = null;
        w2();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        this.a.d();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        this.a.e();
    }

    @Override // androidx.fragment.app.Fragment
    public final String toString() {
        return super.toString() + "{parent=" + u2() + "}";
    }

    @Nullable
    public final Fragment u2() {
        Fragment parentFragment = getParentFragment();
        return parentFragment != null ? parentFragment : this.f;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to wh3 for r1v1 'this'  java.lang.Object
        	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
        	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
        	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    public final void v2(@androidx.annotation.NonNull android.content.Context r2, @androidx.annotation.NonNull androidx.fragment.app.FragmentManager r3) {
        /*
            r1 = this;
            r1.w2()
            com.bumptech.glide.a r0 = com.bumptech.glide.a.b(r2)
            qw2 r0 = r0.f
            r0.getClass()
            boolean r2 = defpackage.qw2.f(r2)
            wh3 r2 = r0.e(r3, r2)
            r1.d = r2
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L23
            wh3 r2 = r1.d
            java.util.Set<wh3> r2 = r2.c
            r2.add(r1)
        L23:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wh3.v2(android.content.Context, androidx.fragment.app.FragmentManager):void");
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.HashSet, java.util.Set<wh3>] */
    public final void w2() {
        wh3 wh3Var = this.d;
        if (wh3Var != null) {
            wh3Var.c.remove(this);
            this.d = null;
        }
    }
}
