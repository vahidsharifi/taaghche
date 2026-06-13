package defpackage;

import com.facebook.FacebookSdkNotInitializedException;
import com.facebook.c;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class at3 {
    public static final /* synthetic */ int a = 0;

    public static void a(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                throw new NullPointerException("Container 'requests' cannot contain null values");
            }
        }
        if (collection.isEmpty()) {
            throw new IllegalArgumentException("Container 'requests' cannot be empty");
        }
    }

    public static void b(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(ze.d("Argument '", str, "' cannot be null"));
        }
    }

    public static void c(String str, String str2) {
        if (us3.q(str)) {
            throw new IllegalArgumentException(ze.d("Argument '", str2, "' cannot be null or empty"));
        }
    }

    public static void d() {
        if (!c.f()) {
            throw new FacebookSdkNotInitializedException("The SDK has not been initialized, make sure to call FacebookSdk.sdkInitialize() first.");
        }
    }
}
