package defpackage;

import com.google.firebase.crashlytics.CrashlyticsAnalyticsListener;
import defpackage.um1;
import fi.iki.elonen.NanoHTTPD;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.ServerSocket;
import java.net.URL;
import java.util.Random;

/* JADX INFO: loaded from: classes3.dex */
public final class ye {
    public final rt0 a;
    public u12 b;

    public static final class a extends bb0<jq3, Integer> {
        public final rt0 c;
        public final String d;

        public a(rt0 rt0Var, String str) {
            kb.f(rt0Var, "eventFlowBus");
            this.c = rt0Var;
            this.d = str;
        }

        @Override // defpackage.bb0
        public final Integer a(jq3[] jq3VarArr) {
            int responseCode;
            kb.f(jq3VarArr, CrashlyticsAnalyticsListener.EVENT_PARAMS_KEY);
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(this.d).openConnection();
                httpURLConnection.setConnectTimeout(15000);
                httpURLConnection.setRequestMethod("GET");
                httpURLConnection.connect();
                responseCode = httpURLConnection.getResponseCode();
            } catch (Exception e) {
                e.printStackTrace();
                responseCode = -1;
            }
            return Integer.valueOf(responseCode);
        }

        @Override // defpackage.bb0
        public final void c(Integer num) {
            Integer num2 = num;
            if (num2 != null) {
                this.c.d(new pe(num2.intValue()));
            }
            um1 um1Var = (um1) b().getCoroutineContext().get(um1.b.a);
            if (um1Var != null ? um1Var.isActive() : true) {
                ic.c(b());
            }
        }
    }

    public ye(rt0 rt0Var) {
        this.a = rt0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a() {
        /*
            r6 = this;
            u12 r0 = r6.b
            if (r0 == 0) goto L83
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L2b
            java.net.ServerSocket r3 = r0.c
            if (r3 == 0) goto L12
            java.lang.Thread r3 = r0.e
            if (r3 == 0) goto L12
            r3 = 1
            goto L13
        L12:
            r3 = 0
        L13:
            if (r3 == 0) goto L27
            java.net.ServerSocket r3 = r0.c
            boolean r3 = r3.isClosed()
            if (r3 != 0) goto L27
            java.lang.Thread r0 = r0.e
            boolean r0 = r0.isAlive()
            if (r0 == 0) goto L27
            r0 = 1
            goto L28
        L27:
            r0 = 0
        L28:
            if (r0 != r1) goto L2b
            goto L2c
        L2b:
            r1 = 0
        L2c:
            r0 = 0
            if (r1 == 0) goto L81
            u12 r1 = r6.b
            if (r1 == 0) goto L81
            java.net.ServerSocket r2 = r1.c     // Catch: java.lang.Exception -> L69
            fi.iki.elonen.NanoHTTPD.e(r2)     // Catch: java.lang.Exception -> L69
            fi.iki.elonen.NanoHTTPD$a r2 = r1.f     // Catch: java.lang.Exception -> L69
            fi.iki.elonen.NanoHTTPD$f r2 = (fi.iki.elonen.NanoHTTPD.f) r2     // Catch: java.lang.Exception -> L69
            r2.getClass()     // Catch: java.lang.Exception -> L69
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Exception -> L69
            java.util.List<fi.iki.elonen.NanoHTTPD$b> r2 = r2.b     // Catch: java.lang.Exception -> L69
            r3.<init>(r2)     // Catch: java.lang.Exception -> L69
            java.util.Iterator r2 = r3.iterator()     // Catch: java.lang.Exception -> L69
        L4a:
            boolean r3 = r2.hasNext()     // Catch: java.lang.Exception -> L69
            if (r3 == 0) goto L61
            java.lang.Object r3 = r2.next()     // Catch: java.lang.Exception -> L69
            fi.iki.elonen.NanoHTTPD$b r3 = (fi.iki.elonen.NanoHTTPD.b) r3     // Catch: java.lang.Exception -> L69
            java.io.InputStream r4 = r3.a     // Catch: java.lang.Exception -> L69
            fi.iki.elonen.NanoHTTPD.e(r4)     // Catch: java.lang.Exception -> L69
            java.net.Socket r3 = r3.b     // Catch: java.lang.Exception -> L69
            fi.iki.elonen.NanoHTTPD.e(r3)     // Catch: java.lang.Exception -> L69
            goto L4a
        L61:
            java.lang.Thread r2 = r1.e     // Catch: java.lang.Exception -> L69
            if (r2 == 0) goto L73
            r2.join()     // Catch: java.lang.Exception -> L69
            goto L73
        L69:
            r2 = move-exception
            java.util.logging.Logger r3 = fi.iki.elonen.NanoHTTPD.k
            java.util.logging.Level r4 = java.util.logging.Level.SEVERE
            java.lang.String r5 = "Could not stop all connections"
            r3.log(r4, r5, r2)
        L73:
            me0 r2 = r1.p
            if (r2 == 0) goto L81
            r2.close()     // Catch: java.io.IOException -> L7b
            goto L7f
        L7b:
            r2 = move-exception
            r2.printStackTrace()
        L7f:
            r1.p = r0
        L81:
            r6.b = r0
        L83:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ye.a():void");
    }

    public final void b(String str, zn znVar) {
        kb.f(znVar, "activeFile");
        byte[] key = znVar.getKey();
        int i = u12.q;
        u12 u12Var = new u12(new Random().nextInt(1025) + 8000, str, key);
        this.b = u12Var;
        u12Var.d.getClass();
        u12Var.c = new ServerSocket();
        u12Var.c.setReuseAddress(true);
        NanoHTTPD.n nVar = new NanoHTTPD.n();
        Thread thread = new Thread(nVar);
        u12Var.e = thread;
        thread.setDaemon(true);
        u12Var.e.setName("NanoHttpd Main Listener");
        u12Var.e.start();
        while (!nVar.c && nVar.b == null) {
            try {
                Thread.sleep(10L);
            } catch (Throwable unused) {
            }
        }
        IOException iOException = nVar.b;
        if (iOException != null) {
            throw iOException;
        }
    }
}
