package com.radaee.view;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.radaee.pdf.VNBlock;
import com.radaee.pdf.VNCache;
import com.radaee.pdf.VNPage;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes2.dex */
public class VThread extends HandlerThread implements VNPage.VNPageListener {
    private static Paint ms_paint;
    private boolean is_notified;
    private boolean is_waitting;
    private Rect m_dst;
    private Handler m_hand;
    private Handler m_handUI;
    private int m_pending;
    private Rect m_src;
    private Timer m_timer;
    private TimerTask m_timer_task;

    public class a extends TimerTask {
        public a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public final void run() {
            VThread.this.m_handUI.sendEmptyMessage(100);
        }
    }

    public class b extends Handler {
        public b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            if (message == null) {
                getLooper().quit();
                return;
            }
            int i = message.what;
            if (i == 0) {
                VNCache.render((4294967295L & ((long) message.arg2)) | (((long) message.arg1) << 32), false);
                VThread.this.m_handUI.sendMessage(VThread.this.m_handUI.obtainMessage(0, message.arg1, message.arg2));
                message.obj = null;
                super.handleMessage(message);
            } else if (i == 1) {
                VNCache.destroy((4294967295L & ((long) message.arg2)) | (((long) message.arg1) << 32));
                message.obj = null;
                super.handleMessage(message);
            } else if (i == 2) {
                VThread.this.m_handUI.sendMessage(VThread.this.m_handUI.obtainMessage(1, ((VFinder) message.obj).find(), 0));
                message.obj = null;
                super.handleMessage(message);
            } else if (i == 3) {
                VNBlock.Render((((long) message.arg1) << 32) | (4294967295L & ((long) message.arg2)));
                VThread.this.m_handUI.sendMessage(VThread.this.m_handUI.obtainMessage(2, message.arg1, message.arg2));
                super.handleMessage(message);
            } else if (i == 4) {
                VNBlock.destroy((((long) message.arg1) << 32) | (4294967295L & ((long) message.arg2)));
                super.handleMessage(message);
            } else if (i == 100) {
                getLooper().quit();
                super.handleMessage(message);
            }
            VThread.access$110(VThread.this);
        }
    }

    public VThread(Handler handler) {
        super("VThread");
        this.m_hand = null;
        this.m_handUI = null;
        this.m_timer_task = null;
        this.is_notified = false;
        this.is_waitting = false;
        this.m_pending = 0;
        this.m_src = new Rect();
        this.m_dst = new Rect();
        this.m_handUI = handler;
    }

    public static /* synthetic */ int access$110(VThread vThread) {
        int i = vThread.m_pending;
        vThread.m_pending = i - 1;
        return i;
    }

    private synchronized void notify_init() {
        if (this.is_waitting) {
            notify();
        } else {
            this.is_notified = true;
        }
    }

    private synchronized void wait_init() {
        try {
            if (this.is_notified) {
                this.is_notified = false;
            } else {
                this.is_waitting = true;
                wait();
                this.is_waitting = false;
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.radaee.pdf.VNPage.VNPageListener
    public void BlkDealloc(long j) {
        this.m_pending++;
        Handler handler = this.m_hand;
        handler.sendMessage(handler.obtainMessage(4, (int) (j >> 32), (int) j));
    }

    @Override // com.radaee.pdf.VNPage.VNPageListener
    public void BlkRender(long j) {
        this.m_pending++;
        Handler handler = this.m_hand;
        handler.sendMessage(handler.obtainMessage(3, (int) (j >> 32), (int) j));
    }

    @Override // com.radaee.pdf.VNPage.VNPageListener
    public void Dealloc(long j) {
        this.m_pending++;
        Handler handler = this.m_hand;
        handler.sendMessage(handler.obtainMessage(1, (int) (j >> 32), (int) j));
    }

    @Override // com.radaee.pdf.VNPage.VNPageListener
    public boolean Draw(long j, Canvas canvas, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (canvas == null) {
            return false;
        }
        Rect rect = this.m_src;
        rect.left = i;
        rect.top = i2;
        rect.right = i3;
        rect.bottom = i4;
        Rect rect2 = this.m_dst;
        rect2.left = i5;
        rect2.top = i6;
        rect2.right = i7;
        rect2.bottom = i8;
        if (ms_paint == null) {
            Paint paint = new Paint();
            ms_paint = paint;
            paint.setStyle(Paint.Style.FILL);
            ms_paint.setColor(-1);
        }
        Bitmap bitmapBmp = VNBlock.bmp(j);
        if (bitmapBmp != null) {
            canvas.drawBitmap(bitmapBmp, this.m_src, this.m_dst, (Paint) null);
            return true;
        }
        canvas.drawRect(this.m_dst, ms_paint);
        return VNBlock.getSta(j) == 0;
    }

    @Override // com.radaee.pdf.VNPage.VNPageListener
    public void Render(long j) {
        this.m_pending++;
        Handler handler = this.m_hand;
        handler.sendMessage(handler.obtainMessage(0, (int) (j >> 32), (int) j));
    }

    @Override // java.lang.Thread
    public synchronized void destroy() {
        try {
            this.m_timer.cancel();
            this.m_timer_task.cancel();
            this.m_timer = null;
            this.m_timer_task = null;
            this.m_hand.sendEmptyMessage(100);
            join();
            this.m_hand = null;
            this.m_handUI = null;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.os.HandlerThread
    public void onLooperPrepared() {
        notify_init();
    }

    @Override // java.lang.Thread
    public void start() {
        super.start();
        wait_init();
        this.m_timer = new Timer();
        a aVar = new a();
        this.m_timer_task = aVar;
        this.m_timer.schedule(aVar, 100L, 100L);
        this.m_hand = new b(getLooper());
    }

    public void start_find(VFinder vFinder) {
        this.m_pending++;
        Handler handler = this.m_hand;
        handler.sendMessage(handler.obtainMessage(2, vFinder));
    }

    public synchronized void wait_pending() {
        while (this.m_pending > 0) {
            try {
                wait(50L);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
