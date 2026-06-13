package defpackage;

import android.content.Context;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.location.Location;
import android.os.IBinder;
import com.google.android.gms.auth.AccountChangeEventsRequest;
import com.google.android.gms.auth.AccountChangeEventsResponse;
import com.google.android.gms.auth.zzl;
import com.google.android.gms.internal.auth.zze;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import ir.mservices.mybook.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class r70 implements do4, Continuation {
    public static r70 b;
    public Object a;

    public /* synthetic */ r70(Object obj) {
        this.a = obj;
    }

    public static r70 c(Context context) {
        if (b == null) {
            b = new r70(context);
        }
        return b;
    }

    public final void a(xo3 xo3Var) {
        ((List) this.a).add(xo3Var);
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [ej<?, java.lang.Float>, gz0] */
    /* JADX WARN: Type inference failed for: r2v2, types: [ej<?, java.lang.Float>, gz0] */
    /* JADX WARN: Type inference failed for: r3v0, types: [ej<?, java.lang.Float>, gz0] */
    public final void b(Path path) {
        int size = ((List) this.a).size();
        while (true) {
            size--;
            if (size < 0) {
                return;
            }
            xo3 xo3Var = (xo3) ((List) this.a).get(size);
            PathMeasure pathMeasure = ys3.a;
            if (xo3Var != null && !xo3Var.a) {
                ys3.a(path, xo3Var.d.k() / 100.0f, xo3Var.e.k() / 100.0f, xo3Var.f.k() / 360.0f);
            }
        }
    }

    public final void d(iq iqVar, int i, ry0 ry0Var, String str, String str2, String str3) {
        String string;
        String string2;
        String string3;
        ArrayList<qy0> arrayList;
        String string4 = ((Context) this.a).getResources().getString(R.string.box2);
        if (iqVar.title == null) {
            StringBuilder sbA = p12.a(string4);
            sbA.append(iqVar.getAnalyticLabel());
            string = sbA.toString();
        } else {
            StringBuilder sbA2 = p12.a(string4);
            sbA2.append(iqVar.title);
            string = sbA2.toString();
        }
        String str4 = string;
        f5 f5VarA = f5.a((Context) this.a);
        String ecommerceId = iqVar.getEcommerceId();
        int i2 = i + 1;
        if (ry0Var == null || (arrayList = ry0Var.list) == null || arrayList.size() == 0) {
            string2 = ((Context) this.a).getResources().getString(R.string.first_page);
        } else {
            String strA = "";
            for (qy0 qy0Var : ry0Var.list) {
                StringBuilder sbA3 = p12.a(strA);
                sbA3.append(ry0Var.getFilterTag(qy0Var.type, (Context) this.a));
                String string5 = sbA3.toString();
                strA = ma0.m(qy0Var.tag) ? o12.a(v1.e(string5, ":"), qy0Var.value, "|") : h0.a(v1.e(string5, ":"), qy0Var.tag, "|");
            }
            string2 = strA.substring(0, strA.length() - 1);
        }
        if (ma0.m(null)) {
            string3 = string2;
        } else {
            StringBuilder sbA4 = p12.a(string2);
            sbA4.append(((Context) this.a).getResources().getString(R.string.box));
            sbA4.append((String) null);
            string3 = sbA4.toString();
        }
        f5VarA.b(ecommerceId, str4, i2, string3, str, str2, str3);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.a;
        if (task.isSuccessful()) {
            taskCompletionSource.trySetResult((Location) task.getResult());
        } else {
            Exception exception = task.getException();
            if (exception != null) {
                taskCompletionSource.setException(exception);
            }
        }
        return taskCompletionSource.getTask();
    }

    @Override // defpackage.do4
    public final /* synthetic */ Object zza(IBinder iBinder) {
        AccountChangeEventsResponse accountChangeEventsResponseZzh = zze.zzb(iBinder).zzh((AccountChangeEventsRequest) this.a);
        zzl.d(accountChangeEventsResponseZzh);
        return accountChangeEventsResponseZzh.getEvents();
    }

    public /* synthetic */ r70() {
        this.a = new ArrayList();
    }
}
