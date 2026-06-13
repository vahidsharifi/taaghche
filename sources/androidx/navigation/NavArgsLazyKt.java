package androidx.navigation;

import android.os.Bundle;
import androidx.collection.ArrayMap;
import defpackage.un1;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class NavArgsLazyKt {
    private static final Class<Bundle>[] methodSignature = {Bundle.class};
    private static final ArrayMap<un1<? extends NavArgs>, Method> methodMap = new ArrayMap<>();

    public static final ArrayMap<un1<? extends NavArgs>, Method> getMethodMap() {
        return methodMap;
    }

    public static final Class<Bundle>[] getMethodSignature() {
        return methodSignature;
    }
}
