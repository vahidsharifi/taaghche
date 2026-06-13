package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class hv1 {
    public List<gv1> a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || hv1.class != obj.getClass()) {
            return false;
        }
        List<gv1> list = this.a;
        List<gv1> list2 = ((hv1) obj).a;
        return list != null ? list.equals(list2) : list2 == null;
    }

    public final int hashCode() {
        List<gv1> list = this.a;
        if (list != null) {
            return list.hashCode();
        }
        return 0;
    }
}
