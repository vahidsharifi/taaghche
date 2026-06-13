package defpackage;

import defpackage.ln1;
import java.lang.reflect.Modifier;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class tj1 {
    public static ln1.a a;

    public static void a(Class cls) {
        int modifiers = cls.getModifiers();
        if (Modifier.isInterface(modifiers)) {
            StringBuilder sbA = p12.a("Interface can't be instantiated! Interface name: ");
            sbA.append(cls.getName());
            throw new UnsupportedOperationException(sbA.toString());
        }
        if (Modifier.isAbstract(modifiers)) {
            StringBuilder sbA2 = p12.a("Abstract class can't be instantiated! Class name: ");
            sbA2.append(cls.getName());
            throw new UnsupportedOperationException(sbA2.toString());
        }
    }

    public abstract List b(List list, String str);

    public abstract void c(String str);

    public Iterable d() {
        return null;
    }

    public abstract Object e(Class cls);

    public abstract void f(pk0 pk0Var);

    public abstract void g(byte[] bArr, int i, int i2);

    public abstract void h(Throwable th, Throwable th2);

    public abstract int i(CharSequence charSequence, byte[] bArr, int i, int i2);

    public abstract int j(byte[] bArr, int i, int i2);

    public abstract String k(byte[] bArr, int i, int i2);
}
