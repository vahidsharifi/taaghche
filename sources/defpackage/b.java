package defpackage;

import androidx.renderscript.Allocation;
import androidx.renderscript.Element;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b {
    public static int[] a() {
        return t6.c(11);
    }

    public static /* synthetic */ int b(int i) {
        if (i == 1) {
            return 0;
        }
        if (i == 2) {
            return 1;
        }
        if (i == 3) {
            return 2;
        }
        if (i == 4) {
            return 3;
        }
        if (i == 5) {
            return 7;
        }
        if (i == 6) {
            return 8;
        }
        if (i == 7) {
            return 9;
        }
        if (i == 8) {
            return 10;
        }
        if (i == 9) {
            return 11;
        }
        if (i == 10) {
            return 12;
        }
        if (i == 11) {
            return 13;
        }
        throw null;
    }

    public static String c(int i, String str, int i2, String str2, int i3) {
        StringBuilder sb = new StringBuilder(i);
        sb.append(str);
        sb.append(i2);
        sb.append(str2);
        sb.append(i3);
        return sb.toString();
    }

    public static boolean d(Allocation allocation, Element element) {
        return allocation.getType().getElement().isCompatible(element);
    }

    public static /* synthetic */ String e(int i) {
        return i == 1 ? "NO_ERROR" : i == 2 ? "PROTOCOL_ERROR" : i == 3 ? "INTERNAL_ERROR" : i == 4 ? "FLOW_CONTROL_ERROR" : i == 5 ? "REFUSED_STREAM" : i == 6 ? "CANCEL" : i == 7 ? "COMPRESSION_ERROR" : i == 8 ? "CONNECT_ERROR" : i == 9 ? "ENHANCE_YOUR_CALM" : i == 10 ? "INADEQUATE_SECURITY" : i == 11 ? "HTTP_1_1_REQUIRED" : "null";
    }
}
