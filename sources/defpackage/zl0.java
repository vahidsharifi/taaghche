package defpackage;

import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zl0<TKey, TItemValue> {
    public b<TKey, TItemValue> a;
    public LinkedHashMap<Object, List<TItemValue>> b;
    public LinkedHashMap<Object, TKey> c;

    public class a implements b<TKey, TItemValue> {
    }

    public interface b<TKey, TItemValue> {
    }

    public zl0() {
        a aVar = new a();
        this.b = new LinkedHashMap<>();
        this.c = new LinkedHashMap<>();
        this.a = aVar;
    }
}
