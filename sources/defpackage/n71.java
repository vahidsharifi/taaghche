package defpackage;

import android.os.AsyncTask;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.facebook.GraphRequest;
import com.facebook.c;
import com.facebook.e;
import java.net.HttpURLConnection;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class n71 extends AsyncTask<Void, Void, List<o71>> {
    public final HttpURLConnection a = null;
    public final e b;
    public Exception c;

    public n71(e eVar) {
        this.b = eVar;
    }

    @Override // android.os.AsyncTask
    public final List<o71> doInBackground(Void[] voidArr) throws Throwable {
        List<o71> listH;
        try {
            HttpURLConnection httpURLConnection = this.a;
            if (httpURLConnection == null) {
                e eVar = this.b;
                eVar.getClass();
                listH = GraphRequest.f(eVar);
            } else {
                listH = GraphRequest.h(httpURLConnection, this.b);
            }
            return listH;
        } catch (Exception e) {
            this.c = e;
            return null;
        }
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(List<o71> list) {
        super.onPostExecute(list);
        Exception exc = this.c;
        if (exc != null) {
            String.format("onPostExecute: exception encountered during request: %s", exc.getMessage());
            HashSet<uv1> hashSet = c.a;
        }
    }

    @Override // android.os.AsyncTask
    public final void onPreExecute() {
        super.onPreExecute();
        HashSet<uv1> hashSet = c.a;
        if (this.b.a == null) {
            this.b.a = Thread.currentThread() instanceof HandlerThread ? new Handler() : new Handler(Looper.getMainLooper());
        }
    }

    public final String toString() {
        StringBuilder sbE = v1.e("{RequestAsyncTask: ", " connection: ");
        sbE.append(this.a);
        sbE.append(", requests: ");
        sbE.append(this.b);
        sbE.append("}");
        return sbE.toString();
    }
}
