package defpackage;

import com.google.protobuf.r;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
public final class rz1 {
    public static final a b = new a();
    public final u22 a;

    public static class a implements u22 {
        @Override // defpackage.u22
        public final t22 a(Class<?> cls) {
            throw new IllegalStateException("This should never be called.");
        }

        @Override // defpackage.u22
        public final boolean b(Class<?> cls) {
            return false;
        }
    }

    public static class b implements u22 {
        public u22[] a;

        public b(u22... u22VarArr) {
            this.a = u22VarArr;
        }

        @Override // defpackage.u22
        public final t22 a(Class<?> cls) {
            for (u22 u22Var : this.a) {
                if (u22Var.b(cls)) {
                    return u22Var.a(cls);
                }
            }
            StringBuilder sbA = p12.a("No factory is available for message type: ");
            sbA.append(cls.getName());
            throw new UnsupportedOperationException(sbA.toString());
        }

        @Override // defpackage.u22
        public final boolean b(Class<?> cls) {
            for (u22 u22Var : this.a) {
                if (u22Var.b(cls)) {
                    return true;
                }
            }
            return false;
        }
    }

    public rz1() {
        u22 u22Var;
        u22[] u22VarArr = new u22[2];
        u22VarArr[0] = j51.a;
        try {
            u22Var = (u22) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            u22Var = b;
        }
        u22VarArr[1] = u22Var;
        b bVar = new b(u22VarArr);
        Charset charset = r.a;
        this.a = bVar;
    }
}
