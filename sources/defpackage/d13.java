package defpackage;

import androidx.annotation.NonNull;
import androidx.core.util.Pools;
import androidx.exifinterface.media.ExifInterface;
import defpackage.ax0;
import defpackage.ye3;
import io.adtrace.sdk.Constants;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes.dex */
public final class d13 {
    public final xx1<fo1, String> a = new xx1<>(1000);
    public final Pools.Pool<b> b = (ax0.c) ax0.a(10, new a());

    public class a implements ax0.b<b> {
        @Override // ax0.b
        public final b a() {
            try {
                return new b(MessageDigest.getInstance(Constants.SHA256));
            } catch (NoSuchAlgorithmException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public static final class b implements ax0.d {
        public final MessageDigest a;
        public final ye3.a b = new ye3.a();

        public b(MessageDigest messageDigest) {
            this.a = messageDigest;
        }

        @Override // ax0.d
        @NonNull
        public final ye3 b() {
            return this.b;
        }
    }

    public final String a(fo1 fo1Var) {
        String strA;
        synchronized (this.a) {
            strA = this.a.a(fo1Var);
        }
        if (strA == null) {
            b bVarAcquire = this.b.acquire();
            jk2.f(bVarAcquire);
            b bVar = bVarAcquire;
            try {
                fo1Var.b(bVar.a);
                byte[] bArrDigest = bVar.a.digest();
                char[] cArr = ns3.b;
                synchronized (cArr) {
                    for (int i = 0; i < bArrDigest.length; i++) {
                        int i2 = bArrDigest[i] & ExifInterface.MARKER;
                        int i3 = i * 2;
                        char[] cArr2 = ns3.a;
                        cArr[i3] = cArr2[i2 >>> 4];
                        cArr[i3 + 1] = cArr2[i2 & 15];
                    }
                    strA = new String(cArr);
                }
            } finally {
                this.b.release(bVar);
            }
        }
        synchronized (this.a) {
            this.a.d(fo1Var, strA);
        }
        return strA;
    }
}
