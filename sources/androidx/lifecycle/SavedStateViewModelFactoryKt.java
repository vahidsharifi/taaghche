package androidx.lifecycle;

import android.app.Application;
import androidx.annotation.RestrictTo;
import com.google.firebase.crashlytics.CrashlyticsAnalyticsListener;
import defpackage.fm1;
import defpackage.kb;
import defpackage.nd;
import defpackage.p12;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class SavedStateViewModelFactoryKt {
    private static final List<Class<?>> ANDROID_VIEWMODEL_SIGNATURE = fm1.m(Application.class, SavedStateHandle.class);
    private static final List<Class<?>> VIEWMODEL_SIGNATURE = fm1.l(SavedStateHandle.class);

    public static final <T> Constructor<T> findMatchingConstructor(Class<T> cls, List<? extends Class<?>> list) {
        kb.f(cls, "modelClass");
        kb.f(list, "signature");
        Object[] constructors = cls.getConstructors();
        kb.e(constructors, "modelClass.constructors");
        for (Object obj : constructors) {
            Constructor<T> constructor = (Constructor<T>) obj;
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            kb.e(parameterTypes, "constructor.parameterTypes");
            List listZ = nd.z(parameterTypes);
            if (kb.a(list, listZ)) {
                return constructor;
            }
            if (list.size() == listZ.size() && listZ.containsAll(list)) {
                StringBuilder sbA = p12.a("Class ");
                sbA.append(cls.getSimpleName());
                sbA.append(" must have parameters in the proper order: ");
                sbA.append(list);
                throw new UnsupportedOperationException(sbA.toString());
            }
        }
        return null;
    }

    public static final <T extends ViewModel> T newInstance(Class<T> cls, Constructor<T> constructor, Object... objArr) {
        kb.f(cls, "modelClass");
        kb.f(constructor, "constructor");
        kb.f(objArr, CrashlyticsAnalyticsListener.EVENT_PARAMS_KEY);
        try {
            return constructor.newInstance(Arrays.copyOf(objArr, objArr.length));
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Failed to access " + cls, e);
        } catch (InstantiationException e2) {
            throw new RuntimeException("A " + cls + " cannot be instantiated.", e2);
        } catch (InvocationTargetException e3) {
            throw new RuntimeException("An exception happened in constructor of " + cls, e3.getCause());
        }
    }
}
