package butterknife;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Dialog;
import android.util.Property;
import android.view.View;
import butterknife.internal.ButterKnifeProcessor;
import defpackage.kh1;
import defpackage.z6;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class ButterKnife {
    private static final String TAG = "ButterKnife";
    private static boolean debug = false;
    public static final Map<Class<?>, Method> INJECTORS = new LinkedHashMap();
    public static final Map<Class<?>, Method> RESETTERS = new LinkedHashMap();
    public static final Method NO_OP = null;

    public interface Action<T extends View> {
        void apply(T t, int i);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static abstract class Finder {
        private static final /* synthetic */ Finder[] $VALUES;
        public static final Finder ACTIVITY;
        public static final Finder DIALOG;
        public static final Finder VIEW;

        public enum a extends Finder {
            public a() {
                super("VIEW", 0);
            }

            @Override // butterknife.ButterKnife.Finder
            public final View findOptionalView(Object obj, int i) {
                return ((View) obj).findViewById(i);
            }
        }

        public enum b extends Finder {
            public b() {
                super("ACTIVITY", 1);
            }

            @Override // butterknife.ButterKnife.Finder
            public final View findOptionalView(Object obj, int i) {
                return ((Activity) obj).findViewById(i);
            }
        }

        public enum c extends Finder {
            public c() {
                super("DIALOG", 2);
            }

            @Override // butterknife.ButterKnife.Finder
            public final View findOptionalView(Object obj, int i) {
                return ((Dialog) obj).findViewById(i);
            }
        }

        static {
            a aVar = new a();
            VIEW = aVar;
            b bVar = new b();
            ACTIVITY = bVar;
            c cVar = new c();
            DIALOG = cVar;
            $VALUES = new Finder[]{aVar, bVar, cVar};
        }

        private Finder(String str, int i) {
        }

        public static <T extends View> T[] arrayOf(T... tArr) {
            return tArr;
        }

        public static <T extends View> List<T> listOf(T... tArr) {
            return new kh1(tArr);
        }

        public static Finder valueOf(String str) {
            return (Finder) Enum.valueOf(Finder.class, str);
        }

        public static Finder[] values() {
            return (Finder[]) $VALUES.clone();
        }

        public abstract View findOptionalView(Object obj, int i);

        public View findRequiredView(Object obj, int i, String str) {
            View viewFindOptionalView = findOptionalView(obj, i);
            if (viewFindOptionalView != null) {
                return viewFindOptionalView;
            }
            throw new IllegalStateException("Required view with id '" + i + "' for " + str + " was not found. If this view is optional add '@Optional' annotation.");
        }
    }

    public interface Setter<T extends View, V> {
        void set(T t, V v, int i);
    }

    private ButterKnife() {
        throw new AssertionError("No instances.");
    }

    public static <T extends View> void apply(List<T> list, Action<? super T> action) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            action.apply(list.get(i), i);
        }
    }

    public static <T extends View> T findById(View view, int i) {
        return (T) view.findViewById(i);
    }

    private static Method findInjectorForClass(Class<?> cls) throws NoSuchMethodException {
        Method methodFindInjectorForClass;
        Method method = INJECTORS.get(cls);
        if (method != null) {
            return method;
        }
        String name = cls.getName();
        if (name.startsWith(ButterKnifeProcessor.ANDROID_PREFIX) || name.startsWith(ButterKnifeProcessor.JAVA_PREFIX)) {
            return NO_OP;
        }
        try {
            methodFindInjectorForClass = Class.forName(name + ButterKnifeProcessor.SUFFIX).getMethod("inject", Finder.class, cls, Object.class);
            boolean z = debug;
        } catch (ClassNotFoundException unused) {
            if (debug) {
                cls.getSuperclass().getName();
            }
            methodFindInjectorForClass = findInjectorForClass(cls.getSuperclass());
        }
        INJECTORS.put(cls, methodFindInjectorForClass);
        return methodFindInjectorForClass;
    }

    private static Method findResettersForClass(Class<?> cls) throws NoSuchMethodException {
        Method methodFindResettersForClass;
        Method method = RESETTERS.get(cls);
        if (method != null) {
            return method;
        }
        String name = cls.getName();
        if (name.startsWith(ButterKnifeProcessor.ANDROID_PREFIX) || name.startsWith(ButterKnifeProcessor.JAVA_PREFIX)) {
            return NO_OP;
        }
        try {
            methodFindResettersForClass = Class.forName(name + ButterKnifeProcessor.SUFFIX).getMethod("reset", cls);
            boolean z = debug;
        } catch (ClassNotFoundException unused) {
            if (debug) {
                cls.getSuperclass().getName();
            }
            methodFindResettersForClass = findResettersForClass(cls.getSuperclass());
        }
        RESETTERS.put(cls, methodFindResettersForClass);
        return methodFindResettersForClass;
    }

    public static void inject(Activity activity) {
        inject(activity, activity, Finder.ACTIVITY);
    }

    public static void reset(Object obj) {
        try {
            Method methodFindResettersForClass = findResettersForClass(obj.getClass());
            if (methodFindResettersForClass != null) {
                methodFindResettersForClass.invoke(null, obj);
            }
        } catch (RuntimeException e) {
            throw e;
        } catch (Exception e2) {
            e = e2;
            if (e instanceof InvocationTargetException) {
                e = e.getCause();
            }
            throw new RuntimeException(z6.a("Unable to reset views for ", obj), e);
        }
    }

    public static void setDebug(boolean z) {
        debug = z;
    }

    public static <T extends View> T findById(Activity activity, int i) {
        return (T) activity.findViewById(i);
    }

    public static void inject(View view) {
        inject(view, view, Finder.VIEW);
    }

    public static <T extends View, V> void apply(List<T> list, Setter<? super T, V> setter, V v) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            setter.set(list.get(i), v, i);
        }
    }

    public static void inject(Dialog dialog) {
        inject(dialog, dialog, Finder.DIALOG);
    }

    public static void inject(Object obj, Activity activity) {
        inject(obj, activity, Finder.ACTIVITY);
    }

    @TargetApi(14)
    public static <T extends View, V> void apply(List<T> list, Property<? super T, V> property, V v) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            property.set(list.get(i), v);
        }
    }

    public static void inject(Object obj, View view) {
        inject(obj, view, Finder.VIEW);
    }

    public static void inject(Object obj, Dialog dialog) {
        inject(obj, dialog, Finder.DIALOG);
    }

    public static void inject(Object obj, Object obj2, Finder finder) {
        try {
            Method methodFindInjectorForClass = findInjectorForClass(obj.getClass());
            if (methodFindInjectorForClass != null) {
                methodFindInjectorForClass.invoke(null, finder, obj, obj2);
            }
        } catch (RuntimeException e) {
            throw e;
        } catch (Exception e2) {
            e = e2;
            if (e instanceof InvocationTargetException) {
                e = e.getCause();
            }
            throw new RuntimeException(z6.a("Unable to inject views for ", obj), e);
        }
    }
}
