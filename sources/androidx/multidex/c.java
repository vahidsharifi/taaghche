package androidx.multidex;

import dalvik.system.DexFile;
import java.io.File;
import java.lang.reflect.Constructor;

/* JADX INFO: loaded from: classes.dex */
public final class c implements MultiDex$V14$ElementConstructor {
    public final Constructor<?> a;

    public c(Class<?> cls) throws NoSuchMethodException {
        Constructor<?> constructor = cls.getConstructor(File.class, Boolean.TYPE, File.class, DexFile.class);
        this.a = constructor;
        constructor.setAccessible(true);
    }

    @Override // androidx.multidex.MultiDex$V14$ElementConstructor
    public final Object newInstance(File file, DexFile dexFile) {
        return this.a.newInstance(file, Boolean.FALSE, file, dexFile);
    }
}
