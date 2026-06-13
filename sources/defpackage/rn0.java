package defpackage;

import android.graphics.PorterDuffColorFilter;
import androidx.collection.LruCache;
import androidx.collection.SimpleArrayMap;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class rn0 {
    public static SimpleArrayMap<String, Method> a = new SimpleArrayMap<>();
    public static final a b = new a();
    public static final Class[] c = {Integer.TYPE};

    public static class a extends LruCache<Integer, PorterDuffColorFilter> {
        public a() {
            super(6);
        }
    }
}
