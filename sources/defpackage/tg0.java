package defpackage;

import defpackage.ug0;
import java.lang.reflect.Type;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class tg0 implements du<Object, cu<?>> {
    public final /* synthetic */ Type a;
    public final /* synthetic */ Executor b;

    public tg0(Type type, Executor executor) {
        this.a = type;
        this.b = executor;
    }

    @Override // defpackage.du
    public final Type a() {
        return this.a;
    }

    @Override // defpackage.du
    public final cu<?> b(cu<Object> cuVar) {
        Executor executor = this.b;
        return executor == null ? cuVar : new ug0.a(executor, cuVar);
    }
}
