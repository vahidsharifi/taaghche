package androidx.multidex;

import dalvik.system.DexFile;
import java.io.File;
import java.lang.reflect.Constructor;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes.dex */
public final class a implements MultiDex$V14$ElementConstructor {
    public final Constructor<?> a;

    public a(Class<?> cls) throws NoSuchMethodException {
        Constructor<?> constructor = cls.getConstructor(File.class, ZipFile.class, DexFile.class);
        this.a = constructor;
        constructor.setAccessible(true);
    }

    @Override // androidx.multidex.MultiDex$V14$ElementConstructor
    public final Object newInstance(File file, DexFile dexFile) {
        return this.a.newInstance(file, new ZipFile(file), dexFile);
    }
}
