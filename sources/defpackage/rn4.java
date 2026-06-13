package defpackage;

import com.google.android.gms.internal.measurement.zzjg;
import com.google.android.gms.internal.measurement.zzjl;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
public abstract class rn4<T extends zzjl> {
    public static final Logger a = Logger.getLogger(zzjg.class.getName());
    public static final String b = "com.google.protobuf.BlazeGeneratedExtensionRegistryLiteLoader";

    public static zzjl b() {
        String str;
        ClassLoader classLoader = rn4.class.getClassLoader();
        if (zzjl.class.equals(zzjl.class)) {
            str = b;
        } else {
            if (!zzjl.class.getPackage().equals(rn4.class.getPackage())) {
                throw new IllegalArgumentException(zzjl.class.getName());
            }
            str = String.format("%s.BlazeGenerated%sLoader", zzjl.class.getPackage().getName(), "zzjl");
        }
        try {
            try {
                try {
                    return (zzjl) zzjl.class.cast(((rn4) Class.forName(str, true, classLoader).getConstructor(new Class[0]).newInstance(new Object[0])).a());
                } catch (NoSuchMethodException e) {
                    throw new IllegalStateException(e);
                } catch (InvocationTargetException e2) {
                    throw new IllegalStateException(e2);
                }
            } catch (IllegalAccessException e3) {
                throw new IllegalStateException(e3);
            } catch (InstantiationException e4) {
                throw new IllegalStateException(e4);
            }
        } catch (ClassNotFoundException unused) {
            Iterator it = ServiceLoader.load(rn4.class, classLoader).iterator();
            ArrayList arrayList = new ArrayList();
            while (it.hasNext()) {
                try {
                    arrayList.add(zzjl.class.cast(((rn4) it.next()).a()));
                } catch (ServiceConfigurationError e5) {
                    a.logp(Level.SEVERE, "com.google.protobuf.GeneratedExtensionRegistryLoader", "load", "Unable to load ".concat("zzjl"), (Throwable) e5);
                }
            }
            if (arrayList.size() == 1) {
                return (zzjl) arrayList.get(0);
            }
            if (arrayList.size() == 0) {
                return null;
            }
            try {
                return (zzjl) zzjl.class.getMethod("combine", Collection.class).invoke(null, arrayList);
            } catch (IllegalAccessException e6) {
                throw new IllegalStateException(e6);
            } catch (NoSuchMethodException e7) {
                throw new IllegalStateException(e7);
            } catch (InvocationTargetException e8) {
                throw new IllegalStateException(e8);
            }
        }
    }

    public abstract T a();
}
