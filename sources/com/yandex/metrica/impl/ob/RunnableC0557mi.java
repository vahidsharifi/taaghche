package com.yandex.metrica.impl.ob;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.net.TrafficStats;
import android.net.Uri;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.app.NotificationCompat;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.firebase.crashlytics.CrashlyticsAnalyticsListener;
import com.yandex.metrica.MetricaService;
import com.yandex.metrica.impl.ob.InterfaceC0457ii;
import com.yandex.metrica.impl.ob.M0;
import defpackage.th3;
import java.io.IOException;
import java.net.BindException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.mi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class RunnableC0557mi implements Runnable, InterfaceC0482ji {
    private final ServiceConnection a;
    private final Handler b;

    @NonNull
    private final Runnable c;
    private final HashMap<String, InterfaceC0358ei> d;
    private final Context e;
    private volatile boolean f;

    @Nullable
    private ServerSocket g;

    @Nullable
    private Hi h;

    @Nullable
    private C0866yn i;

    @NonNull
    private final W0 j;

    @NonNull
    private final M0.d k;

    @NonNull
    private final C0307ci l;

    @NonNull
    private final C0307ci m;

    @NonNull
    private final InterfaceC0457ii n;

    @NonNull
    private final Cn o;

    @NonNull
    private final Ym<Hi, List<Integer>> p;

    @NonNull
    private final C0281bi q;

    @NonNull
    private final C0532li r;
    private final String s;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.mi$a */
    public class a implements ServiceConnection {
        public a(RunnableC0557mi runnableC0557mi) {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.mi$b */
    public class b extends Handler {
        public b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what != 100) {
                return;
            }
            RunnableC0557mi.this.c();
            try {
                RunnableC0557mi.this.e.unbindService(RunnableC0557mi.this.a);
            } catch (Throwable unused) {
                RunnableC0557mi.this.j.reportEvent("socket_unbind_has_thrown_exception");
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.mi$c */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RunnableC0557mi runnableC0557mi = RunnableC0557mi.this;
            RunnableC0557mi.a(runnableC0557mi, runnableC0557mi.h);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.mi$d */
    public class d extends HashMap<String, InterfaceC0358ei> {

        /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.mi$d$a */
        public class a implements InterfaceC0358ei {
            public a() {
            }

            @Override // com.yandex.metrica.impl.ob.InterfaceC0358ei
            @NonNull
            public AbstractC0333di a(@NonNull Socket socket, @NonNull Uri uri, @NonNull C0507ki c0507ki) {
                RunnableC0557mi runnableC0557mi = RunnableC0557mi.this;
                return new Th(socket, uri, runnableC0557mi, runnableC0557mi.h, RunnableC0557mi.this.q.a(), c0507ki);
            }
        }

        /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.mi$d$b */
        public class b implements InterfaceC0358ei {
            public b() {
            }

            @Override // com.yandex.metrica.impl.ob.InterfaceC0358ei
            @NonNull
            public AbstractC0333di a(@NonNull Socket socket, @NonNull Uri uri, @NonNull C0507ki c0507ki) {
                RunnableC0557mi runnableC0557mi = RunnableC0557mi.this;
                return new C0408gi(socket, uri, runnableC0557mi, runnableC0557mi.h, c0507ki);
            }
        }

        public d() {
            put(TtmlNode.TAG_P, new a());
            put("i", new b());
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.mi$e */
    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RunnableC0557mi.f(RunnableC0557mi.this);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.mi$f */
    public enum f {
        OK,
        SHOULD_RETRY,
        ORDINARY_FAIL
    }

    public RunnableC0557mi(@NonNull Context context, @NonNull Ti ti, @NonNull InterfaceC0457ii interfaceC0457ii, @NonNull Ym<Hi, List<Integer>> ym, @NonNull Zh zh, @NonNull Zh zh2, @NonNull String str) {
        this(context, ti, P0.i().h(), P0.i().s(), Rh.a(), new C0307ci(TtmlNode.TEXT_EMPHASIS_MARK_OPEN, zh), new C0307ci("port_already_in_use", zh2), new C0281bi(context, ti), new C0532li(), interfaceC0457ii, ym, str);
    }

    private String b(@NonNull String str) {
        return th3.a("socket_", str);
    }

    public static void f(RunnableC0557mi runnableC0557mi) {
        runnableC0557mi.getClass();
        Intent intent = new Intent(runnableC0557mi.e, (Class<?>) MetricaService.class);
        intent.setAction("com.yandex.metrica.ACTION_BIND_TO_LOCAL_SERVER");
        try {
            if (!runnableC0557mi.e.bindService(intent, runnableC0557mi.a, 1)) {
                runnableC0557mi.j.reportEvent("socket_bind_has_failed");
            }
        } catch (Throwable unused) {
            runnableC0557mi.j.reportEvent("socket_bind_has_thrown_exception");
        }
        C0866yn c0866ynB = runnableC0557mi.o.b(runnableC0557mi);
        runnableC0557mi.i = c0866ynB;
        c0866ynB.start();
        runnableC0557mi.r.d();
    }

    @Override // java.lang.Runnable
    public void run() {
        Socket socketAccept;
        ServerSocket serverSocket;
        synchronized (this) {
            Hi hi = this.h;
            if (hi != null && a(hi) == f.SHOULD_RETRY) {
                this.f = false;
                long j = this.h.j;
                C0761un c0761un = (C0761un) this.o.b();
                c0761un.a(this.c);
                c0761un.a(this.c, j, TimeUnit.SECONDS);
                return;
            }
            if (U2.a(26)) {
                TrafficStats.setThreadStatsTag(40230);
            }
            if (this.g != null) {
                while (this.f) {
                    synchronized (this) {
                        socketAccept = null;
                        serverSocket = this.f ? this.g : null;
                    }
                    if (serverSocket != null) {
                        try {
                            socketAccept = serverSocket.accept();
                            C0507ki c0507ki = new C0507ki(new Qm(), new Pm());
                            if (U2.a(26)) {
                                TrafficStats.tagSocket(socketAccept);
                            }
                            new C0383fi(socketAccept, this, this.d, c0507ki).a();
                        } catch (Throwable unused) {
                            if (socketAccept != null) {
                            }
                        }
                        if (socketAccept != null) {
                            try {
                                socketAccept.close();
                            } catch (IOException unused2) {
                            }
                        }
                    }
                }
            }
        }
    }

    private synchronized void c(@NonNull Hi hi) {
        if (!this.f && this.k.a(hi.f)) {
            this.f = true;
        }
    }

    public void a() {
        this.b.removeMessages(100);
        this.r.e();
    }

    public synchronized void a(@NonNull Ti ti) {
        Hi hiM = ti.M();
        synchronized (this) {
            if (hiM != null) {
                c(hiM);
            }
        }
    }

    @VisibleForTesting
    public RunnableC0557mi(@NonNull Context context, @NonNull Ti ti, @NonNull M0 m0, @NonNull Cn cn, @NonNull W0 w0, @NonNull C0307ci c0307ci, @NonNull C0307ci c0307ci2, @NonNull C0281bi c0281bi, @NonNull C0532li c0532li, @NonNull InterfaceC0457ii interfaceC0457ii, @NonNull Ym<Hi, List<Integer>> ym, @NonNull String str) {
        this.a = new a(this);
        this.b = new b(Looper.getMainLooper());
        this.c = new c();
        this.d = new d();
        this.e = context;
        this.j = w0;
        this.l = c0307ci;
        this.m = c0307ci2;
        this.n = interfaceC0457ii;
        this.p = ym;
        this.o = cn;
        this.q = c0281bi;
        this.r = c0532li;
        String str2 = String.format("[YandexUID%sServer]", str);
        this.s = str2;
        this.k = m0.a(new e(), cn.b(), str2);
        b(ti.M());
        Hi hi = this.h;
        if (hi != null) {
            c(hi);
        }
    }

    @VisibleForTesting
    public synchronized void c() {
        try {
            this.f = false;
            C0866yn c0866yn = this.i;
            if (c0866yn != null) {
                c0866yn.d();
                this.i = null;
            }
            ServerSocket serverSocket = this.g;
            if (serverSocket != null) {
                serverSocket.close();
                this.g = null;
            }
        } catch (IOException unused) {
        }
    }

    public static void a(RunnableC0557mi runnableC0557mi, Hi hi) {
        synchronized (runnableC0557mi) {
            if (hi != null) {
                runnableC0557mi.c(hi);
            }
        }
    }

    @NonNull
    private synchronized f a(@NonNull Hi hi) {
        f fVar;
        Integer next;
        Throwable th;
        InterfaceC0457ii.a e2;
        Iterator<Integer> it = this.p.a(hi).iterator();
        Integer num = null;
        fVar = f.ORDINARY_FAIL;
        while (this.g == null && it.hasNext()) {
            try {
                next = it.next();
                if (next != null) {
                    try {
                        this.g = this.n.a(next.intValue());
                        fVar = f.OK;
                        this.l.a(this, next.intValue(), hi);
                    } catch (InterfaceC0457ii.a e3) {
                        e2 = e3;
                        String message = e2.getMessage();
                        Throwable cause = e2.getCause();
                        if (cause != null && message != null) {
                            Map<String, Object> mapA = a(next);
                            ((HashMap) mapA).put("exception", Log.getStackTraceString(cause));
                            this.j.reportEvent(b(message), mapA);
                        }
                    } catch (BindException unused) {
                        num = next;
                        fVar = f.SHOULD_RETRY;
                        this.m.a(this, num.intValue(), hi);
                    } catch (Throwable th2) {
                        th = th2;
                        Map<String, Object> mapA2 = a(next);
                        ((HashMap) mapA2).put("exception", Log.getStackTraceString(th));
                        this.j.reportEvent(b("open_error"), mapA2);
                    }
                }
            } catch (InterfaceC0457ii.a e4) {
                next = num;
                e2 = e4;
            } catch (BindException unused2) {
            } catch (Throwable th3) {
                next = num;
                th = th3;
            }
            num = next;
        }
        return fVar;
    }

    public synchronized void b() {
        if (this.f) {
            a();
            Handler handler = this.b;
            handler.sendMessageDelayed(handler.obtainMessage(100), TimeUnit.SECONDS.toMillis(this.h.a));
            this.r.c();
        }
    }

    private void b(@Nullable Hi hi) {
        this.h = hi;
        if (hi != null) {
            this.k.a(hi.e);
        }
    }

    public void b(int i, @NonNull C0507ki c0507ki) {
        this.j.reportEvent(b("sync_succeed"), a(i, c0507ki));
    }

    public synchronized void b(@NonNull Ti ti) {
        this.q.a(ti);
        Hi hiM = ti.M();
        if (hiM != null) {
            this.h = hiM;
            this.k.a(hiM.e);
            c(hiM);
        } else {
            c();
            b((Hi) null);
        }
    }

    private Map<String, Object> a(@Nullable Integer num) {
        HashMap map = new HashMap();
        map.put("port", num == null ? "" : String.valueOf(num));
        return map;
    }

    private Map<String, Object> a(int i, @NonNull C0507ki c0507ki) {
        Map<String, Object> mapA = a(Integer.valueOf(i));
        HashMap map = (HashMap) mapA;
        map.put("idle_interval", Double.valueOf(this.r.b()));
        map.put("background_interval", Double.valueOf(this.r.a()));
        map.put("request_read_time", Long.valueOf(c0507ki.d()));
        map.put("response_form_time", Long.valueOf(c0507ki.e()));
        map.put("response_send_time", Long.valueOf(c0507ki.f()));
        return mapA;
    }

    public void a(@NonNull String str, String str2) {
        HashMap map = new HashMap();
        map.put(NotificationCompat.MessagingStyle.Message.KEY_DATA_URI, str2);
        this.j.reportEvent("socket_" + str, map);
    }

    public void a(@NonNull String str) {
        this.j.reportEvent(b(str));
    }

    public void a(@NonNull String str, Throwable th) {
        this.j.reportError(b(str), th);
    }

    public void a(@NonNull String str, @Nullable Integer num) {
        this.j.reportEvent(b(str), a(num));
    }

    public void a(@NonNull Map<String, Object> map, int i, @NonNull C0507ki c0507ki) {
        Map<String, Object> mapA = a(i, c0507ki);
        ((HashMap) mapA).put(CrashlyticsAnalyticsListener.EVENT_PARAMS_KEY, map);
        this.j.reportEvent(b("reversed_sync_succeed"), mapA);
    }
}
