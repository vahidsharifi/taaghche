package defpackage;

import com.google.android.exoplayer2.C;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
public final class e00 {
    public static final Charset a = Charset.forName(C.ASCII_NAME);
    public static final Charset b = Charset.forName(C.ISO88591_NAME);
    public static final Charset c = Charset.forName("UTF-8");
    public static final Charset d;
    public static final Charset e;

    static {
        Charset.forName("UTF-16BE");
        d = Charset.forName(C.UTF16LE_NAME);
        e = Charset.forName(C.UTF16_NAME);
    }
}
