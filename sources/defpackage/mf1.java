package defpackage;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.DefaultLoadControl;
import defpackage.s32;
import defpackage.t32;
import java.io.InputStream;
import java.util.Queue;

/* JADX INFO: loaded from: classes.dex */
public final class mf1 implements t32<t61, InputStream> {
    public static final oc2<Integer> b = oc2.a("com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout", Integer.valueOf(DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_MS));

    @Nullable
    public final s32<t61, t61> a;

    public static class a implements u32<t61, InputStream> {
        public final s32<t61, t61> a = new s32<>();

        @Override // defpackage.u32
        @NonNull
        public final t32<t61, InputStream> b(a52 a52Var) {
            return new mf1(this.a);
        }

        @Override // defpackage.u32
        public final void teardown() {
        }
    }

    public mf1(@Nullable s32<t61, t61> s32Var) {
        this.a = s32Var;
    }

    @Override // defpackage.t32
    public final /* bridge */ /* synthetic */ boolean a(@NonNull t61 t61Var) {
        return true;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // defpackage.t32
    public final t32.a<InputStream> b(@NonNull t61 t61Var, int i, int i2, @NonNull sc2 sc2Var) {
        t61 t61Var2 = t61Var;
        s32<t61, t61> s32Var = this.a;
        if (s32Var != null) {
            s32.a<t61> aVarA = s32.a.a(t61Var2);
            t61 t61VarA = s32Var.a.a(aVarA);
            Queue<s32.a<?>> queue = s32.a.d;
            synchronized (queue) {
                queue.offer(aVarA);
            }
            t61 t61Var3 = t61VarA;
            if (t61Var3 == null) {
                s32<t61, t61> s32Var2 = this.a;
                s32Var2.getClass();
                s32Var2.a.d(s32.a.a(t61Var2), t61Var2);
            } else {
                t61Var2 = t61Var3;
            }
        }
        return new t32.a<>(t61Var2, new uf1(t61Var2, ((Integer) sc2Var.c(b)).intValue()));
    }
}
