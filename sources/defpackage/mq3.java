package defpackage;

import androidx.annotation.NonNull;
import defpackage.ed0;
import defpackage.t32;

/* JADX INFO: loaded from: classes.dex */
public final class mq3<Model> implements t32<Model, Model> {
    public static final mq3<?> a = new mq3<>();

    public static class a<Model> implements u32<Model, Model> {
        public static final a<?> a = new a<>();

        @Deprecated
        public a() {
        }

        @Override // defpackage.u32
        @NonNull
        public final t32<Model, Model> b(a52 a52Var) {
            return mq3.a;
        }

        @Override // defpackage.u32
        public final void teardown() {
        }
    }

    public static class b<Model> implements ed0<Model> {
        public final Model a;

        public b(Model model) {
            this.a = model;
        }

        @Override // defpackage.ed0
        @NonNull
        public final Class<Model> a() {
            return (Class<Model>) this.a.getClass();
        }

        @Override // defpackage.ed0
        public final void b() {
        }

        @Override // defpackage.ed0
        public final void c(@NonNull vk2 vk2Var, @NonNull ed0.a<? super Model> aVar) {
            aVar.f(this.a);
        }

        @Override // defpackage.ed0
        public final void cancel() {
        }

        @Override // defpackage.ed0
        @NonNull
        public final gd0 e() {
            return gd0.LOCAL;
        }
    }

    @Deprecated
    public mq3() {
    }

    @Override // defpackage.t32
    public final boolean a(@NonNull Model model) {
        return true;
    }

    @Override // defpackage.t32
    public final t32.a<Model> b(@NonNull Model model, int i, int i2, @NonNull sc2 sc2Var) {
        return new t32.a<>(new ua2(model), new b(model));
    }
}
