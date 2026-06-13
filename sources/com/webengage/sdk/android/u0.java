package com.webengage.sdk.android;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ScheduledThreadPoolExecutor;

/* JADX INFO: loaded from: classes2.dex */
class u0 implements ServiceConnection {
    private ScheduledThreadPoolExecutor a;
    private Messenger b;
    private Context c;
    private volatile boolean d;
    private volatile boolean e;
    private Queue<s0> f;
    private Intent g;
    private int h;
    private int i;
    private Map<Integer, s0> j;
    private String k;
    private final Object l;
    private final a m;
    private Messenger n;

    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 2) {
                super.handleMessage(message);
                return;
            }
            synchronized (u0.this.l) {
                int i = message.arg1;
                Logger.d("WebEngage", "YAIS: processing complete, service: " + u0.this.k + ", startId: " + i + ", Thread id: " + getLooper().getThread().getId());
                try {
                    if (u0.this.j.get(Integer.valueOf(i)) != null) {
                        ((s0) u0.this.j.get(Integer.valueOf(i))).a();
                        u0.this.j.remove(Integer.valueOf(i));
                    }
                } catch (Exception e) {
                    Logger.e("WebEngage", "YAIS: Some exception occurred while handling incoming messages from service: " + u0.this.k, e);
                }
                if (i == u0.this.i) {
                    Logger.d("WebEngage", "YAIS: disconnecting from service: " + u0.this.k);
                    u0.this.c.unbindService(u0.this);
                    u0.this.d = false;
                }
            }
        }
    }

    private u0() {
        this.a = new ScheduledThreadPoolExecutor(1);
        this.b = null;
        this.c = null;
        this.d = false;
        this.e = false;
        this.f = null;
        this.g = null;
        this.h = 0;
        this.i = 0;
        this.j = null;
        this.k = null;
        this.l = new Object();
        a aVar = new a(Looper.getMainLooper());
        this.m = aVar;
        this.n = new Messenger(aVar);
    }

    public u0(Context context, Intent intent) {
        this.a = new ScheduledThreadPoolExecutor(1);
        this.b = null;
        this.c = null;
        this.d = false;
        this.e = false;
        this.f = null;
        this.g = null;
        this.h = 0;
        this.i = 0;
        this.j = null;
        this.k = null;
        this.l = new Object();
        a aVar = new a(Looper.getMainLooper());
        this.m = aVar;
        this.n = new Messenger(aVar);
        this.c = context.getApplicationContext();
        this.f = new ArrayDeque();
        this.g = intent;
        this.j = new HashMap();
        this.k = intent.getComponent().getClassName();
    }

    private synchronized void a() {
        while (!this.f.isEmpty()) {
            this.f.poll().a();
        }
    }

    private void a(s0 s0Var) {
        synchronized (this.l) {
            Logger.d("WebEngage", "YAIS: sending message to service: " + this.k + ", startId: " + this.h);
            Message messageObtain = Message.obtain();
            messageObtain.obj = s0Var.b();
            messageObtain.arg1 = this.h;
            messageObtain.replyTo = this.n;
            try {
                this.b.send(messageObtain);
                this.j.put(Integer.valueOf(this.h), s0Var);
                int i = this.h;
                this.i = i;
                this.h = i + 1;
            } catch (Exception e) {
                Logger.e("WebEngage", "YAIS: Exception while sending message to service: " + s0Var.b(), e);
            }
        }
    }

    private synchronized void b() {
        Messenger messenger;
        while (!this.f.isEmpty()) {
            if (!this.d || (messenger = this.b) == null || !messenger.getBinder().isBinderAlive()) {
                if (this.e) {
                    return;
                }
                this.e = true;
                try {
                    this.c.bindService(this.g, this, 1);
                    return;
                } catch (Exception e) {
                    Logger.e("WebEngage", "YAIS: Exception while binding to service: " + this.g, e);
                    this.e = false;
                    a();
                    return;
                }
            }
            a(this.f.poll());
        }
    }

    public synchronized void a(Intent intent, BroadcastReceiver.PendingResult pendingResult) {
        Logger.d("WebEngage", "YAIS: Adding task to service: " + this.k);
        this.f.add(new s0(intent, this.a, pendingResult));
        b();
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        synchronized (this.l) {
            if (iBinder != null) {
                Logger.d("WebEngage", "YAIS: service connected: " + this.k);
                this.b = new Messenger(iBinder);
                this.d = true;
                this.e = false;
                b();
            } else {
                a();
            }
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        synchronized (this.l) {
            Logger.d("WebEngage", "YAIS: service disconnected: " + this.k);
            this.d = false;
            this.b = null;
            b();
        }
    }
}
