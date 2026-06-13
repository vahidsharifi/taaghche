package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class J0 {
    private static final Set<Integer> a;
    private static final EnumSet<EnumC0490k1> b;
    private static final EnumSet<EnumC0490k1> c;
    private static final EnumSet<EnumC0490k1> d;
    private static final EnumSet<EnumC0490k1> e;
    private static final EnumSet<EnumC0490k1> f;
    private static final EnumSet<EnumC0490k1> g;
    private static final EnumSet<EnumC0490k1> h;
    public static final List<Integer> i;
    public static final List<Integer> j;

    static {
        Integer[] numArr = {Integer.valueOf(EnumC0490k1.EVENT_TYPE_EXCEPTION_USER_PROTOBUF.b()), Integer.valueOf(EnumC0490k1.EVENT_TYPE_EXCEPTION_USER_CUSTOM_PROTOBUF.b()), Integer.valueOf(EnumC0490k1.EVENT_TYPE_EXCEPTION_USER.b()), Integer.valueOf(EnumC0490k1.EVENT_TYPE_EXCEPTION_UNHANDLED_PROTOBUF.b()), Integer.valueOf(EnumC0490k1.EVENT_TYPE_EXCEPTION_UNHANDLED_FROM_FILE.b()), Integer.valueOf(EnumC0490k1.EVENT_TYPE_EXCEPTION_UNHANDLED_FROM_INTENT.b()), Integer.valueOf(EnumC0490k1.EVENT_TYPE_ANR.b())};
        HashSet hashSet = new HashSet();
        for (int i2 = 0; i2 < 7; i2++) {
            hashSet.add(numArr[i2]);
        }
        a = Collections.unmodifiableSet(hashSet);
        EnumC0490k1 enumC0490k1 = EnumC0490k1.EVENT_TYPE_UNDEFINED;
        EnumC0490k1 enumC0490k12 = EnumC0490k1.EVENT_TYPE_SEND_REFERRER;
        EnumC0490k1 enumC0490k13 = EnumC0490k1.EVENT_TYPE_APP_ENVIRONMENT_UPDATED;
        EnumC0490k1 enumC0490k14 = EnumC0490k1.EVENT_TYPE_APP_ENVIRONMENT_CLEARED;
        EnumC0490k1 enumC0490k15 = EnumC0490k1.EVENT_TYPE_ACTIVATION;
        EnumC0490k1 enumC0490k16 = EnumC0490k1.EVENT_TYPE_PREV_SESSION_NATIVE_CRASH;
        EnumC0490k1 enumC0490k17 = EnumC0490k1.EVENT_TYPE_PREV_SESSION_NATIVE_CRASH_PROTOBUF;
        EnumC0490k1 enumC0490k18 = EnumC0490k1.EVENT_TYPE_API_NATIVE_CRASH_PROTOBUF;
        b = EnumSet.of(enumC0490k1, EnumC0490k1.EVENT_TYPE_PURGE_BUFFER, enumC0490k12, enumC0490k13, enumC0490k14, enumC0490k15, enumC0490k16, enumC0490k17, enumC0490k18);
        EnumC0490k1 enumC0490k19 = EnumC0490k1.EVENT_TYPE_SET_USER_INFO;
        EnumC0490k1 enumC0490k110 = EnumC0490k1.EVENT_TYPE_REPORT_USER_INFO;
        EnumC0490k1 enumC0490k111 = EnumC0490k1.EVENT_TYPE_INIT;
        EnumC0490k1 enumC0490k112 = EnumC0490k1.EVENT_TYPE_APP_UPDATE;
        c = EnumSet.of(enumC0490k19, enumC0490k110, EnumC0490k1.EVENT_TYPE_IDENTITY, enumC0490k1, enumC0490k111, enumC0490k112, enumC0490k12, EnumC0490k1.EVENT_TYPE_ALIVE, EnumC0490k1.EVENT_TYPE_STARTUP, enumC0490k13, enumC0490k14, enumC0490k15, enumC0490k16, enumC0490k17, enumC0490k18, EnumC0490k1.EVENT_TYPE_WEBVIEW_SYNC);
        EnumC0490k1 enumC0490k113 = EnumC0490k1.EVENT_TYPE_UPDATE_FOREGROUND_TIME;
        EnumC0490k1 enumC0490k114 = EnumC0490k1.EVENT_TYPE_EXCEPTION_UNHANDLED_FROM_FILE;
        d = EnumSet.of(enumC0490k113, enumC0490k19, enumC0490k110, enumC0490k114);
        EnumC0490k1 enumC0490k115 = EnumC0490k1.EVENT_TYPE_EXCEPTION_UNHANDLED;
        EnumC0490k1 enumC0490k116 = EnumC0490k1.EVENT_TYPE_REGULAR;
        e = EnumSet.of(enumC0490k115, enumC0490k114, EnumC0490k1.EVENT_TYPE_EXCEPTION_UNHANDLED_FROM_INTENT, EnumC0490k1.EVENT_TYPE_EXCEPTION_UNHANDLED_PROTOBUF, EnumC0490k1.EVENT_TYPE_EXCEPTION_USER, EnumC0490k1.EVENT_TYPE_EXCEPTION_USER_PROTOBUF, EnumC0490k1.EVENT_TYPE_EXCEPTION_USER_CUSTOM_PROTOBUF, enumC0490k16, enumC0490k17, EnumC0490k1.EVENT_TYPE_CURRENT_SESSION_NATIVE_CRASH, EnumC0490k1.EVENT_TYPE_CURRENT_SESSION_NATIVE_CRASH_PROTOBUF, EnumC0490k1.EVENT_TYPE_CURRENT_SESSION_CRASHPAD_CRASH_PROTOBUF, enumC0490k18, enumC0490k116);
        f = EnumSet.of(EnumC0490k1.EVENT_TYPE_DIAGNOSTIC, EnumC0490k1.EVENT_TYPE_DIAGNOSTIC_STATBOX, EnumC0490k1.EVENT_TYPE_DIAGNOSTIC_DISABLE_STAT_SENDING, EnumC0490k1.EVENT_TYPE_APPMETRICA_DIAGNOSTICS);
        g = EnumSet.of(enumC0490k116);
        h = EnumSet.of(enumC0490k16, enumC0490k17, enumC0490k18);
        i = Arrays.asList(Integer.valueOf(enumC0490k111.b()), Integer.valueOf(EnumC0490k1.EVENT_TYPE_FIRST_ACTIVATION.b()), Integer.valueOf(enumC0490k12.b()), Integer.valueOf(enumC0490k112.b()));
        j = Arrays.asList(Integer.valueOf(EnumC0490k1.EVENT_TYPE_CLEANUP.b()));
    }

    public static boolean a(EnumC0490k1 enumC0490k1) {
        return !b.contains(enumC0490k1);
    }

    public static boolean b(EnumC0490k1 enumC0490k1) {
        return !c.contains(enumC0490k1);
    }

    public static boolean c(int i2) {
        return e.contains(EnumC0490k1.a(i2));
    }

    public static boolean d(int i2) {
        return !h.contains(EnumC0490k1.a(i2));
    }

    public static boolean e(int i2) {
        return g.contains(EnumC0490k1.a(i2));
    }

    public static boolean f(int i2) {
        return a.contains(Integer.valueOf(i2));
    }

    public static boolean a(int i2) {
        return f.contains(EnumC0490k1.a(i2));
    }

    public static boolean b(int i2) {
        return d.contains(EnumC0490k1.a(i2));
    }

    public static C0489k0 c(@Nullable String str, @NonNull Lm lm) {
        return a(str, EnumC0490k1.EVENT_TYPE_API_NATIVE_CRASH_PROTOBUF, lm);
    }

    public static C0489k0 a(@NonNull String str, @NonNull Lm lm) {
        return a(str, EnumC0490k1.EVENT_TYPE_CURRENT_SESSION_NATIVE_CRASH_PROTOBUF, lm);
    }

    public static C0489k0 b(@NonNull String str, @NonNull Lm lm) {
        return a(str, EnumC0490k1.EVENT_TYPE_PREV_SESSION_NATIVE_CRASH_PROTOBUF, lm);
    }

    private static C0489k0 a(@Nullable String str, @NonNull EnumC0490k1 enumC0490k1, @NonNull Lm lm) {
        S s = new S("", "", enumC0490k1.b(), 0, lm);
        if (str != null) {
            s.i(str);
        }
        return s;
    }

    public static C0489k0 a() {
        C0489k0 c0489k0 = new C0489k0();
        c0489k0.e = EnumC0490k1.EVENT_TYPE_DIAGNOSTIC_DISABLE_STAT_SENDING.b();
        try {
            c0489k0.b = new JSONObject().put("stat_sending", new JSONObject().put("disabled", true)).toString();
        } catch (Throwable unused) {
        }
        return c0489k0;
    }

    public static C0489k0 a(@Nullable String str, @NonNull byte[] bArr, @NonNull Lm lm) {
        return new S(bArr, str, EnumC0490k1.EVENT_TYPE_EXCEPTION_USER_CUSTOM_PROTOBUF.b(), lm);
    }

    public static C0489k0 a(String str, String str2, boolean z, @NonNull Lm lm) {
        HashMap map = new HashMap();
        map.put("type", str);
        map.put(defpackage.zn.COL_LINK, str2);
        map.put(TtmlNode.TEXT_EMPHASIS_AUTO, Boolean.valueOf(z));
        return new S(Bm.g(map), "", EnumC0490k1.EVENT_TYPE_APP_OPEN.b(), 0, lm);
    }
}
