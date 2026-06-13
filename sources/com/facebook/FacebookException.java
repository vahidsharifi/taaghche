package com.facebook;

import defpackage.ft0;
import defpackage.mx0;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public class FacebookException extends RuntimeException {

    public class a implements mx0.a {
        public final /* synthetic */ String a;

        public a(String str) {
            this.a = str;
        }

        @Override // mx0.a
        public final void a(boolean z) {
            if (z) {
                try {
                    ft0.a(this.a);
                } catch (Exception unused) {
                }
            }
        }
    }

    public FacebookException() {
    }

    @Override // java.lang.Throwable
    public String toString() {
        return getMessage();
    }

    public FacebookException(String str) {
        super(str);
        Random random = new Random();
        if (str == null || !c.f() || random.nextInt(100) <= 50) {
            return;
        }
        mx0.a(13, new a(str));
    }

    public FacebookException(String str, Throwable th) {
        super(str, th);
    }

    public FacebookException(Throwable th) {
        super(th);
    }
}
