package androidx.multidex;

import dalvik.system.DexFile;
import java.io.File;
import java.lang.reflect.Constructor;

/* JADX INFO: loaded from: classes.dex */
public final class b implements MultiDex$V14$ElementConstructor {
    public final Constructor<?> a;

    public b(Class<?> cls) throws NoSuchMethodException {
        Constructor<?> constructor = cls.getConstructor(File.class, File.class, DexFile.class);
        this.a = constructor;
        constructor.setAccessible(true);
    }

    @Override // androidx.multidex.MultiDex$V14$ElementConstructor
    public final Object newInstance(File file, DexFile dexFile) {
        return this.a.newInstance(file, file, dexFile);
    }
}
