package defpackage;

import androidx.annotation.NonNull;
import com.google.firebase.encoders.annotations.Encodable;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class rg extends bl {
    public final List<kv1> a;

    public rg(List<kv1> list) {
        this.a = list;
    }

    @Override // defpackage.bl
    @NonNull
    @Encodable.Field(name = "logRequest")
    public final List<kv1> a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof bl) {
            return this.a.equals(((bl) obj).a());
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    public final String toString() {
        StringBuilder sbA = p12.a("BatchedLogRequest{logRequests=");
        sbA.append(this.a);
        sbA.append("}");
        return sbA.toString();
    }
}
