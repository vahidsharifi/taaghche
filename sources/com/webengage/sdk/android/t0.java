package com.webengage.sdk.android;

import android.app.Service;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import defpackage.p12;

/* JADX INFO: loaded from: classes2.dex */
abstract class t0 extends Service {
    private b a = null;
    private HandlerThread b = null;
    private Messenger c = null;

    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            StringBuilder sbA = p12.a("YAIS: Received bound message service: ");
            sbA.append(t0.this.getClass().getSimpleName());
            sbA.append(", start-id: ");
            sbA.append(message.arg1);
            sbA.append(", thread-id: ");
            sbA.append(Thread.currentThread().getId());
            Logger.d("WebEngage", sbA.toString());
            try {
                Message messageObtain = Message.obtain();
                messageObtain.copyFrom(message);
                messageObtain.what = 0;
                t0.this.a.sendMessage(messageObtain);
            } catch (Exception e) {
                StringBuilder sbA2 = p12.a("YAIS: Exception while sending message from Messenger to Service: ");
                sbA2.append(e.toString());
                Logger.e("WebEngage", sbA2.toString(), e);
            }
        }
    }

    public class b extends Handler {
        public b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            t0.this.a((Intent) message.obj);
            int i = message.what;
            if (i != 0) {
                if (i != 1) {
                    return;
                }
                t0.this.stopSelf(message.arg1);
            } else if (message.replyTo != null) {
                try {
                    Message messageObtain = Message.obtain();
                    messageObtain.what = 2;
                    messageObtain.arg1 = message.arg1;
                    message.replyTo.send(messageObtain);
                } catch (Exception e) {
                    Logger.e("WebEngage", "YAIS: Exception while replying to remote service", e);
                }
            }
        }
    }

    public abstract void a(Intent intent);

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.c.getBinder();
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        HandlerThread handlerThread = new HandlerThread(getClass().getSimpleName());
        this.b = handlerThread;
        handlerThread.start();
        this.a = new b(this.b.getLooper());
        this.c = new Messenger(new a(Looper.getMainLooper()));
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.b.quit();
    }

    @Override // android.app.Service
    public void onRebind(Intent intent) {
        super.onRebind(intent);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        Message messageObtain = Message.obtain();
        messageObtain.arg1 = i2;
        messageObtain.obj = intent;
        messageObtain.what = 1;
        this.a.sendMessage(messageObtain);
        return 2;
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        return super.onUnbind(intent);
    }
}
