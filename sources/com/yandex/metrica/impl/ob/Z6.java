package com.yandex.metrica.impl.ob;

import android.util.SparseArray;
import androidx.annotation.NonNull;
import defpackage.np;

/* JADX INFO: loaded from: classes2.dex */
public class Z6 {
    private static SparseArray<Z6> c;
    public final String a;
    public final String b;

    static {
        SparseArray<Z6> sparseArray = new SparseArray<>();
        c = sparseArray;
        sparseArray.put(EnumC0490k1.EVENT_TYPE_EXCEPTION_UNHANDLED.b(), new Z6("jvm", "binder"));
        c.put(EnumC0490k1.EVENT_TYPE_EXCEPTION_UNHANDLED_PROTOBUF.b(), new Z6("jvm", "binder"));
        c.put(EnumC0490k1.EVENT_TYPE_EXCEPTION_UNHANDLED_FROM_INTENT.b(), new Z6("jvm", "intent"));
        c.put(EnumC0490k1.EVENT_TYPE_EXCEPTION_UNHANDLED_FROM_FILE.b(), new Z6("jvm", np.COL_BOOK_FILE));
        c.put(EnumC0490k1.EVENT_TYPE_PREV_SESSION_NATIVE_CRASH.b(), new Z6("jni_native", np.COL_BOOK_FILE));
        c.put(EnumC0490k1.EVENT_TYPE_PREV_SESSION_NATIVE_CRASH_PROTOBUF.b(), new Z6("jni_native", np.COL_BOOK_FILE));
        c.put(EnumC0490k1.EVENT_TYPE_CURRENT_SESSION_NATIVE_CRASH.b(), new Z6("jni_native", np.COL_BOOK_FILE));
        c.put(EnumC0490k1.EVENT_TYPE_CURRENT_SESSION_NATIVE_CRASH_PROTOBUF.b(), new Z6("jni_native", np.COL_BOOK_FILE));
        c.put(EnumC0490k1.EVENT_TYPE_CURRENT_SESSION_CRASHPAD_CRASH_PROTOBUF.b(), new Z6("jni_native", np.COL_BOOK_FILE));
        c.put(EnumC0490k1.EVENT_TYPE_API_NATIVE_CRASH_PROTOBUF.b(), new Z6("jni_native", "binder"));
    }

    private Z6(@NonNull String str, @NonNull String str2) {
        this.a = str;
        this.b = str2;
    }

    public static Z6 a(int i) {
        return c.get(i);
    }
}
