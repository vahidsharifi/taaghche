package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.C0331dg;
import defpackage.p12;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Bf implements Kf, InterfaceC0678rf {

    @NonNull
    private final String a;
    private final int b;

    @NonNull
    private final xo<String> c;

    @NonNull
    private final AbstractC0728tf d;

    @NonNull
    private Lm e = Cm.a();

    public Bf(int i, @NonNull String str, @NonNull xo<String> xoVar, @NonNull AbstractC0728tf abstractC0728tf) {
        this.b = i;
        this.a = str;
        this.c = xoVar;
        this.d = abstractC0728tf;
    }

    @NonNull
    public final C0331dg.a a() {
        C0331dg.a aVar = new C0331dg.a();
        aVar.c = this.b;
        aVar.b = this.a.getBytes();
        aVar.e = new C0331dg.c();
        aVar.d = new C0331dg.b();
        return aVar;
    }

    @NonNull
    public AbstractC0728tf b() {
        return this.d;
    }

    @NonNull
    public String c() {
        return this.a;
    }

    public int d() {
        return this.b;
    }

    public boolean e() {
        vo voVarA = this.c.a(this.a);
        if (voVarA.b()) {
            return true;
        }
        if (!this.e.c()) {
            return false;
        }
        Lm lm = this.e;
        StringBuilder sbA = p12.a("Attribute ");
        sbA.append(this.a);
        sbA.append(" of type ");
        sbA.append(If.a(this.b));
        sbA.append(" is skipped because ");
        sbA.append(voVarA.a());
        lm.c(sbA.toString());
        return false;
    }

    public void a(@NonNull Lm lm) {
        this.e = lm;
    }
}
