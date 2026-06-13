package androidx.asynclayoutinflater.view;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import androidx.core.util.Pools;
import java.util.concurrent.ArrayBlockingQueue;

/* JADX INFO: loaded from: classes.dex */
public final class AsyncLayoutInflater {
    private static final String TAG = "AsyncLayoutInflater";
    public LayoutInflater mInflater;
    private Handler.Callback mHandlerCallback = new a();
    public Handler mHandler = new Handler(this.mHandlerCallback);
    public d mInflateThread = d.c;

    public interface OnInflateFinishedListener {
        void onInflateFinished(@NonNull View view, @LayoutRes int i, @Nullable ViewGroup viewGroup);
    }

    public class a implements Handler.Callback {
        public a() {
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            c cVar = (c) message.obj;
            if (cVar.d == null) {
                cVar.d = AsyncLayoutInflater.this.mInflater.inflate(cVar.c, cVar.b, false);
            }
            cVar.e.onInflateFinished(cVar.d, cVar.c, cVar.b);
            d dVar = AsyncLayoutInflater.this.mInflateThread;
            dVar.getClass();
            cVar.e = null;
            cVar.a = null;
            cVar.b = null;
            cVar.c = 0;
            cVar.d = null;
            dVar.b.release(cVar);
            return true;
        }
    }

    public static class b extends LayoutInflater {
        public static final String[] a = {"android.widget.", "android.webkit.", "android.app."};

        public b(Context context) {
            super(context);
        }

        @Override // android.view.LayoutInflater
        public final LayoutInflater cloneInContext(Context context) {
            return new b(context);
        }

        @Override // android.view.LayoutInflater
        public final View onCreateView(String str, AttributeSet attributeSet) {
            View viewCreateView;
            String[] strArr = a;
            for (int i = 0; i < 3; i++) {
                try {
                    viewCreateView = createView(str, strArr[i], attributeSet);
                } catch (ClassNotFoundException unused) {
                }
                if (viewCreateView != null) {
                    return viewCreateView;
                }
            }
            return super.onCreateView(str, attributeSet);
        }
    }

    public static class c {
        public AsyncLayoutInflater a;
        public ViewGroup b;
        public int c;
        public View d;
        public OnInflateFinishedListener e;
    }

    public static class d extends Thread {
        public static final d c;
        public ArrayBlockingQueue<c> a = new ArrayBlockingQueue<>(10);
        public Pools.SynchronizedPool<c> b = new Pools.SynchronizedPool<>(10);

        static {
            d dVar = new d();
            c = dVar;
            dVar.start();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            while (true) {
                try {
                    c cVarTake = this.a.take();
                    try {
                        cVarTake.d = cVarTake.a.mInflater.inflate(cVarTake.c, cVarTake.b, false);
                    } catch (RuntimeException unused) {
                    }
                    Message.obtain(cVarTake.a.mHandler, 0, cVarTake).sendToTarget();
                } catch (InterruptedException unused2) {
                }
            }
        }
    }

    public AsyncLayoutInflater(@NonNull Context context) {
        this.mInflater = new b(context);
    }

    @UiThread
    public void inflate(@LayoutRes int i, @Nullable ViewGroup viewGroup, @NonNull OnInflateFinishedListener onInflateFinishedListener) {
        if (onInflateFinishedListener == null) {
            throw new NullPointerException("callback argument may not be null!");
        }
        c cVarAcquire = this.mInflateThread.b.acquire();
        if (cVarAcquire == null) {
            cVarAcquire = new c();
        }
        cVarAcquire.a = this;
        cVarAcquire.c = i;
        cVarAcquire.b = viewGroup;
        cVarAcquire.e = onInflateFinishedListener;
        d dVar = this.mInflateThread;
        dVar.getClass();
        try {
            dVar.a.put(cVarAcquire);
        } catch (InterruptedException e) {
            throw new RuntimeException("Failed to enqueue async inflate request", e);
        }
    }
}
