package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import androidx.annotation.Nullable;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class pw2 extends Fragment {
    public final a2 a;
    public final a b;
    public final Set<pw2> c;

    @Nullable
    public ow2 d;

    @Nullable
    public pw2 e;

    @Nullable
    public Fragment f;

    public class a implements rw2 {
        public a() {
        }

        public final String toString() {
            return super.toString() + "{fragment=" + pw2.this + "}";
        }
    }

    public pw2() {
        a2 a2Var = new a2();
        this.b = new a();
        this.c = new HashSet();
        this.a = a2Var;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to pw2 for r2v1 'this'  java.lang.Object
        	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
        	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
        	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    public final void a(@androidx.annotation.NonNull android.app.Activity r3) {
        /*
            r2 = this;
            r2.b()
            com.bumptech.glide.a r0 = com.bumptech.glide.a.b(r3)
            qw2 r0 = r0.f
            r0.getClass()
            android.app.FragmentManager r1 = r3.getFragmentManager()
            boolean r3 = defpackage.qw2.f(r3)
            pw2 r3 = r0.d(r1, r3)
            r2.e = r3
            boolean r3 = r2.equals(r3)
            if (r3 != 0) goto L27
            pw2 r3 = r2.e
            java.util.Set<pw2> r3 = r3.c
            r3.add(r2)
        L27:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pw2.a(android.app.Activity):void");
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.HashSet, java.util.Set<pw2>] */
    public final void b() {
        pw2 pw2Var = this.e;
        if (pw2Var != null) {
            pw2Var.c.remove(this);
            this.e = null;
        }
    }

    @Override // android.app.Fragment
    public final void onAttach(Activity activity) {
        super.onAttach(activity);
        try {
            a(activity);
        } catch (IllegalStateException unused) {
        }
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.a.a();
        b();
    }

    @Override // android.app.Fragment
    public final void onDetach() {
        super.onDetach();
        b();
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        this.a.d();
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        this.a.e();
    }

    @Override // android.app.Fragment
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("{parent=");
        Fragment parentFragment = Build.VERSION.SDK_INT >= 17 ? getParentFragment() : null;
        if (parentFragment == null) {
            parentFragment = this.f;
        }
        sb.append(parentFragment);
        sb.append("}");
        return sb.toString();
    }
}
