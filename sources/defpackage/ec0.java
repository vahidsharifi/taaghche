package defpackage;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.UnrecoverableEntryException;
import java.security.cert.CertificateExpiredException;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.crypto.Cipher;

/* JADX INFO: loaded from: classes2.dex */
public final class ec0 {

    @VisibleForTesting
    public static final a f = new a();

    @SuppressLint({"StaticFieldLeak"})
    public static ec0 g;
    public final Map<String, b> a;
    public final Context b;
    public final e c;
    public final int d;
    public final KeyStore e;

    public static class a implements e {

        /* JADX INFO: renamed from: ec0$a$a, reason: collision with other inner class name */
        public class C0133a implements d {
            public final /* synthetic */ Cipher a;

            public C0133a(Cipher cipher) {
                this.a = cipher;
            }

            public final byte[] a(byte[] bArr) {
                return this.a.doFinal(bArr);
            }

            public final void b(int i, Key key) {
                this.a.init(i, key);
            }
        }

        public final d a(String str, String str2) {
            return new C0133a(Cipher.getInstance(str, str2));
        }
    }

    @VisibleForTesting
    public static class b {
        public final bc0 a;
        public int b;

        public b(int i, bc0 bc0Var) {
            this.b = i;
            this.a = bc0Var;
        }
    }

    public static class c {
        public final String a;

        @VisibleForTesting
        public c(String str) {
            this.a = str;
        }
    }

    public interface d {
    }

    public interface e {
    }

    public ec0(@NonNull Context context) {
        a aVar = f;
        int i = Build.VERSION.SDK_INT;
        this.a = new LinkedHashMap();
        this.b = context.getApplicationContext();
        this.c = aVar;
        this.d = i;
        KeyStore keyStore = null;
        if (i >= 19) {
            try {
                KeyStore keyStore2 = KeyStore.getInstance("AndroidKeyStore");
                try {
                    keyStore2.load(null);
                } catch (Exception unused) {
                }
                keyStore = keyStore2;
            } catch (Exception unused2) {
            }
        }
        this.e = keyStore;
        if (keyStore != null && i >= 23) {
            try {
                e(new ac0());
            } catch (Exception unused3) {
            }
        }
        if (keyStore != null) {
            try {
                e(new dc0());
            } catch (Exception unused4) {
            }
        }
        this.a.put("None", new b(0, new cc0()));
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.LinkedHashMap, java.util.Map<java.lang.String, ec0$b>] */
    @NonNull
    public final c a(@Nullable String str) {
        String[] strArrSplit = str.split(":");
        b bVar = strArrSplit.length == 2 ? (b) this.a.get(strArrSplit[0]) : null;
        bc0 bc0Var = bVar != null ? bVar.a : null;
        if (bc0Var == null) {
            return new c(str);
        }
        try {
            try {
                return d(bc0Var, bVar.b, strArrSplit[1]);
            } catch (Exception unused) {
                return d(bc0Var, bVar.b ^ 1, strArrSplit[1]);
            }
        } catch (Exception unused2) {
            return new c(str);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.LinkedHashMap, java.util.Map<java.lang.String, ec0$b>] */
    @Nullable
    public final String b(@Nullable String str) {
        try {
            b bVar = (b) this.a.values().iterator().next();
            bc0 bc0Var = bVar.a;
            try {
                int i = bVar.b;
                KeyStore.Entry entry = null;
                if (this.e != null) {
                    entry = this.e.getEntry(c(bc0Var, i), null);
                }
                return bc0Var.a() + ":" + Base64.encodeToString(bc0Var.d(this.c, this.d, entry, str.getBytes("UTF-8")), 0);
            } catch (InvalidKeyException e2) {
                if (!(e2.getCause() instanceof CertificateExpiredException) && !"android.security.keystore.KeyExpiredException".equals(e2.getClass().getName())) {
                    throw e2;
                }
                int i2 = bVar.b ^ 1;
                bVar.b = i2;
                String strC = c(bc0Var, i2);
                if (this.e.containsAlias(strC)) {
                    this.e.deleteEntry(strC);
                }
                bc0Var.b(this.c, strC, this.b);
                return b(str);
            }
        } catch (Exception unused) {
            return str;
        }
    }

    @NonNull
    public final String c(@NonNull bc0 bc0Var, int i) {
        StringBuilder sbE = wc0.e("appcenter.", i, ".");
        sbE.append(bc0Var.a());
        return sbE.toString();
    }

    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.LinkedHashMap, java.util.Map<java.lang.String, ec0$b>] */
    @NonNull
    public final c d(bc0 bc0Var, int i, String str) throws NoSuchAlgorithmException, KeyStoreException, UnrecoverableEntryException {
        KeyStore.Entry entry = null;
        if (this.e != null) {
            entry = this.e.getEntry(c(bc0Var, i), null);
        }
        String str2 = new String(bc0Var.c(this.c, this.d, entry, Base64.decode(str, 0)), "UTF-8");
        if (bc0Var != ((b) this.a.values().iterator().next()).a) {
            b(str2);
        }
        return new c(str2);
    }

    public final void e(@NonNull bc0 bc0Var) throws KeyStoreException {
        int i = 0;
        String strC = c(bc0Var, 0);
        String strC2 = c(bc0Var, 1);
        Date creationDate = this.e.getCreationDate(strC);
        Date creationDate2 = this.e.getCreationDate(strC2);
        if (creationDate2 != null && creationDate2.after(creationDate)) {
            strC = strC2;
            i = 1;
        }
        if (this.a.isEmpty() && !this.e.containsAlias(strC)) {
            bc0Var.b(this.c, strC, this.b);
        }
        this.a.put(bc0Var.a(), new b(i, bc0Var));
    }
}
