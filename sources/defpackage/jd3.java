package defpackage;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.c;
import com.bumptech.glide.load.engine.l;
import defpackage.ed0;
import defpackage.t32;

/* JADX INFO: loaded from: classes.dex */
public final class jd3 implements ed0.a<Object> {
    public final /* synthetic */ t32.a a;
    public final /* synthetic */ l b;

    public jd3(l lVar, t32.a aVar) {
        this.b = lVar;
        this.a = aVar;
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
    @Override // ed0.a
    public final void d(@NonNull Exception exc) {
        l lVar = this.b;
        t32.a<?> aVar = this.a;
        t32.a<?> aVar2 = lVar.f;
        if (aVar2 != null && aVar2 == aVar) {
            l lVar2 = this.b;
            t32.a aVar3 = this.a;
            c.a aVar4 = lVar2.b;
            fo1 fo1Var = lVar2.g;
            ed0<Data> ed0Var = aVar3.c;
            aVar4.a(fo1Var, exc, ed0Var, ed0Var.e());
        }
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
    @Override // ed0.a
    public final void f(@Nullable Object obj) {
        l lVar = this.b;
        t32.a<?> aVar = this.a;
        t32.a<?> aVar2 = lVar.f;
        if (aVar2 != null && aVar2 == aVar) {
            l lVar2 = this.b;
            t32.a aVar3 = this.a;
            el0 el0Var = lVar2.a.p;
            if (obj != null && el0Var.c(aVar3.c.e())) {
                lVar2.e = obj;
                lVar2.b.c();
            } else {
                c.a aVar4 = lVar2.b;
                fo1 fo1Var = aVar3.a;
                ed0<Data> ed0Var = aVar3.c;
                aVar4.d(fo1Var, obj, ed0Var, ed0Var.e(), lVar2.g);
            }
        }
    }
}
