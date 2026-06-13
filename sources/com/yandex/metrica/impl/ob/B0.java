package com.yandex.metrica.impl.ob;

import android.content.Context;
import com.yandex.metrica.impl.ob.C0;
import com.yandex.metrica.impl.ob.F0;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class B0<CANDIDATE, CHOSEN extends F0, STORAGE extends C0<CANDIDATE, CHOSEN>> {
    private final Context a;
    private final T9 b;
    private final D0<CHOSEN> c;
    private final T2<CANDIDATE, CHOSEN> d;
    private final L2<CANDIDATE, CHOSEN, STORAGE> e;
    private final InterfaceC0765v2<CHOSEN> f;
    private final InterfaceC0690s2 g;
    private final InterfaceC0539m0 h;
    private STORAGE i;

    /* JADX WARN: Multi-variable type inference failed */
    public B0(Context context, T9 t9, D0 d0, T2 t2, L2 l2, InterfaceC0765v2 interfaceC0765v2, InterfaceC0690s2 interfaceC0690s2, InterfaceC0539m0 interfaceC0539m0, C0 c0, String str) {
        this.a = context;
        this.b = t9;
        this.c = d0;
        this.d = t2;
        this.e = l2;
        this.f = interfaceC0765v2;
        this.g = interfaceC0690s2;
        this.h = interfaceC0539m0;
        this.i = c0;
    }

    public final CHOSEN a() {
        this.h.a(this.a);
        return (CHOSEN) b();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final synchronized boolean b(CHOSEN chosen) {
        boolean z = false;
        if (chosen.a() == E0.UNDEFINED) {
            return false;
        }
        List<? extends CANDIDATE> listMo4invoke = this.d.mo4invoke(this.i.a(), chosen);
        boolean z2 = listMo4invoke != null;
        if (listMo4invoke == null) {
            listMo4invoke = this.i.a();
        }
        if (this.c.a(chosen, this.i.b())) {
            z = true;
        } else {
            chosen = (CHOSEN) this.i.b();
        }
        if (z || z2) {
            STORAGE storageMo4invoke = this.e.mo4invoke(chosen, listMo4invoke);
            this.i = storageMo4invoke;
            this.b.a(storageMo4invoke);
        }
        return z;
    }

    public final CHOSEN a(CHOSEN chosen) {
        CHOSEN chosen2;
        this.h.a(this.a);
        synchronized (this) {
            b(chosen);
            chosen2 = (CHOSEN) b();
        }
        return chosen2;
    }

    private final synchronized CHOSEN b() {
        if (!this.g.a()) {
            CHOSEN chosenInvoke = this.f.invoke();
            this.g.b();
            if (chosenInvoke != null) {
                b(chosenInvoke);
            }
        }
        B2.a("Choosing distribution data: %s", this.i);
        return (CHOSEN) this.i.b();
    }
}
