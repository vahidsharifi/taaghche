package defpackage;

import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes2.dex */
public final class n80 implements ta2<Object> {
    public final tj1 a;
    public final /* synthetic */ Class b;
    public final /* synthetic */ Type c;

    public n80(Class cls, Type type) {
        tj1 wq3Var;
        this.b = cls;
        this.c = type;
        try {
            Class<?> cls2 = Class.forName("sun.misc.Unsafe");
            Field declaredField = cls2.getDeclaredField("theUnsafe");
            declaredField.setAccessible(true);
            wq3Var = new tq3(cls2.getMethod("allocateInstance", Class.class), declaredField.get(null));
        } catch (Exception unused) {
            try {
                try {
                    Method declaredMethod = ObjectStreamClass.class.getDeclaredMethod("getConstructorId", Class.class);
                    declaredMethod.setAccessible(true);
                    int iIntValue = ((Integer) declaredMethod.invoke(null, Object.class)).intValue();
                    Method declaredMethod2 = ObjectStreamClass.class.getDeclaredMethod("newInstance", Class.class, Integer.TYPE);
                    declaredMethod2.setAccessible(true);
                    wq3Var = new uq3(declaredMethod2, iIntValue);
                } catch (Exception unused2) {
                    Method declaredMethod3 = ObjectInputStream.class.getDeclaredMethod("newInstance", Class.class, Class.class);
                    declaredMethod3.setAccessible(true);
                    wq3Var = new vq3(declaredMethod3);
                }
            } catch (Exception unused3) {
                wq3Var = new wq3();
            }
        }
        this.a = wq3Var;
    }

    @Override // defpackage.ta2
    public final Object e() {
        try {
            return this.a.e(this.b);
        } catch (Exception e) {
            StringBuilder sbA = p12.a("Unable to invoke no-args constructor for ");
            sbA.append(this.c);
            sbA.append(". Registering an InstanceCreator with Gson for this type may fix this problem.");
            throw new RuntimeException(sbA.toString(), e);
        }
    }
}
