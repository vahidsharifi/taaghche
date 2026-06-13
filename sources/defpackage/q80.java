package defpackage;

import com.google.gson.JsonIOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.EnumSet;

/* JADX INFO: loaded from: classes2.dex */
public final class q80 implements ta2<Object> {
    public final /* synthetic */ Type a;

    public q80(Type type) {
        this.a = type;
    }

    @Override // defpackage.ta2
    public final Object e() {
        Type type = this.a;
        if (!(type instanceof ParameterizedType)) {
            StringBuilder sbA = p12.a("Invalid EnumSet type: ");
            sbA.append(this.a.toString());
            throw new JsonIOException(sbA.toString());
        }
        Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
        if (type2 instanceof Class) {
            return EnumSet.noneOf((Class) type2);
        }
        StringBuilder sbA2 = p12.a("Invalid EnumSet type: ");
        sbA2.append(this.a.toString());
        throw new JsonIOException(sbA2.toString());
    }
}
