package com.google.firebase.datatransport;

import android.content.Context;
import androidx.annotation.Keep;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.Dependency;
import defpackage.mt;
import defpackage.no3;
import defpackage.ro3;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class TransportRegistrar implements ComponentRegistrar {
    public static /* synthetic */ no3 lambda$getComponents$0(ComponentContainer componentContainer) {
        ro3.b((Context) componentContainer.get(Context.class));
        return ro3.a().c(mt.e);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<Component<?>> getComponents() {
        return Collections.singletonList(Component.builder(no3.class).add(Dependency.required(Context.class)).factory(TransportRegistrar$$Lambda$1.instance).build());
    }
}
