package defpackage;

import android.app.Activity;
import android.app.Application;
import androidx.activity.ComponentActivity;
import defpackage.vc0;

/* JADX INFO: loaded from: classes2.dex */
public final class z1 implements i51<Object> {
    public volatile vc0.b a;
    public final Object b = new Object();
    public final Activity c;
    public final i51<m2> d;

    public interface a {
        y1 b();
    }

    public z1(Activity activity) {
        this.c = activity;
        this.d = new p2((ComponentActivity) activity);
    }

    public final Object a() {
        if (!(this.c.getApplication() instanceof i51)) {
            if (Application.class.equals(this.c.getApplication().getClass())) {
                throw new IllegalStateException("Hilt Activity must be attached to an @HiltAndroidApp Application. Did you forget to specify your Application's class name in your manifest's <application />'s android:name attribute?");
            }
            StringBuilder sbA = p12.a("Hilt Activity must be attached to an @AndroidEntryPoint Application. Found: ");
            sbA.append(this.c.getApplication().getClass());
            throw new IllegalStateException(sbA.toString());
        }
        y1 y1VarB = ((a) je0.p(this.d, a.class)).b();
        Activity activity = this.c;
        vc0.a aVar = (vc0.a) y1VarB;
        aVar.getClass();
        activity.getClass();
        aVar.c = activity;
        return new vc0.b(aVar.a, aVar.b);
    }

    @Override // defpackage.i51
    public final Object i() {
        if (this.a == null) {
            synchronized (this.b) {
                if (this.a == null) {
                    this.a = (vc0.b) a();
                }
            }
        }
        return this.a;
    }
}
