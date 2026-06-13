package io.realm.internal;

import defpackage.gr2;
import defpackage.lr2;

/* JADX INFO: loaded from: classes2.dex */
public class Util {
    public static Class<? extends gr2> a(Class<? extends gr2> cls) {
        Class superclass = cls.getSuperclass();
        return (superclass.equals(Object.class) || superclass.equals(lr2.class)) ? cls : superclass;
    }

    public static native String nativeGetTablePrefix();
}
