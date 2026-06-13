package defpackage;

import java.util.Arrays;
import java.util.Iterator;
import java.util.ServiceConfigurationError;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class s31 {
    public static /* synthetic */ Iterator a() {
        try {
            return Arrays.asList(new p5()).iterator();
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }

    public static void b(StringBuilder sb, String str, char c, String str2) {
        sb.append(str);
        sb.append(c);
        sb.append(str2);
    }

    public static /* synthetic */ String c(int i) {
        return i == 1 ? "PRE_COMP" : i == 2 ? "SOLID" : i == 3 ? "IMAGE" : i == 4 ? "NULL" : i == 5 ? "SHAPE" : i == 6 ? "TEXT" : i == 7 ? "UNKNOWN" : "null";
    }

    public static /* synthetic */ String d(int i) {
        return i == 1 ? "MERGE" : i == 2 ? "ADD" : i == 3 ? "SUBTRACT" : i == 4 ? "INTERSECT" : i == 5 ? "EXCLUDE_INTERSECTIONS" : "null";
    }
}
