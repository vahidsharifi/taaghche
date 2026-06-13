package defpackage;

import android.app.Application;
import android.util.Base64;
import io.realm.internal.IOException;
import io.realm.internal.SharedRealm;
import io.realm.l;
import io.realm.m;
import java.io.File;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final class uc0 {
    public final kr2 a;
    public final Application b;
    public final Integer c;
    public final t81 d;
    public final String e;
    public final Boolean f;
    public ul2<byte[]> g = km0.b(new a(this, 1));
    public ul2<String> h = km0.b(new a(this, 2));
    public ul2<String> i = km0.b(new a(this, 3));
    public ul2<l> j = km0.b(new a(this, 0));

    public static final class a<T> implements ul2<T> {
        public final uc0 a;
        public final int b;

        public a(uc0 uc0Var, int i) {
            this.a = uc0Var;
            this.b = i;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.ul2
        public final T get() {
            int i = this.b;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        this.a.d.getClass();
                        return "MyLibrary.realm";
                    }
                    if (i != 3) {
                        throw new AssertionError(this.b);
                    }
                    this.a.d.getClass();
                    return "enc_";
                }
                uc0 uc0Var = this.a;
                t81 t81Var = uc0Var.d;
                String str = uc0Var.e;
                t81Var.getClass();
                T t = (T) Base64.decode(str, 2);
                ic.e(t);
                return t;
            }
            uc0 uc0Var2 = this.a;
            kr2 kr2Var = uc0Var2.a;
            Application application = uc0Var2.b;
            int iIntValue = uc0Var2.c.intValue();
            byte[] bArr = this.a.g.get();
            boolean zBooleanValue = this.a.f.booleanValue();
            String str2 = this.a.h.get();
            String str3 = this.a.i.get();
            kr2Var.getClass();
            Object obj = l.k;
            synchronized (l.class) {
                if (io.realm.a.g == null) {
                    if (application == null) {
                        throw new IllegalArgumentException("Non-null context required.");
                    }
                    l.V(application);
                    cr2.a(application);
                    l.l0(new m.a(application).a());
                    va2.a().getClass();
                    if (application.getApplicationContext() != null) {
                        io.realm.a.g = application.getApplicationContext();
                    } else {
                        io.realm.a.g = application;
                    }
                    SharedRealm.initialize(new File(application.getFilesDir(), ".realm.temp"));
                }
            }
            pa.c("RealmDB:getRealmInstance");
            m.a aVar = new m.a(io.realm.a.g);
            if (str2 == null || str2.isEmpty()) {
                throw new IllegalArgumentException("A non-empty filename must be provided");
            }
            aVar.b = str2;
            aVar.d = 22L;
            aVar.e = new ir2(kr2Var, iIntValue);
            m mVarA = aVar.a();
            kr2Var.a = mVarA;
            if (zBooleanValue) {
                l.l0(mVarA);
            } else {
                StringBuilder sbA = p12.a(str3);
                sbA.append(kr2Var.a.b);
                String string = sbA.toString();
                if (string == null || string.isEmpty()) {
                    throw new IllegalArgumentException("A non-empty filename must be provided");
                }
                aVar.b = string;
                if (bArr == null) {
                    throw new IllegalArgumentException("A non-null key must be provided");
                }
                if (bArr.length != 64) {
                    throw new IllegalArgumentException(String.format(Locale.US, "The provided key must be %s bytes. Yours was: %s", 64, Integer.valueOf(bArr.length)));
                }
                aVar.c = Arrays.copyOf(bArr, bArr.length);
                m mVarA2 = aVar.a();
                m mVar = kr2Var.a;
                int i2 = er2.a;
                File file = new File(mVar.c);
                File file2 = new File(mVarA2.c);
                l lVarH0 = null;
                if (!file2.exists()) {
                    try {
                        if (file.exists()) {
                            try {
                                lVarH0 = l.h0(mVar);
                                lVarH0.R(file2, mVarA2.a());
                                lVarH0.close();
                            } catch (IOException e) {
                                e.printStackTrace();
                                pa.d(e);
                                pa.i(e);
                                if (lVarH0 != null) {
                                    lVarH0.close();
                                }
                                try {
                                    Object obj2 = l.k;
                                } catch (IllegalStateException e2) {
                                    pa.d(e2);
                                    pa.i(e2);
                                    e2.printStackTrace();
                                }
                            }
                            io.realm.a.x(mVar);
                        }
                    } catch (Throwable th) {
                        if (lVarH0 != null) {
                            lVarH0.close();
                        }
                        try {
                            Object obj3 = l.k;
                            io.realm.a.x(mVar);
                        } catch (IllegalStateException e3) {
                            pa.d(e3);
                            pa.i(e3);
                            e3.printStackTrace();
                        }
                        throw th;
                    }
                }
                l.l0(mVarA2);
            }
            T t2 = (T) l.g0();
            ic.e(t2);
            return t2;
        }
    }

    public uc0(t81 t81Var, kr2 kr2Var, Application application, Boolean bool, Integer num, String str) {
        this.a = kr2Var;
        this.b = application;
        this.c = num;
        this.d = t81Var;
        this.e = str;
        this.f = bool;
    }
}
