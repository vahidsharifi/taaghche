package defpackage;

import com.google.protobuf.a0;
import com.google.protobuf.z;

/* JADX INFO: loaded from: classes2.dex */
public final class uz1 {
    public static final z a;
    public static final a0 b;

    static {
        z zVar;
        try {
            zVar = (z) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            zVar = null;
        }
        a = zVar;
        b = new a0();
    }
}
