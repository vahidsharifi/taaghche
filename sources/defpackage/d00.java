package defpackage;

import com.google.android.exoplayer2.C;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes3.dex */
public final class d00 {
    public static final Charset a;

    static {
        Charset charsetForName = Charset.forName("UTF-8");
        kb.e(charsetForName, "forName(\"UTF-8\")");
        a = charsetForName;
        kb.e(Charset.forName(C.UTF16_NAME), "forName(\"UTF-16\")");
        kb.e(Charset.forName("UTF-16BE"), "forName(\"UTF-16BE\")");
        kb.e(Charset.forName(C.UTF16LE_NAME), "forName(\"UTF-16LE\")");
        kb.e(Charset.forName(C.ASCII_NAME), "forName(\"US-ASCII\")");
        kb.e(Charset.forName(C.ISO88591_NAME), "forName(\"ISO-8859-1\")");
    }
}
