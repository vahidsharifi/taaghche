package defpackage;

import butterknife.internal.ButterKnifeProcessor;
import dalvik.system.PathClassLoader;

/* JADX INFO: loaded from: classes2.dex */
public final class n94 extends PathClassLoader {
    public n94(String str, ClassLoader classLoader) {
        super(str, classLoader);
    }

    @Override // java.lang.ClassLoader
    public final Class<?> loadClass(String str, boolean z) {
        if (!str.startsWith(ButterKnifeProcessor.JAVA_PREFIX) && !str.startsWith(ButterKnifeProcessor.ANDROID_PREFIX)) {
            try {
                return findClass(str);
            } catch (ClassNotFoundException unused) {
            }
        }
        return super.loadClass(str, z);
    }
}
