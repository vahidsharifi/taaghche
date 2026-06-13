package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class st0 {
    public static byte[] a;

    public static final void a(um1 um1Var) {
        kb.f(um1Var, "<this>");
        um1Var.a(null);
    }

    public static void b(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            int i = inputStream.read();
            while (i != -1) {
                byteArrayOutputStream.write(i);
                i = inputStream.read();
            }
        } catch (IOException e) {
            pa.d(e);
            pa.i(e);
            e.printStackTrace();
        }
        a = byteArrayOutputStream.toByteArray();
    }
}
