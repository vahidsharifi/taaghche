package defpackage;

import com.google.gson.JsonSyntaxException;

/* JADX INFO: loaded from: classes2.dex */
public final class pp3 implements ip3 {
    public final /* synthetic */ Class a;
    public final /* synthetic */ hp3 b;

    public class a extends hp3<Object> {
        public final /* synthetic */ Class a;

        public a(Class cls) {
            this.a = cls;
        }

        @Override // defpackage.hp3
        public final Object a(ln1 ln1Var) {
            Object objA = pp3.this.b.a(ln1Var);
            if (objA == null || this.a.isInstance(objA)) {
                return objA;
            }
            StringBuilder sbA = p12.a("Expected a ");
            sbA.append(this.a.getName());
            sbA.append(" but was ");
            sbA.append(objA.getClass().getName());
            throw new JsonSyntaxException(sbA.toString());
        }

        @Override // defpackage.hp3
        public final void b(rn1 rn1Var, Object obj) {
            pp3.this.b.b(rn1Var, obj);
        }
    }

    public pp3(Class cls, hp3 hp3Var) {
        this.a = cls;
        this.b = hp3Var;
    }

    @Override // defpackage.ip3
    public final <T2> hp3<T2> b(y71 y71Var, rp3<T2> rp3Var) {
        Class<? super T2> cls = rp3Var.a;
        if (this.a.isAssignableFrom(cls)) {
            return new a(cls);
        }
        return null;
    }

    public final String toString() {
        StringBuilder sbA = p12.a("Factory[typeHierarchy=");
        sbA.append(this.a.getName());
        sbA.append(",adapter=");
        sbA.append(this.b);
        sbA.append("]");
        return sbA.toString();
    }
}
