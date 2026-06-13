package defpackage;

import com.google.android.gms.internal.cloudmessaging.zzb;
import ir.mservices.mybook.R;
import java.util.TreeSet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class by2 implements ta2, zzb {
    public static int a = 7;
    public static final int[] b = {R.attr.borderColor, R.attr.borderWidth, R.attr.fill, R.attr.showBorder};
    public static final int[] c = {R.attr.footerStyle, R.attr.headerStyle};
    public static final int[] d = {R.attr.around, R.attr.aroundWidth, R.attr.borderRadius, R.attr.borderVisible, R.attr.pointerDirection, R.attr.pointerHeight, R.attr.pointerWidth, R.attr.surface};
    public static final int[] e = {R.attr.direction, R.attr.trColor};

    public /* synthetic */ by2() {
    }

    @Override // defpackage.ta2
    public Object e() {
        return new TreeSet();
    }

    @Override // com.google.android.gms.internal.cloudmessaging.zzb
    public ExecutorService zza(ThreadFactory threadFactory, int i) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), threadFactory);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return Executors.unconfigurableExecutorService(threadPoolExecutor);
    }

    public /* synthetic */ by2(nu nuVar) {
    }

    @Override // com.google.android.gms.internal.cloudmessaging.zzb
    public ScheduledExecutorService zza(int i, ThreadFactory threadFactory, int i2) {
        return Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, threadFactory));
    }
}
