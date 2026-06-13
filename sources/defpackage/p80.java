package defpackage;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes2.dex */
public final class p80 implements ta2<Object> {
    public final /* synthetic */ Constructor a;

    public p80(Constructor constructor) {
        this.a = constructor;
    }

    @Override // defpackage.ta2
    public final Object e() {
        try {
            return this.a.newInstance(null);
        } catch (IllegalAccessException e) {
            throw new AssertionError(e);
        } catch (InstantiationException e2) {
            StringBuilder sbA = p12.a("Failed to invoke ");
            sbA.append(this.a);
            sbA.append(" with no args");
            throw new RuntimeException(sbA.toString(), e2);
        } catch (InvocationTargetException e3) {
            StringBuilder sbA2 = p12.a("Failed to invoke ");
            sbA2.append(this.a);
            sbA2.append(" with no args");
            throw new RuntimeException(sbA2.toString(), e3.getTargetException());
        }
    }
}
