package defpackage;

import androidx.core.app.NotificationCompat;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.lang.reflect.Method;
import kotlin.KotlinNullPointerException;
import retrofit2.HttpException;

/* JADX INFO: loaded from: classes3.dex */
public final class to1 implements hu<Object> {
    public final /* synthetic */ tu a;

    public to1(tu tuVar) {
        this.a = tuVar;
    }

    @Override // defpackage.hu
    public final void a(cu<Object> cuVar, ox2<Object> ox2Var) {
        kb.g(cuVar, NotificationCompat.CATEGORY_CALL);
        kb.g(ox2Var, "response");
        if (!ox2Var.b()) {
            this.a.resumeWith(jk2.k(new HttpException(ox2Var)));
            return;
        }
        Object obj = ox2Var.b;
        if (obj != null) {
            this.a.resumeWith(obj);
            return;
        }
        Object objCast = nl1.class.cast(cuVar.request().e.get(nl1.class));
        if (objCast == null) {
            KotlinNullPointerException kotlinNullPointerException = new KotlinNullPointerException();
            kb.k(kotlinNullPointerException, kb.class.getName());
            throw kotlinNullPointerException;
        }
        kb.b(objCast, "call.request().tag(Invocation::class.java)!!");
        Method method = ((nl1) objCast).a;
        StringBuilder sb = new StringBuilder();
        sb.append("Response from ");
        kb.b(method, FirebaseAnalytics.Param.METHOD);
        Class<?> declaringClass = method.getDeclaringClass();
        kb.b(declaringClass, "method.declaringClass");
        sb.append(declaringClass.getName());
        sb.append('.');
        sb.append(method.getName());
        sb.append(" was null but response body type was declared as non-null");
        this.a.resumeWith(jk2.k(new KotlinNullPointerException(sb.toString())));
    }

    @Override // defpackage.hu
    public final void b(cu<Object> cuVar, Throwable th) {
        kb.g(cuVar, NotificationCompat.CATEGORY_CALL);
        kb.g(th, "t");
        this.a.resumeWith(jk2.k(th));
    }
}
