package defpackage;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class sf2 extends po1<PointF> {
    public final PointF i;
    public final float[] j;
    public rf2 k;
    public PathMeasure l;

    public sf2(List<? extends oo1<PointF>> list) {
        super(list);
        this.i = new PointF();
        this.j = new float[2];
        this.l = new PathMeasure();
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    @Override // defpackage.ej
    public final Object g(oo1 oo1Var, float f) {
        rf2 rf2Var = (rf2) oo1Var;
        Path path = rf2Var.o;
        if (path == null) {
            return (PointF) oo1Var.b;
        }
        ux1<A> ux1Var = this.e;
        if (ux1Var != 0) {
            rf2Var.f.floatValue();
            T t = rf2Var.b;
            T t2 = rf2Var.c;
            e();
            PointF pointF = (PointF) ux1Var.a(t, t2);
            if (pointF != null) {
                return pointF;
            }
        }
        if (this.k != rf2Var) {
            this.l.setPath(path, false);
            this.k = rf2Var;
        }
        PathMeasure pathMeasure = this.l;
        pathMeasure.getPosTan(pathMeasure.getLength() * f, this.j, null);
        PointF pointF2 = this.i;
        float[] fArr = this.j;
        pointF2.set(fArr[0], fArr[1]);
        return this.i;
    }
}
