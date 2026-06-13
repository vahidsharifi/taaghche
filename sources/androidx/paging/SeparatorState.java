package androidx.paging;

import androidx.paging.PageEvent;
import com.google.firebase.remoteconfig.internal.ConfigFetchHandler;
import defpackage.fm1;
import defpackage.ie0;
import defpackage.j50;
import defpackage.kb;
import defpackage.o41;
import defpackage.x90;
import defpackage.z90;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class SeparatorState<R, T extends R> {
    public final TerminalSeparatorType a;
    public final o41<T, T, x90<? super R>, Object> b;
    public final List<TransformablePage<T>> c;
    public boolean d;
    public boolean e;
    public final MutableLoadStateCollection f;
    public LoadStates g;
    public int h;
    public int i;
    public boolean j;
    public boolean k;

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TerminalSeparatorType.values().length];
            iArr[TerminalSeparatorType.FULLY_COMPLETE.ordinal()] = 1;
            iArr[TerminalSeparatorType.SOURCE_COMPLETE.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @ie0(c = "androidx.paging.SeparatorState", f = "Separators.kt", l = {213, 215}, m = "onEvent")
    public static final class a extends z90 {
        public SeparatorState a;
        public /* synthetic */ Object b;
        public final /* synthetic */ SeparatorState<R, T> c;
        public int d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(SeparatorState<R, T> separatorState, x90<? super a> x90Var) {
            super(x90Var);
            this.c = separatorState;
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            return this.c.a(null, this);
        }
    }

    @ie0(c = "androidx.paging.SeparatorState", f = "Separators.kt", l = {305, 368, 380, 386, 398, 407, ConfigFetchHandler.HTTP_TOO_MANY_REQUESTS, 438, 451, 462}, m = "onInsert")
    public static final class b extends z90 {
        public SeparatorState a;
        public PageEvent.Insert b;
        public ArrayList c;
        public ArrayList d;
        public Object e;
        public Object f;
        public Object g;
        public Object h;
        public Object i;
        public ArrayList j;
        public boolean k;
        public int l;
        public int m;
        public int n;
        public int o;
        public /* synthetic */ Object p;
        public final /* synthetic */ SeparatorState<R, T> q;
        public int r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(SeparatorState<R, T> separatorState, x90<? super b> x90Var) {
            super(x90Var);
            this.q = separatorState;
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) {
            this.p = obj;
            this.r |= Integer.MIN_VALUE;
            return this.q.b(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SeparatorState(TerminalSeparatorType terminalSeparatorType, o41<? super T, ? super T, ? super x90<? super R>, ? extends Object> o41Var) {
        kb.f(terminalSeparatorType, "terminalSeparatorType");
        this.a = terminalSeparatorType;
        this.b = o41Var;
        this.c = new ArrayList();
        this.f = new MutableLoadStateCollection();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r5v0, types: [androidx.paging.SeparatorState, androidx.paging.SeparatorState<R, T extends R>] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v25, types: [androidx.paging.SeparatorState] */
    /* JADX WARN: Type inference failed for: r6v30 */
    /* JADX WARN: Type inference failed for: r6v36 */
    /* JADX WARN: Type inference failed for: r6v37 */
    /* JADX WARN: Type inference failed for: r6v38 */
    /* JADX WARN: Type inference failed for: r6v39 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(androidx.paging.PageEvent<T> r6, defpackage.x90<? super androidx.paging.PageEvent<R>> r7) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 438
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.SeparatorState.a(androidx.paging.PageEvent, x90):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:174:0x046b, B:172:0x0463], limit reached: 316 */
    /* JADX WARN: Path cross not found for [B:204:0x0574, B:202:0x056c], limit reached: 316 */
    /* JADX WARN: Path cross not found for [B:46:0x0224, B:34:0x0209], limit reached: 316 */
    /* JADX WARN: Path cross not found for [B:70:0x027e, B:58:0x0263], limit reached: 316 */
    /* JADX WARN: Path cross not found for [B:76:0x028e, B:82:0x02aa], limit reached: 316 */
    /* JADX WARN: Path cross not found for [B:85:0x02af, B:90:0x02bc], limit reached: 316 */
    /* JADX WARN: Removed duplicated region for block: B:130:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0482  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x04d2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x04d3  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x04e1  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x04ed  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x05bf A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:211:0x05c0  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x05e4  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x05f3  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0657  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x065c  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0667  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0685  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x06cb  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x06f5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:252:0x06f6  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0708  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x070a  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x070f  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0778  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x077a  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0782  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x078b  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x07ae  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x07ee A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:280:0x07ef  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x07f5  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x07fd  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0800  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0808  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0810  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0818  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x086c  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0875  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x087e  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x089a  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x08a0  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x08d2  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02bf  */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:185:0x04d3 -> B:186:0x04dc). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:252:0x06f6 -> B:16:0x00b8). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:280:0x07ef -> B:281:0x07f0). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(androidx.paging.PageEvent.Insert<T> r31, defpackage.x90<? super androidx.paging.PageEvent.Insert<R>> r32) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2298
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.SeparatorState.b(androidx.paging.PageEvent$Insert, x90):java.lang.Object");
    }

    public final <T> TransformablePage<T> c(TransformablePage<T> transformablePage) {
        Integer num;
        int[] originalPageOffsets = transformablePage.getOriginalPageOffsets();
        List listM = fm1.m(j50.v(transformablePage.getData()), j50.z(transformablePage.getData()));
        int hintOriginalPageOffset = transformablePage.getHintOriginalPageOffset();
        Integer[] numArr = new Integer[2];
        List<Integer> hintOriginalIndices = transformablePage.getHintOriginalIndices();
        numArr[0] = Integer.valueOf((hintOriginalIndices == null || (num = (Integer) j50.v(hintOriginalIndices)) == null) ? 0 : num.intValue());
        List<Integer> hintOriginalIndices2 = transformablePage.getHintOriginalIndices();
        Integer num2 = hintOriginalIndices2 == null ? null : (Integer) j50.z(hintOriginalIndices2);
        numArr[1] = Integer.valueOf(num2 == null ? fm1.j(transformablePage.getData()) : num2.intValue());
        return new TransformablePage<>(originalPageOffsets, listM, hintOriginalPageOffset, fm1.m(numArr));
    }
}
