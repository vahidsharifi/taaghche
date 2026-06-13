package defpackage;

import android.os.AsyncTask;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.ListAdapter;
import androidx.annotation.NonNull;
import ir.mservices.mybook.R;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public abstract class rq0 extends u2 {
    public View b;
    public AtomicBoolean c;
    public boolean d;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                rq0.this.c();
            } catch (Exception unused) {
                rq0 rq0Var = rq0.this;
                View view = rq0Var.b;
                rq0Var.getClass();
                rq0Var.e(false);
            }
        }
    }

    public static class b extends AsyncTask<Void, Void, Exception> {
        public static final BlockingQueue<Runnable> c;
        public static final a d;
        public static final ThreadPoolExecutor e;
        public rq0 a;
        public boolean b;

        public class a implements ThreadFactory {
            public final AtomicInteger a = new AtomicInteger(1);

            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(@NonNull Runnable runnable) {
                StringBuilder sbA = p12.a("TG_AsyncTask #");
                sbA.append(this.a.getAndIncrement());
                return new Thread(runnable, sbA.toString());
            }
        }

        static {
            int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
            LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue(128);
            c = linkedBlockingQueue;
            a aVar = new a();
            d = aVar;
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(Math.max(2, Math.min(iAvailableProcessors - 1, 4)), (iAvailableProcessors * 2) + 1, 30L, TimeUnit.SECONDS, linkedBlockingQueue, aVar);
            threadPoolExecutor.allowCoreThreadTimeOut(true);
            e = threadPoolExecutor;
        }

        public b(rq0 rq0Var) {
            this.a = rq0Var;
        }

        @Override // android.os.AsyncTask
        public final Exception doInBackground(Void[] voidArr) {
            try {
                this.b = this.a.c();
                return null;
            } catch (Exception e2) {
                return e2;
            }
        }

        @Override // android.os.AsyncTask
        public final void onPostExecute(Exception exc) {
            Exception exc2 = exc;
            this.a.e(this.b);
            if (exc2 == null) {
                tq0 tq0Var = (tq0) this.a;
                List<Item> list = tq0Var.j;
                if (list != 0 && list.size() != 0) {
                    ((es) tq0Var.h).c(tq0Var.j);
                }
                tq0Var.f();
            } else {
                rq0 rq0Var = this.a;
                View view = rq0Var.b;
                rq0Var.e(false);
            }
            this.a.d();
        }

        @Override // android.os.AsyncTask
        public final void onPreExecute() {
            super.onPreExecute();
        }
    }

    public rq0(ListAdapter listAdapter) {
        super(listAdapter);
        this.b = null;
        this.c = new AtomicBoolean(true);
        this.d = true;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public final boolean areAllItemsEnabled() {
        return false;
    }

    public abstract boolean c();

    public final void d() {
        this.b = null;
        notifyDataSetChanged();
    }

    public final void e(boolean z) {
        boolean z2 = z == this.c.get();
        this.c.set(z);
        if (z2) {
            return;
        }
        notifyDataSetChanged();
    }

    @Override // defpackage.u2, android.widget.Adapter
    public final int getCount() {
        return this.c.get() ? super.getCount() + 1 : super.getCount();
    }

    @Override // defpackage.u2, android.widget.Adapter
    public final Object getItem(int i) {
        if (i >= super.getCount()) {
            return null;
        }
        return super.getItem(i);
    }

    @Override // defpackage.u2, android.widget.BaseAdapter, android.widget.Adapter
    public final int getItemViewType(int i) {
        if (i == this.a.getCount()) {
            return -1;
        }
        return super.getItemViewType(i);
    }

    @Override // defpackage.u2, android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        if (i != super.getCount() || !this.c.get()) {
            return super.getView(i, view, viewGroup);
        }
        if (this.b == null) {
            zq0 zq0Var = (zq0) this;
            View viewY2 = zq0Var.l.Y2(viewGroup);
            if (viewY2 == null) {
                if (zq0Var.getCount() == 1) {
                    viewY2 = zq0Var.f.inflate(R.layout.row_loading_big_dark, viewGroup, false);
                    viewY2.setLayoutParams(new AbsListView.LayoutParams(-1, (int) ((qk2.g(zq0Var.e) - qk2.c(8.0f, zq0Var.e)) - zq0Var.e.getResources().getDimension(R.dimen.tab_bar_height))));
                } else {
                    viewY2 = zq0Var.f.inflate(R.layout.row_loading_small_dark, viewGroup, false);
                }
            }
            this.b = viewY2;
            if (this.d) {
                new b(this).executeOnExecutor(b.e, new Void[0]);
            } else {
                e(true);
                new Handler().post(new a());
            }
        }
        return this.b;
    }

    @Override // defpackage.u2, android.widget.BaseAdapter, android.widget.Adapter
    public final int getViewTypeCount() {
        return super.getViewTypeCount() + 1;
    }

    @Override // defpackage.u2, android.widget.BaseAdapter, android.widget.ListAdapter
    public final boolean isEnabled(int i) {
        if (i >= super.getCount()) {
            return false;
        }
        return super.isEnabled(i);
    }
}
