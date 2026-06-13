package defpackage;

import com.google.protobuf.p;

/* JADX INFO: loaded from: classes2.dex */
public final class j51 implements u22 {
    public static final j51 a = new j51();

    @Override // defpackage.u22
    public final t22 a(Class<?> cls) {
        if (!p.class.isAssignableFrom(cls)) {
            StringBuilder sbA = p12.a("Unsupported message type: ");
            sbA.append(cls.getName());
            throw new IllegalArgumentException(sbA.toString());
        }
        try {
            return (t22) p.getDefaultInstance(cls.asSubclass(p.class)).buildMessageInfo();
        } catch (Exception e) {
            StringBuilder sbA2 = p12.a("Unable to get message info for ");
            sbA2.append(cls.getName());
            throw new RuntimeException(sbA2.toString(), e);
        }
    }

    @Override // defpackage.u22
    public final boolean b(Class<?> cls) {
        return p.class.isAssignableFrom(cls);
    }
}
