package defpackage;

import com.google.android.gms.measurement.internal.zzfs;
import com.google.firebase.perf.FirebasePerformance;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jt0 {
    public static int a(String str) {
        if (str == null) {
            return 0;
        }
        try {
            return f(str);
        } catch (IllegalArgumentException unused) {
            return 0;
        }
    }

    public static void b(zzfs zzfsVar, String str) {
        zzfsVar.zzay().zzj().zza(str);
    }

    public static /* synthetic */ String c(int i) {
        return i == 1 ? "px" : i == 2 ? "em" : i == 3 ? "ex" : i == 4 ? "in" : i == 5 ? "cm" : i == 6 ? "mm" : i == 7 ? "pt" : i == 8 ? "pc" : i == 9 ? "percent" : "null";
    }

    public static /* synthetic */ String d(int i) {
        return i == 1 ? "TIME_UNIT_UNKNOWN" : i == 2 ? "DAY" : i == 3 ? "WEEK" : i == 4 ? "MONTH" : i == 5 ? "YEAR" : "null";
    }

    public static /* synthetic */ int e(String str) {
        if (str == null) {
            throw new NullPointerException("Name is null");
        }
        if (str.equals("MANUAL")) {
            return 1;
        }
        if (str.equals("INFERENCE")) {
            return 2;
        }
        throw new IllegalArgumentException("No enum constant com.facebook.appevents.codeless.internal.EventBinding.MappingMethod.".concat(str));
    }

    public static /* synthetic */ int f(String str) {
        if (str == null) {
            throw new NullPointerException("Name is null");
        }
        if (str.equals("GET")) {
            return 1;
        }
        if (str.equals(FirebasePerformance.HttpMethod.PUT)) {
            return 2;
        }
        if (str.equals("POST")) {
            return 3;
        }
        if (str.equals(FirebasePerformance.HttpMethod.DELETE)) {
            return 4;
        }
        if (str.equals(FirebasePerformance.HttpMethod.HEAD)) {
            return 5;
        }
        if (str.equals(FirebasePerformance.HttpMethod.OPTIONS)) {
            return 6;
        }
        if (str.equals(FirebasePerformance.HttpMethod.TRACE)) {
            return 7;
        }
        if (str.equals(FirebasePerformance.HttpMethod.CONNECT)) {
            return 8;
        }
        if (str.equals(FirebasePerformance.HttpMethod.PATCH)) {
            return 9;
        }
        if (str.equals("PROPFIND")) {
            return 10;
        }
        if (str.equals("PROPPATCH")) {
            return 11;
        }
        if (str.equals("MKCOL")) {
            return 12;
        }
        if (str.equals("MOVE")) {
            return 13;
        }
        if (str.equals("COPY")) {
            return 14;
        }
        if (str.equals("LOCK")) {
            return 15;
        }
        if (str.equals("UNLOCK")) {
            return 16;
        }
        throw new IllegalArgumentException("No enum constant fi.iki.elonen.NanoHTTPD.Method.".concat(str));
    }

    public static /* synthetic */ int g(String str) {
        if (str == null) {
            throw new NullPointerException("Name is null");
        }
        if (str.equals("px")) {
            return 1;
        }
        if (str.equals("em")) {
            return 2;
        }
        if (str.equals("ex")) {
            return 3;
        }
        if (str.equals("in")) {
            return 4;
        }
        if (str.equals("cm")) {
            return 5;
        }
        if (str.equals("mm")) {
            return 6;
        }
        if (str.equals("pt")) {
            return 7;
        }
        if (str.equals("pc")) {
            return 8;
        }
        if (str.equals("percent")) {
            return 9;
        }
        throw new IllegalArgumentException("No enum constant com.caverock.androidsvg.SVG.Unit.".concat(str));
    }
}
