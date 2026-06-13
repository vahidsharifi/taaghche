package defpackage;

import java.io.Closeable;
import java.net.URL;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public interface cf1 extends Closeable {

    public interface a {
        void a(URL url, Map<String, String> map);

        String b();
    }

    o83 B(String str, String str2, Map<String, String> map, a aVar, p83 p83Var);

    void i();
}
