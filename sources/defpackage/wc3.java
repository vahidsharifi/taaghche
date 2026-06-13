package defpackage;

import android.os.CountDownTimer;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class wc3 {
    public static wc3 c;
    public static a d;
    public boolean b = false;
    public final ArrayList<b> a = new ArrayList<>();

    public class a extends CountDownTimer {
        public a(long j) {
            super(j, 1000L);
        }

        @Override // android.os.CountDownTimer
        public final void onFinish() {
            Iterator<b> it = wc3.this.a.iterator();
            while (it.hasNext()) {
                it.next().d();
            }
            wc3.this.b = false;
        }

        @Override // android.os.CountDownTimer
        public final void onTick(long j) {
            Iterator<b> it = wc3.this.a.iterator();
            while (it.hasNext()) {
                it.next().b(j);
            }
        }
    }

    public interface b {
        void b(long j);

        void d();
    }

    public static wc3 a() {
        if (c == null) {
            c = new wc3();
        }
        return c;
    }

    public final void b(long j) {
        this.b = true;
        a aVar = d;
        if (aVar != null) {
            aVar.cancel();
        }
        if (j == 0) {
            j = 120000;
        }
        a aVar2 = new a(j);
        d = aVar2;
        aVar2.start();
    }
}
