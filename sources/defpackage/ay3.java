package defpackage;

import android.content.Context;
import com.google.android.gms.appset.AppSet;
import com.google.android.gms.appset.AppSetIdClient;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class ay3 implements ly3 {
    public final Object a = new Object();
    public final List<OnCompleteListener<AppSetIdInfo>> b = new ArrayList();

    public static final class a<TResult> implements OnCompleteListener<AppSetIdInfo> {
        public final /* synthetic */ vx3 b;

        public a(vx3 vx3Var) {
            this.b = vx3Var;
        }

        @Override // com.google.android.gms.tasks.OnCompleteListener
        public final void onComplete(Task<AppSetIdInfo> task) {
            synchronized (ay3.this.a) {
                ay3 ay3Var = ay3.this;
                List<OnCompleteListener<AppSetIdInfo>> list = ay3Var.b;
                if (list == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.MutableCollection<T>");
                }
                qp3.a(list).remove(ay3Var);
            }
            kb.e(task, "it");
            if (!task.isSuccessful()) {
                this.b.a(task.getException());
                return;
            }
            vx3 vx3Var = this.b;
            AppSetIdInfo result = task.getResult();
            kb.e(result, "it.result");
            String id = result.getId();
            ay3 ay3Var2 = ay3.this;
            AppSetIdInfo result2 = task.getResult();
            kb.e(result2, "it.result");
            int scope = result2.getScope();
            ay3Var2.getClass();
            vx3Var.a(id, scope != 1 ? scope != 2 ? hy3.UNKNOWN : hy3.DEVELOPER : hy3.APP);
        }
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // defpackage.ly3
    public final void a(Context context, vx3 vx3Var) {
        AppSetIdClient client = AppSet.getClient(context);
        kb.e(client, "AppSet.getClient(context)");
        Task<AppSetIdInfo> appSetIdInfo = client.getAppSetIdInfo();
        kb.e(appSetIdInfo, "client.appSetIdInfo");
        a aVar = new a(vx3Var);
        synchronized (this.a) {
            this.b.add(aVar);
        }
        appSetIdInfo.addOnCompleteListener(aVar);
    }
}
