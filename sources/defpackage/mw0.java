package defpackage;

import com.google.protobuf.l;
import com.google.protobuf.m;

/* JADX INFO: loaded from: classes2.dex */
public final class mw0 {
    public static final l<?> a = new m();
    public static final l<?> b;

    static {
        l<?> lVar;
        try {
            lVar = (l) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            lVar = null;
        }
        b = lVar;
    }
}
