package com.webengage.sdk.android.utils.m;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a {
    public static final List<c> a = new ArrayList();
    public Context b;
    public f c;

    public a(Context context, f fVar) {
        this.b = context.getApplicationContext();
        this.c = fVar;
    }

    public static void a(c cVar) {
        List<c> list = a;
        synchronized (list) {
            list.add(cVar);
        }
    }

    public g a() {
        try {
            switch (this.c.b()) {
                case 1:
                    g gVarC = c();
                    return gVarC.n() ? gVarC : a(gVarC);
                case 2:
                    if (!f()) {
                        return c();
                    }
                    if (e()) {
                        return a((g) null);
                    }
                    g gVarG = g();
                    if (!gVarG.n()) {
                        return a(gVarG);
                    }
                    b();
                    return gVarG;
                case 3:
                    return c();
                case 4:
                    return a((g) null);
                case 5:
                    if (!f()) {
                        return c();
                    }
                    if (e()) {
                        return a((g) null);
                    }
                    g gVarG2 = g();
                    if (gVarG2.n()) {
                        b();
                        return gVarG2;
                    }
                    if (gVarG2.e() == null && gVarG2.f() == null) {
                        if (!gVarG2.o()) {
                            return a(gVarG2);
                        }
                        b();
                        return gVarG2;
                    }
                    b();
                    return gVarG2;
                case 6:
                    return f() ? a((g) null) : c();
                default:
                    return null;
            }
        } catch (Exception unused) {
            return null;
        }
    }

    public abstract g a(g gVar);

    public void b() {
        g gVarD = d();
        if (gVarD != null) {
            gVarD.a();
            gVarD.b();
        }
    }

    public abstract g c();

    public abstract g d();

    public abstract boolean e();

    public abstract boolean f();

    public abstract g g();
}
