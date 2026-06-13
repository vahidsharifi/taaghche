package defpackage;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.VisibleForTesting;
import com.microsoft.appcenter.http.HttpException;
import defpackage.cf1;
import java.net.UnknownHostException;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class gf1 extends ef1 {

    @VisibleForTesting
    public static final long[] d;
    public final Handler b;
    public final Random c;

    public class a extends df1 {
        public int g;

        public a(cf1 cf1Var, String str, String str2, Map<String, String> map, cf1.a aVar, p83 p83Var) {
            super(cf1Var, str, str2, map, aVar, p83Var);
        }

        @Override // defpackage.df1, defpackage.p83
        public final void b(Exception exc) {
            String str;
            int i = this.g;
            long[] jArr = gf1.d;
            if (i >= jArr.length || !vf1.a(exc)) {
                this.f.b(exc);
                return;
            }
            long jNextInt = (!(exc instanceof HttpException) || (str = ((HttpException) exc).a.c.get("x-ms-retry-after-ms")) == null) ? 0L : Long.parseLong(str);
            if (jNextInt == 0) {
                int i2 = this.g;
                this.g = i2 + 1;
                long j = jArr[i2] / 2;
                jNextInt = j + ((long) gf1.this.c.nextInt((int) j));
            }
            boolean z = exc instanceof UnknownHostException;
            gf1.this.b.postDelayed(this, jNextInt);
        }
    }

    static {
        TimeUnit timeUnit = TimeUnit.MINUTES;
        d = new long[]{TimeUnit.SECONDS.toMillis(10L), timeUnit.toMillis(5L), timeUnit.toMillis(20L)};
    }

    public gf1(cf1 cf1Var) {
        Handler handler = new Handler(Looper.getMainLooper());
        super(cf1Var);
        this.c = new Random();
        this.b = handler;
    }

    @Override // defpackage.cf1
    public final o83 B(String str, String str2, Map<String, String> map, cf1.a aVar, p83 p83Var) {
        a aVar2 = new a(this.a, str, str2, map, aVar, p83Var);
        aVar2.run();
        return aVar2;
    }
}
