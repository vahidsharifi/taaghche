package defpackage;

import android.os.CountDownTimer;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class xc3 {
    public static xc3 c;
    public static a d;
    public boolean b = false;
    public ArrayList<b> a = new ArrayList<>();

    public class a extends CountDownTimer {
        public a(long j) {
            super(j, 1000L);
        }

        @Override // android.os.CountDownTimer
        public final void onFinish() {
            Iterator<b> it = xc3.this.a.iterator();
            while (it.hasNext()) {
                it.next().d();
            }
            xc3.this.b = false;
        }

        @Override // android.os.CountDownTimer
        public final void onTick(long j) {
            Iterator<b> it = xc3.this.a.iterator();
            while (it.hasNext()) {
                it.next().b(j);
            }
        }
    }

    public interface b {
        void b(long j);

        void d();
    }

    public static xc3 a() {
        if (c == null) {
            c = new xc3();
        }
        return c;
    }

    public static String b(long j) {
        String strValueOf = String.valueOf(j / 60000);
        if (strValueOf.length() == 1) {
            strValueOf = "0".concat(strValueOf);
        }
        String strValueOf2 = String.valueOf((j % 60000) / 1000);
        if (strValueOf2.length() == 1) {
            strValueOf2 = "0".concat(strValueOf2);
        }
        return tf3.b(String.format("%s:%s", strValueOf, strValueOf2));
    }

    public final void c() {
        this.b = true;
        a aVar = d;
        if (aVar != null) {
            aVar.cancel();
        }
        a aVar2 = new a(120000);
        d = aVar2;
        aVar2.start();
    }
}
