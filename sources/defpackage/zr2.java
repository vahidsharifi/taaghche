package defpackage;

import java.io.File;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final class zr2 extends ThreadPoolExecutor {
    public static final int b;
    public ReentrantLock a;

    static {
        int iAvailableProcessors = 0;
        try {
            File[] fileArrListFiles = new File("/sys/devices/system/cpu/").listFiles(new yr2(Pattern.compile("cpu[0-9]+")));
            if (fileArrListFiles != null) {
                iAvailableProcessors = fileArrListFiles.length;
            }
        } catch (SecurityException unused) {
        }
        if (iAvailableProcessors <= 0) {
            iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        }
        b = iAvailableProcessors > 0 ? 1 + (iAvailableProcessors * 2) : 1;
    }

    public zr2(int i, int i2) {
        super(i, i2, 0L, TimeUnit.MILLISECONDS, new ArrayBlockingQueue(100));
        ReentrantLock reentrantLock = new ReentrantLock();
        this.a = reentrantLock;
        reentrantLock.newCondition();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public final void beforeExecute(Thread thread, Runnable runnable) {
        super.beforeExecute(thread, runnable);
        this.a.lock();
        this.a.unlock();
    }
}
