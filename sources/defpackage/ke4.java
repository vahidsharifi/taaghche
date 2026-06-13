package defpackage;

import com.google.android.gms.internal.clearcut.zzci;
import com.google.firebase.messaging.Constants;
import java.nio.charset.Charset;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes2.dex */
public final class ke4 {
    public static final ke4 c = new ke4();
    public final we4 a;
    public final ConcurrentMap<Class<?>, te4<?>> b = new ConcurrentHashMap();

    public ke4() {
        String[] strArr = {"com.google.protobuf.AndroidProto3SchemaFactory"};
        we4 we4Var = null;
        for (int i = 0; i <= 0; i++) {
            try {
                we4Var = (we4) Class.forName(strArr[0]).getConstructor(new Class[0]).newInstance(new Object[0]);
            } catch (Throwable unused) {
                we4Var = null;
            }
            if (we4Var != null) {
                break;
            }
        }
        this.a = we4Var == null ? new dc4() : we4Var;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final <T> te4<T> a(Class<T> cls) {
        Charset charset = zzci.a;
        if (cls == null) {
            throw new NullPointerException(Constants.FirelogAnalytics.PARAM_MESSAGE_TYPE);
        }
        te4<T> te4Var = (te4) this.b.get(cls);
        if (te4Var != null) {
            return te4Var;
        }
        te4<T> te4VarA = this.a.a(cls);
        zzci.b(te4VarA, "schema");
        te4<T> te4Var2 = (te4) this.b.putIfAbsent((Class<?>) cls, (te4<?>) te4VarA);
        return te4Var2 != null ? te4Var2 : te4VarA;
    }

    public final <T> te4<T> b(T t) {
        return a(t.getClass());
    }
}
