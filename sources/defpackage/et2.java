package defpackage;

import com.google.gson.JsonSyntaxException;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class et2 implements ip3 {
    public final o80 a;
    public final by0 b;
    public final lu0 c;
    public final en1 d;
    public final bt2 e = bt2.a;

    public static final class a<T> extends hp3<T> {
        public final ta2<T> a;
        public final Map<String, b> b;

        public a(ta2<T> ta2Var, Map<String, b> map) {
            this.a = ta2Var;
            this.b = map;
        }

        @Override // defpackage.hp3
        public final T a(ln1 ln1Var) throws IOException {
            if (ln1Var.i0() == 9) {
                ln1Var.e0();
                return null;
            }
            T tE = this.a.e();
            try {
                ln1Var.b();
                while (ln1Var.N()) {
                    b bVar = this.b.get(ln1Var.c0());
                    if (bVar == null || !bVar.c) {
                        ln1Var.n0();
                    } else {
                        bVar.a(ln1Var, tE);
                    }
                }
                ln1Var.E();
                return tE;
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            } catch (IllegalStateException e2) {
                throw new JsonSyntaxException(e2);
            }
        }

        @Override // defpackage.hp3
        public final void b(rn1 rn1Var, T t) throws IOException {
            if (t == null) {
                rn1Var.R();
                return;
            }
            rn1Var.g();
            try {
                for (b bVar : this.b.values()) {
                    if (bVar.c(t)) {
                        rn1Var.I(bVar.a);
                        bVar.b(rn1Var, t);
                    }
                }
                rn1Var.E();
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            }
        }
    }

    public static abstract class b {
        public final String a;
        public final boolean b;
        public final boolean c;

        public b(String str, boolean z, boolean z2) {
            this.a = str;
            this.b = z;
            this.c = z2;
        }

        public abstract void a(ln1 ln1Var, Object obj);

        public abstract void b(rn1 rn1Var, Object obj);

        public abstract boolean c(Object obj);
    }

    public et2(o80 o80Var, by0 by0Var, lu0 lu0Var, en1 en1Var) {
        this.a = o80Var;
        this.b = by0Var;
        this.c = lu0Var;
        this.d = en1Var;
    }

    public final boolean a(Field field, boolean z) {
        boolean z2;
        lu0 lu0Var = this.c;
        Class<?> type = field.getType();
        if (lu0Var.d(type) || lu0Var.c(type, z)) {
            return false;
        }
        if ((field.getModifiers() & 136) != 0 || field.isSynthetic() || lu0Var.d(field.getType())) {
            z2 = true;
            break;
        }
        List<mu0> list = z ? lu0Var.a : lu0Var.b;
        if (!list.isEmpty()) {
            Iterator<mu0> it = list.iterator();
            while (it.hasNext()) {
                if (it.next().b()) {
                    z2 = true;
                    break;
                }
            }
        }
        z2 = false;
        return !z2;
    }

    /*  JADX ERROR: NullPointerException in pass: ConstructorVisitor
        java.lang.NullPointerException
        */
    @Override // defpackage.ip3
    public final <T> defpackage.hp3<T> b(
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r33v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:224)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:169)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:407)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:337)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:303)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        */
    /*  JADX ERROR: NullPointerException in pass: ConstructorVisitor
        java.lang.NullPointerException
        */
}
