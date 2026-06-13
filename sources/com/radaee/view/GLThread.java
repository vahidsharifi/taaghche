package com.radaee.view;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.radaee.pdf.Page;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: loaded from: classes2.dex */
public class GLThread extends Thread {
    private Handler m_hand = null;
    private Handler m_hand_gl = null;
    private boolean is_notified = false;
    private boolean is_waitting = false;

    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            if (message == null) {
                return;
            }
            int i = message.what;
            if (i == 0) {
                GLBlock gLBlock = (GLBlock) message.obj;
                gLBlock.bk_render();
                if (GLThread.this.m_hand_gl != null) {
                    GLThread.this.m_hand_gl.sendMessage(GLThread.this.m_hand_gl.obtainMessage(0, 0, 0, gLBlock));
                }
                message.obj = null;
                super.handleMessage(message);
                return;
            }
            if (i == 1) {
                ((GLBlock) message.obj).bk_destroy();
                message.obj = null;
                super.handleMessage(message);
                return;
            }
            if (i == 2) {
                int iFind = ((VFinder) message.obj).find();
                if (GLThread.this.m_hand_gl != null) {
                    GLThread.this.m_hand_gl.sendMessage(GLThread.this.m_hand_gl.obtainMessage(2, iFind, 0, message.obj));
                }
                message.obj = null;
                super.handleMessage(message);
                return;
            }
            if (i == 3) {
                ((GLReflowBlock) message.obj).render();
                return;
            }
            if (i == 4) {
                ((GLReflowBlock) message.obj).destroy();
                return;
            }
            if (i == 5) {
                ((Page) message.obj).Close();
            } else if (i == 100) {
                super.handleMessage(message);
                getLooper().quit();
            }
        }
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

    @Override // java.lang.Thread
    public synchronized void destroy() {
        Handler handler = this.m_hand;
        if (handler == null) {
            return;
        }
        try {
            handler.sendEmptyMessage(100);
            join();
            this.m_hand = null;
        } catch (InterruptedException unused) {
        }
    }

    public void find_start(VFinder vFinder) {
        Handler handler = this.m_hand;
        handler.sendMessage(handler.obtainMessage(2, vFinder));
    }

    public void reflow_destroy_page(Page page) {
        if (page == null) {
            return;
        }
        Handler handler = this.m_hand;
        handler.sendMessage(handler.obtainMessage(5, page));
    }

    public void reflow_end(GLReflowBlock gLReflowBlock) {
        if (gLReflowBlock.render_cancel()) {
            Handler handler = this.m_hand;
            handler.sendMessage(handler.obtainMessage(4, gLReflowBlock));
        }
    }

    public void reflow_start(GLReflowBlock gLReflowBlock) {
        if (gLReflowBlock.render_start()) {
            Handler handler = this.m_hand;
            handler.sendMessage(handler.obtainMessage(3, gLReflowBlock));
        }
    }

    public boolean render_end(GL10 gl10, GLBlock gLBlock) {
        if (gLBlock == null || !gLBlock.gl_end(gl10)) {
            return false;
        }
        Handler handler = this.m_hand;
        handler.sendMessage(handler.obtainMessage(1, gLBlock));
        return true;
    }

    public void render_start(GLBlock gLBlock) {
        if (gLBlock == null || !gLBlock.gl_start()) {
            return;
        }
        Handler handler = this.m_hand;
        handler.sendMessage(handler.obtainMessage(0, gLBlock));
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        Looper.prepare();
        this.m_hand = new a(Looper.myLooper());
        notify_init();
        Looper.loop();
    }

    public void set_handler(Handler handler) {
        this.m_hand_gl = handler;
    }

    @Override // java.lang.Thread
    public void start() {
        super.start();
        wait_init();
    }
}
