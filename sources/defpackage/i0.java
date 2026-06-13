package defpackage;

import defpackage.x03;
import org.xml.sax.Attributes;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i0 {
    public static int a(String str, int i, int i2) {
        return (str.hashCode() + i) * i2;
    }

    public static int b(Attributes attributes, int i) {
        return x03.a.a(attributes.getLocalName(i)).ordinal();
    }

    public static void c(StringBuilder sb, String str, String str2, String str3) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
    }

    public static void d(StringBuilder sb, String str, String str2, String str3, String str4) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
    }

    public static /* synthetic */ String e(int i) {
        return i == 1 ? "TYPE_EPUB" : i == 2 ? "TYPE_PDF" : i == 3 ? "TYPE_AUDIO" : "null";
    }
}
