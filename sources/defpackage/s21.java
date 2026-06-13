package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import androidx.fragment.app.Fragment;
import defpackage.vc0;

/* JADX INFO: loaded from: classes2.dex */
public final class s21 implements i51<Object> {
    public volatile vc0.g a;
    public final Object b = new Object();
    public final Fragment c;

    public interface a {
        r21 h();
    }

    public s21(Fragment fragment) {
        this.c = fragment;
    }

    public static final Context b(Context context) {
        while ((context instanceof ContextWrapper) && !(context instanceof Activity)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        return context;
    }

    public final Object a() {
        if (this.c.getHost() == null) {
            throw new NullPointerException("Hilt Fragments must be attached before creating the component.");
        }
        y53.b(this.c.getHost() instanceof i51, "Hilt Fragments must be attached to an @AndroidEntryPoint Activity. Found: %s", this.c.getHost().getClass());
        r21 r21VarH = ((a) je0.p(this.c.getHost(), a.class)).h();
        Fragment fragment = this.c;
        vc0.f fVar = (vc0.f) r21VarH;
        fVar.getClass();
        fragment.getClass();
        fVar.d = fragment;
        return new vc0.g(fVar.a, fVar.c);
    }

    @Override // defpackage.i51
    public final Object i() {
        if (this.a == null) {
            synchronized (this.b) {
                if (this.a == null) {
                    this.a = (vc0.g) a();
                }
            }
        }
        return this.a;
    }
}
