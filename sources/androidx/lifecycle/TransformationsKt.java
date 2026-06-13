package androidx.lifecycle;

import androidx.annotation.CheckResult;
import androidx.arch.core.util.Function;
import defpackage.kb;
import defpackage.y31;

/* JADX INFO: loaded from: classes.dex */
public final class TransformationsKt {
    @CheckResult
    public static final <X> LiveData<X> distinctUntilChanged(LiveData<X> liveData) {
        kb.f(liveData, "<this>");
        LiveData<X> liveDataDistinctUntilChanged = Transformations.distinctUntilChanged(liveData);
        kb.e(liveDataDistinctUntilChanged, "distinctUntilChanged(this)");
        return liveDataDistinctUntilChanged;
    }

    @CheckResult
    public static final <X, Y> LiveData<Y> map(LiveData<X> liveData, final y31<? super X, ? extends Y> y31Var) {
        kb.f(liveData, "<this>");
        kb.f(y31Var, "transform");
        LiveData<Y> map = Transformations.map(liveData, new Function() { // from class: androidx.lifecycle.TransformationsKt.map.1
            /* JADX WARN: Type inference failed for: r2v1, types: [Y, java.lang.Object] */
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
            @Override // androidx.arch.core.util.Function
            public final Y apply(X x) {
                return y31Var.invoke(x);
            }
        });
        kb.e(map, "crossinline transform: (…p(this) { transform(it) }");
        return map;
    }

    @CheckResult
    public static final <X, Y> LiveData<Y> switchMap(LiveData<X> liveData, final y31<? super X, ? extends LiveData<Y>> y31Var) {
        kb.f(liveData, "<this>");
        kb.f(y31Var, "transform");
        LiveData<Y> liveDataSwitchMap = Transformations.switchMap(liveData, new Function() { // from class: androidx.lifecycle.TransformationsKt.switchMap.1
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
            @Override // androidx.arch.core.util.Function
            public final LiveData<Y> apply(X x) {
                return (LiveData) y31Var.invoke(x);
            }
        });
        kb.e(liveDataSwitchMap, "crossinline transform: (…p(this) { transform(it) }");
        return liveDataSwitchMap;
    }
}
