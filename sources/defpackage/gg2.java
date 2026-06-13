package defpackage;

import java.io.Serializable;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class gg2 implements Serializable {
    public HashMap<m0, List<jb>> a;

    public static class b implements Serializable {
        public final HashMap<m0, List<jb>> a;

        public b(HashMap map, a aVar) {
            this.a = map;
        }

        private Object readResolve() {
            return new gg2(this.a);
        }
    }

    public gg2() {
        this.a = new HashMap<>();
    }

    private Object writeReplace() {
        return new b(this.a, null);
    }

    public final void a(m0 m0Var, List<jb> list) {
        if (this.a.containsKey(m0Var)) {
            this.a.get(m0Var).addAll(list);
        } else {
            this.a.put(m0Var, list);
        }
    }

    public gg2(HashMap<m0, List<jb>> map) {
        HashMap<m0, List<jb>> map2 = new HashMap<>();
        this.a = map2;
        map2.putAll(map);
    }
}
