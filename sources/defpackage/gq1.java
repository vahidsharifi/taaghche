package defpackage;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.firebase.crashlytics.internal.common.AbstractSpiCall;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class gq1 implements b91 {
    public final Map<String, List<fq1>> b;
    public volatile Map<String, String> c;

    public static final class a {
        public static final Map<String, List<fq1>> b;
        public Map<String, List<fq1>> a = b;

        static {
            String property = System.getProperty("http.agent");
            if (!TextUtils.isEmpty(property)) {
                int length = property.length();
                StringBuilder sb = new StringBuilder(property.length());
                for (int i = 0; i < length; i++) {
                    char cCharAt = property.charAt(i);
                    if ((cCharAt > 31 || cCharAt == '\t') && cCharAt < 127) {
                        sb.append(cCharAt);
                    } else {
                        sb.append('?');
                    }
                }
                property = sb.toString();
            }
            HashMap map = new HashMap(2);
            if (!TextUtils.isEmpty(property)) {
                map.put(AbstractSpiCall.HEADER_USER_AGENT, Collections.singletonList(new b(property)));
            }
            b = Collections.unmodifiableMap(map);
        }
    }

    public static final class b implements fq1 {

        @NonNull
        public final String a;

        public b(@NonNull String str) {
            this.a = str;
        }

        @Override // defpackage.fq1
        public final String a() {
            return this.a;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof b) {
                return this.a.equals(((b) obj).a);
            }
            return false;
        }

        public final int hashCode() {
            return this.a.hashCode();
        }

        public final String toString() {
            StringBuilder sbA = p12.a("StringHeaderFactory{value='");
            sbA.append(this.a);
            sbA.append('\'');
            sbA.append('}');
            return sbA.toString();
        }
    }

    public gq1(Map<String, List<fq1>> map) {
        this.b = Collections.unmodifiableMap(map);
    }

    @Override // defpackage.b91
    public final Map<String, String> a() {
        if (this.c == null) {
            synchronized (this) {
                if (this.c == null) {
                    this.c = Collections.unmodifiableMap(b());
                }
            }
        }
        return this.c;
    }

    public final Map<String, String> b() {
        HashMap map = new HashMap();
        for (Map.Entry<String, List<fq1>> entry : this.b.entrySet()) {
            List<fq1> value = entry.getValue();
            StringBuilder sb = new StringBuilder();
            int size = value.size();
            for (int i = 0; i < size; i++) {
                String strA = value.get(i).a();
                if (!TextUtils.isEmpty(strA)) {
                    sb.append(strA);
                    if (i != value.size() - 1) {
                        sb.append(',');
                    }
                }
            }
            String string = sb.toString();
            if (!TextUtils.isEmpty(string)) {
                map.put(entry.getKey(), string);
            }
        }
        return map;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof gq1) {
            return this.b.equals(((gq1) obj).b);
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        StringBuilder sbA = p12.a("LazyHeaders{headers=");
        sbA.append(this.b);
        sbA.append('}');
        return sbA.toString();
    }
}
