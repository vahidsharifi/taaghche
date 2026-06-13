package androidx.renderscript;

import android.os.Build;
import android.util.Pair;
import androidx.renderscript.Allocation;
import androidx.renderscript.Script;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class ScriptGroup extends BaseObj {
    private static final int MIN_API_VERSION = 23;
    private static final String TAG = "ScriptGroup";
    private List<Closure> mClosures;
    public b[] mInputs;
    private List<Input> mInputs2;
    private String mName;
    private ArrayList<c> mNodes;
    public b[] mOutputs;
    private Future[] mOutputs2;
    private boolean mUseIncSupp;

    public static final class Binding {
        private final Script.FieldID mField;
        private final Object mValue;

        public Binding(Script.FieldID fieldID, Object obj) {
            this.mField = fieldID;
            this.mValue = obj;
        }

        public Script.FieldID getField() {
            return this.mField;
        }

        public Object getValue() {
            return this.mValue;
        }
    }

    public static final class Builder2 {
        private static final String TAG = "ScriptGroup.Builder2";
        public List<Closure> mClosures = new ArrayList();
        public List<Input> mInputs = new ArrayList();
        public RenderScript mRS;

        public Builder2(RenderScript renderScript) {
            this.mRS = renderScript;
        }

        private Closure addInvokeInternal(Script.InvokeID invokeID, Object[] objArr, Map<Script.FieldID, Object> map) {
            Closure closure = new Closure(this.mRS, invokeID, objArr, map);
            this.mClosures.add(closure);
            return closure;
        }

        private Closure addKernelInternal(Script.KernelID kernelID, Type type, Object[] objArr, Map<Script.FieldID, Object> map) {
            Closure closure = new Closure(this.mRS, kernelID, type, objArr, map);
            this.mClosures.add(closure);
            return closure;
        }

        private boolean seperateArgsAndBindings(Object[] objArr, ArrayList<Object> arrayList, Map<Script.FieldID, Object> map) {
            int i = 0;
            while (i < objArr.length && !(objArr[i] instanceof Binding)) {
                arrayList.add(objArr[i]);
                i++;
            }
            while (i < objArr.length) {
                if (!(objArr[i] instanceof Binding)) {
                    return false;
                }
                Binding binding = (Binding) objArr[i];
                map.put(binding.getField(), binding.getValue());
                i++;
            }
            return true;
        }

        public Input addInput() {
            Input input = new Input();
            this.mInputs.add(input);
            return input;
        }

        public Closure addInvoke(Script.InvokeID invokeID, Object... objArr) {
            ArrayList<Object> arrayList = new ArrayList<>();
            HashMap map = new HashMap();
            if (seperateArgsAndBindings(objArr, arrayList, map)) {
                return addInvokeInternal(invokeID, arrayList.toArray(), map);
            }
            return null;
        }

        public Closure addKernel(Script.KernelID kernelID, Type type, Object... objArr) {
            ArrayList<Object> arrayList = new ArrayList<>();
            HashMap map = new HashMap();
            if (seperateArgsAndBindings(objArr, arrayList, map)) {
                return addKernelInternal(kernelID, type, arrayList.toArray(), map);
            }
            return null;
        }

        public ScriptGroup create(String str, Future... futureArr) {
            if (str == null || str.isEmpty() || str.length() > 100 || !str.equals(str.replaceAll("[^a-zA-Z0-9-]", "_"))) {
                throw new RSIllegalArgumentException("invalid script group name");
            }
            return new ScriptGroup(this.mRS, str, this.mClosures, this.mInputs, futureArr);
        }
    }

    public static final class Closure extends BaseObj {
        private static final String TAG = "Closure";
        private Object[] mArgs;
        private Map<Script.FieldID, Object> mBindings;
        private FieldPacker mFP;
        private Map<Script.FieldID, Future> mGlobalFuture;
        private Future mReturnFuture;
        private Allocation mReturnValue;

        public static final class a {
            public long a;
            public int b;

            public a(RenderScript renderScript, Object obj) {
                if (obj instanceof Allocation) {
                    this.a = ((Allocation) obj).getID(renderScript);
                    this.b = -1;
                    return;
                }
                if (obj instanceof Boolean) {
                    this.a = ((Boolean) obj).booleanValue() ? 1L : 0L;
                    this.b = 4;
                    return;
                }
                if (obj instanceof Integer) {
                    this.a = ((Integer) obj).longValue();
                    this.b = 4;
                    return;
                }
                if (obj instanceof Long) {
                    this.a = ((Long) obj).longValue();
                    this.b = 8;
                } else if (obj instanceof Float) {
                    this.a = Float.floatToRawIntBits(((Float) obj).floatValue());
                    this.b = 4;
                } else if (obj instanceof Double) {
                    this.a = Double.doubleToRawLongBits(((Double) obj).doubleValue());
                    this.b = 8;
                }
            }
        }

        public Closure(long j, RenderScript renderScript) {
            super(j, renderScript);
        }

        private void retrieveValueAndDependenceInfo(RenderScript renderScript, int i, Script.FieldID fieldID, Object obj, long[] jArr, int[] iArr, long[] jArr2, long[] jArr3) {
            if (obj instanceof Future) {
                Future future = (Future) obj;
                Object value = future.getValue();
                jArr2[i] = future.getClosure().getID(renderScript);
                Script.FieldID fieldID2 = future.getFieldID();
                jArr3[i] = fieldID2 != null ? fieldID2.getID(renderScript) : 0L;
                obj = value;
            } else {
                jArr2[i] = 0;
                jArr3[i] = 0;
            }
            if (!(obj instanceof Input)) {
                a aVar = new a(renderScript, obj);
                jArr[i] = aVar.a;
                iArr[i] = aVar.b;
            } else {
                Input input = (Input) obj;
                if (i < this.mArgs.length) {
                    input.addReference(this, i);
                } else {
                    input.addReference(this, fieldID);
                }
                jArr[i] = 0;
                iArr[i] = 0;
            }
        }

        public Future getGlobal(Script.FieldID fieldID) {
            Future future = this.mGlobalFuture.get(fieldID);
            if (future != null) {
                return future;
            }
            Object value = this.mBindings.get(fieldID);
            if (value instanceof Future) {
                value = ((Future) value).getValue();
            }
            Future future2 = new Future(this, fieldID, value);
            this.mGlobalFuture.put(fieldID, future2);
            return future2;
        }

        public Future getReturn() {
            if (this.mReturnFuture == null) {
                this.mReturnFuture = new Future(this, null, this.mReturnValue);
            }
            return this.mReturnFuture;
        }

        public void setArg(int i, Object obj) {
            if (obj instanceof Future) {
                obj = ((Future) obj).getValue();
            }
            this.mArgs[i] = obj;
            a aVar = new a(this.mRS, obj);
            RenderScript renderScript = this.mRS;
            renderScript.nClosureSetArg(getID(renderScript), i, aVar.a, aVar.b);
        }

        public void setGlobal(Script.FieldID fieldID, Object obj) {
            if (obj instanceof Future) {
                obj = ((Future) obj).getValue();
            }
            this.mBindings.put(fieldID, obj);
            a aVar = new a(this.mRS, obj);
            RenderScript renderScript = this.mRS;
            renderScript.nClosureSetGlobal(getID(renderScript), fieldID.getID(this.mRS), aVar.a, aVar.b);
        }

        public Closure(RenderScript renderScript, Script.KernelID kernelID, Type type, Object[] objArr, Map<Script.FieldID, Object> map) {
            super(0L, renderScript);
            if (Build.VERSION.SDK_INT < 23 && renderScript.isUseNative()) {
                throw new RSRuntimeException("ScriptGroup2 not supported in this API level");
            }
            this.mArgs = objArr;
            this.mReturnValue = Allocation.createTyped(renderScript, type);
            this.mBindings = map;
            this.mGlobalFuture = new HashMap();
            int size = map.size() + objArr.length;
            long[] jArr = new long[size];
            long[] jArr2 = new long[size];
            int[] iArr = new int[size];
            long[] jArr3 = new long[size];
            long[] jArr4 = new long[size];
            int i = 0;
            while (i < objArr.length) {
                jArr[i] = 0;
                long[] jArr5 = jArr4;
                long[] jArr6 = jArr3;
                retrieveValueAndDependenceInfo(renderScript, i, null, objArr[i], jArr2, iArr, jArr6, jArr5);
                i++;
                jArr2 = jArr2;
                jArr3 = jArr6;
                jArr4 = jArr5;
                iArr = iArr;
            }
            int i2 = i;
            long[] jArr7 = jArr4;
            long[] jArr8 = jArr3;
            int[] iArr2 = iArr;
            long[] jArr9 = jArr2;
            for (Map.Entry<Script.FieldID, Object> entry : map.entrySet()) {
                Object value = entry.getValue();
                Script.FieldID key = entry.getKey();
                jArr[i2] = key.getID(renderScript);
                retrieveValueAndDependenceInfo(renderScript, i2, key, value, jArr9, iArr2, jArr8, jArr7);
                i2++;
            }
            setID(renderScript.nClosureCreate(kernelID.getID(renderScript), this.mReturnValue.getID(renderScript), jArr, jArr9, iArr2, jArr8, jArr7));
        }

        public Closure(RenderScript renderScript, Script.InvokeID invokeID, Object[] objArr, Map<Script.FieldID, Object> map) {
            super(0L, renderScript);
            if (Build.VERSION.SDK_INT < 23 && renderScript.isUseNative()) {
                throw new RSRuntimeException("ScriptGroup2 not supported in this API level");
            }
            this.mFP = FieldPacker.createFromArray(objArr);
            this.mArgs = objArr;
            this.mBindings = map;
            this.mGlobalFuture = new HashMap();
            int size = map.size();
            long[] jArr = new long[size];
            long[] jArr2 = new long[size];
            int[] iArr = new int[size];
            long[] jArr3 = new long[size];
            long[] jArr4 = new long[size];
            int i = 0;
            for (Map.Entry<Script.FieldID, Object> entry : map.entrySet()) {
                Object value = entry.getValue();
                Script.FieldID key = entry.getKey();
                jArr[i] = key.getID(renderScript);
                retrieveValueAndDependenceInfo(renderScript, i, key, value, jArr2, iArr, jArr3, jArr4);
                i++;
            }
            setID(renderScript.nInvokeClosureCreate(invokeID.getID(renderScript), this.mFP.getData(), jArr, jArr2, iArr));
        }
    }

    public static final class Future {
        public Closure mClosure;
        public Script.FieldID mFieldID;
        public Object mValue;

        public Future(Closure closure, Script.FieldID fieldID, Object obj) {
            this.mClosure = closure;
            this.mFieldID = fieldID;
            this.mValue = obj;
        }

        public Closure getClosure() {
            return this.mClosure;
        }

        public Script.FieldID getFieldID() {
            return this.mFieldID;
        }

        public Object getValue() {
            return this.mValue;
        }
    }

    public static final class Input {
        public Object mValue;
        public List<Pair<Closure, Script.FieldID>> mFieldID = new ArrayList();
        public List<Pair<Closure, Integer>> mArgIndex = new ArrayList();

        public void addReference(Closure closure, int i) {
            this.mArgIndex.add(Pair.create(closure, Integer.valueOf(i)));
        }

        public Object get() {
            return this.mValue;
        }

        public void set(Object obj) {
            this.mValue = obj;
            for (Pair<Closure, Integer> pair : this.mArgIndex) {
                ((Closure) pair.first).setArg(((Integer) pair.second).intValue(), obj);
            }
            for (Pair<Closure, Script.FieldID> pair2 : this.mFieldID) {
                ((Closure) pair2.first).setGlobal((Script.FieldID) pair2.second, obj);
            }
        }

        public void addReference(Closure closure, Script.FieldID fieldID) {
            this.mFieldID.add(Pair.create(closure, fieldID));
        }
    }

    public static class b {
        public Script.KernelID a;
        public Allocation b;

        public b(Script.KernelID kernelID) {
            this.a = kernelID;
        }
    }

    public static class c {
        public Script a;
        public ArrayList<Script.KernelID> b = new ArrayList<>();
        public ArrayList<a> c = new ArrayList<>();
        public ArrayList<a> d = new ArrayList<>();
        public int e;
        public boolean f;
        public int g;

        public c(Script script) {
            this.a = script;
        }
    }

    public ScriptGroup(long j, RenderScript renderScript) {
        super(j, renderScript);
        this.mUseIncSupp = false;
        this.mNodes = new ArrayList<>();
    }

    public Object[] execute(Object... objArr) {
        if (objArr.length < this.mInputs2.size()) {
            this.mInputs2.size();
            return null;
        }
        if (objArr.length > this.mInputs2.size()) {
            this.mInputs2.size();
        }
        int i = 0;
        for (int i2 = 0; i2 < this.mInputs2.size(); i2++) {
            Object obj = objArr[i2];
            if ((obj instanceof Future) || (obj instanceof Input)) {
                return null;
            }
            this.mInputs2.get(i2).set(obj);
        }
        RenderScript renderScript = this.mRS;
        renderScript.nScriptGroup2Execute(getID(renderScript));
        Future[] futureArr = this.mOutputs2;
        Object[] objArr2 = new Object[futureArr.length];
        int length = futureArr.length;
        int i3 = 0;
        while (i < length) {
            Object value = futureArr[i].getValue();
            if (value instanceof Input) {
                value = ((Input) value).get();
            }
            objArr2[i3] = value;
            i++;
            i3++;
        }
        return objArr2;
    }

    @Deprecated
    public void setInput(Script.KernelID kernelID, Allocation allocation) {
        int i = 0;
        while (true) {
            b[] bVarArr = this.mInputs;
            if (i >= bVarArr.length) {
                throw new RSIllegalArgumentException("Script not found");
            }
            if (bVarArr[i].a == kernelID) {
                bVarArr[i].b = allocation;
                if (this.mUseIncSupp) {
                    return;
                }
                RenderScript renderScript = this.mRS;
                renderScript.nScriptGroupSetInput(getID(renderScript), kernelID.getID(this.mRS), this.mRS.safeID(allocation));
                return;
            }
            i++;
        }
    }

    @Deprecated
    public void setOutput(Script.KernelID kernelID, Allocation allocation) {
        int i = 0;
        while (true) {
            b[] bVarArr = this.mOutputs;
            if (i >= bVarArr.length) {
                throw new RSIllegalArgumentException("Script not found");
            }
            if (bVarArr[i].a == kernelID) {
                bVarArr[i].b = allocation;
                if (this.mUseIncSupp) {
                    return;
                }
                RenderScript renderScript = this.mRS;
                renderScript.nScriptGroupSetOutput(getID(renderScript), kernelID.getID(this.mRS), this.mRS.safeID(allocation));
                return;
            }
            i++;
        }
    }

    @Deprecated
    public static final class Builder {
        private int mKernelCount;
        private RenderScript mRS;
        private ArrayList<c> mNodes = new ArrayList<>();
        private ArrayList<a> mLines = new ArrayList<>();
        private boolean mUseIncSupp = false;

        public class a implements Comparator<c> {
            @Override // java.util.Comparator
            public final int compare(c cVar, c cVar2) {
                return cVar.g - cVar2.g;
            }
        }

        public Builder(RenderScript renderScript) {
            this.mRS = renderScript;
        }

        private boolean calcOrder() {
            boolean zCalcOrderRecurse = true;
            for (c cVar : this.mNodes) {
                if (cVar.c.size() == 0) {
                    Iterator<c> it = this.mNodes.iterator();
                    while (it.hasNext()) {
                        it.next().f = false;
                    }
                    zCalcOrderRecurse &= calcOrderRecurse(cVar, 1);
                }
            }
            Collections.sort(this.mNodes, new a());
            return zCalcOrderRecurse;
        }

        private boolean calcOrderRecurse(c cVar, int i) {
            cVar.f = true;
            if (cVar.g < i) {
                cVar.g = i;
            }
            boolean zCalcOrderRecurse = true;
            for (a aVar : cVar.d) {
                Script.FieldID fieldID = aVar.a;
                c cVarFindNode = fieldID != null ? findNode(fieldID.mScript) : findNode(aVar.b.mScript);
                if (cVarFindNode.f) {
                    return false;
                }
                zCalcOrderRecurse &= calcOrderRecurse(cVarFindNode, cVar.g + 1);
            }
            return zCalcOrderRecurse;
        }

        private c findNode(Script script) {
            for (int i = 0; i < this.mNodes.size(); i++) {
                if (script == this.mNodes.get(i).a) {
                    return this.mNodes.get(i);
                }
            }
            return null;
        }

        private void mergeDAGs(int i, int i2) {
            for (int i3 = 0; i3 < this.mNodes.size(); i3++) {
                if (this.mNodes.get(i3).e == i2) {
                    this.mNodes.get(i3).e = i;
                }
            }
        }

        private void validateCycle(c cVar, c cVar2) {
            for (int i = 0; i < cVar.d.size(); i++) {
                a aVar = cVar.d.get(i);
                Script.KernelID kernelID = aVar.b;
                if (kernelID != null) {
                    c cVarFindNode = findNode(kernelID.mScript);
                    if (cVarFindNode.equals(cVar2)) {
                        throw new RSInvalidStateException("Loops in group not allowed.");
                    }
                    validateCycle(cVarFindNode, cVar2);
                }
                Script.FieldID fieldID = aVar.a;
                if (fieldID != null) {
                    c cVarFindNode2 = findNode(fieldID.mScript);
                    if (cVarFindNode2.equals(cVar2)) {
                        throw new RSInvalidStateException("Loops in group not allowed.");
                    }
                    validateCycle(cVarFindNode2, cVar2);
                }
            }
        }

        private void validateDAG() {
            for (int i = 0; i < this.mNodes.size(); i++) {
                c cVar = this.mNodes.get(i);
                if (cVar.c.size() == 0) {
                    if (cVar.d.size() == 0 && this.mNodes.size() > 1) {
                        throw new RSInvalidStateException("Groups cannot contain unconnected scripts");
                    }
                    validateDAGRecurse(cVar, i + 1);
                }
            }
            int i2 = this.mNodes.get(0).e;
            for (int i3 = 0; i3 < this.mNodes.size(); i3++) {
                if (this.mNodes.get(i3).e != i2) {
                    throw new RSInvalidStateException("Multiple DAGs in group not allowed.");
                }
            }
        }

        private void validateDAGRecurse(c cVar, int i) {
            int i2 = cVar.e;
            if (i2 != 0 && i2 != i) {
                mergeDAGs(i2, i);
                return;
            }
            cVar.e = i;
            for (int i3 = 0; i3 < cVar.d.size(); i3++) {
                a aVar = cVar.d.get(i3);
                Script.KernelID kernelID = aVar.b;
                if (kernelID != null) {
                    validateDAGRecurse(findNode(kernelID.mScript), i);
                }
                Script.FieldID fieldID = aVar.a;
                if (fieldID != null) {
                    validateDAGRecurse(findNode(fieldID.mScript), i);
                }
            }
        }

        public Builder addConnection(Type type, Script.KernelID kernelID, Script.FieldID fieldID) {
            c cVarFindNode = findNode(kernelID);
            if (cVarFindNode == null) {
                throw new RSInvalidStateException("From script not found.");
            }
            c cVarFindNode2 = findNode(fieldID.mScript);
            if (cVarFindNode2 == null) {
                throw new RSInvalidStateException("To script not found.");
            }
            a aVar = new a(type, kernelID, fieldID);
            this.mLines.add(new a(type, kernelID, fieldID));
            cVarFindNode.d.add(aVar);
            cVarFindNode2.c.add(aVar);
            validateCycle(cVarFindNode, cVarFindNode);
            return this;
        }

        public Builder addKernel(Script.KernelID kernelID) {
            if (this.mLines.size() != 0) {
                throw new RSInvalidStateException("Kernels may not be added once connections exist.");
            }
            if (kernelID.mScript.isIncSupp()) {
                this.mUseIncSupp = true;
            }
            if (findNode(kernelID) != null) {
                return this;
            }
            this.mKernelCount++;
            c cVarFindNode = findNode(kernelID.mScript);
            if (cVarFindNode == null) {
                cVarFindNode = new c(kernelID.mScript);
                this.mNodes.add(cVarFindNode);
            }
            cVarFindNode.b.add(kernelID);
            return this;
        }

        public ScriptGroup create() {
            if (this.mNodes.size() == 0) {
                throw new RSInvalidStateException("Empty script groups are not allowed");
            }
            for (int i = 0; i < this.mNodes.size(); i++) {
                this.mNodes.get(i).e = 0;
            }
            validateDAG();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            long[] jArr = new long[this.mKernelCount];
            int i2 = 0;
            for (int i3 = 0; i3 < this.mNodes.size(); i3++) {
                c cVar = this.mNodes.get(i3);
                int i4 = 0;
                while (i4 < cVar.b.size()) {
                    Script.KernelID kernelID = cVar.b.get(i4);
                    int i5 = i2 + 1;
                    jArr[i2] = kernelID.getID(this.mRS);
                    boolean z = false;
                    for (int i6 = 0; i6 < cVar.c.size(); i6++) {
                        if (cVar.c.get(i6).b == kernelID) {
                            z = true;
                        }
                    }
                    boolean z2 = false;
                    for (int i7 = 0; i7 < cVar.d.size(); i7++) {
                        if (cVar.d.get(i7).c == kernelID) {
                            z2 = true;
                        }
                    }
                    if (!z) {
                        arrayList.add(new b(kernelID));
                    }
                    if (!z2) {
                        arrayList2.add(new b(kernelID));
                    }
                    i4++;
                    i2 = i5;
                }
            }
            if (i2 != this.mKernelCount) {
                throw new RSRuntimeException("Count mismatch, should not happen.");
            }
            long j = 0;
            if (this.mUseIncSupp) {
                calcOrder();
            } else {
                long[] jArr2 = new long[this.mLines.size()];
                long[] jArr3 = new long[this.mLines.size()];
                long[] jArr4 = new long[this.mLines.size()];
                long[] jArr5 = new long[this.mLines.size()];
                for (int i8 = 0; i8 < this.mLines.size(); i8++) {
                    a aVar = this.mLines.get(i8);
                    jArr2[i8] = aVar.c.getID(this.mRS);
                    Script.KernelID kernelID2 = aVar.b;
                    if (kernelID2 != null) {
                        jArr3[i8] = kernelID2.getID(this.mRS);
                    }
                    Script.FieldID fieldID = aVar.a;
                    if (fieldID != null) {
                        jArr4[i8] = fieldID.getID(this.mRS);
                    }
                    jArr5[i8] = aVar.d.getID(this.mRS);
                }
                long jNScriptGroupCreate = this.mRS.nScriptGroupCreate(jArr, jArr2, jArr3, jArr4, jArr5);
                if (jNScriptGroupCreate == 0) {
                    throw new RSRuntimeException("Object creation error, should not happen.");
                }
                j = jNScriptGroupCreate;
            }
            ScriptGroup scriptGroup = new ScriptGroup(j, this.mRS);
            scriptGroup.mOutputs = new b[arrayList2.size()];
            for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                scriptGroup.mOutputs[i9] = (b) arrayList2.get(i9);
            }
            scriptGroup.mInputs = new b[arrayList.size()];
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                scriptGroup.mInputs[i10] = (b) arrayList.get(i10);
            }
            scriptGroup.mNodes = this.mNodes;
            scriptGroup.mUseIncSupp = this.mUseIncSupp;
            return scriptGroup;
        }

        private c findNode(Script.KernelID kernelID) {
            for (int i = 0; i < this.mNodes.size(); i++) {
                c cVar = this.mNodes.get(i);
                for (int i2 = 0; i2 < cVar.b.size(); i2++) {
                    if (kernelID == cVar.b.get(i2)) {
                        return cVar;
                    }
                }
            }
            return null;
        }

        public Builder addConnection(Type type, Script.KernelID kernelID, Script.KernelID kernelID2) {
            c cVarFindNode = findNode(kernelID);
            if (cVarFindNode != null) {
                c cVarFindNode2 = findNode(kernelID2);
                if (cVarFindNode2 != null) {
                    a aVar = new a(type, kernelID, kernelID2);
                    this.mLines.add(new a(type, kernelID, kernelID2));
                    cVarFindNode.d.add(aVar);
                    cVarFindNode2.c.add(aVar);
                    validateCycle(cVarFindNode, cVarFindNode);
                    return this;
                }
                throw new RSInvalidStateException("To script not found.");
            }
            throw new RSInvalidStateException("From script not found.");
        }
    }

    public static class a {
        public Script.FieldID a;
        public Script.KernelID b;
        public Script.KernelID c;
        public Type d;
        public Allocation e;

        public a(Type type, Script.KernelID kernelID, Script.KernelID kernelID2) {
            this.c = kernelID;
            this.b = kernelID2;
            this.d = type;
        }

        public a(Type type, Script.KernelID kernelID, Script.FieldID fieldID) {
            this.c = kernelID;
            this.a = fieldID;
            this.d = type;
        }
    }

    public ScriptGroup(RenderScript renderScript, String str, List<Closure> list, List<Input> list2, Future[] futureArr) {
        super(0L, renderScript);
        this.mUseIncSupp = false;
        this.mNodes = new ArrayList<>();
        if (Build.VERSION.SDK_INT < 23 && renderScript.isUseNative()) {
            throw new RSRuntimeException("ScriptGroup2 not supported in this API level");
        }
        this.mName = str;
        this.mClosures = list;
        this.mInputs2 = list2;
        this.mOutputs2 = futureArr;
        int size = list.size();
        long[] jArr = new long[size];
        for (int i = 0; i < size; i++) {
            jArr[i] = list.get(i).getID(renderScript);
        }
        setID(renderScript.nScriptGroup2Create(str, renderScript.getApplicationContext().getCacheDir().toString(), jArr));
    }

    @Deprecated
    public void execute() {
        if (!this.mUseIncSupp) {
            RenderScript renderScript = this.mRS;
            renderScript.nScriptGroupExecute(getID(renderScript));
            return;
        }
        for (int i = 0; i < this.mNodes.size(); i++) {
            c cVar = this.mNodes.get(i);
            for (int i2 = 0; i2 < cVar.d.size(); i2++) {
                a aVar = cVar.d.get(i2);
                if (aVar.e == null) {
                    Allocation allocationCreateTyped = Allocation.createTyped(this.mRS, aVar.d, Allocation.MipmapControl.MIPMAP_NONE, 1);
                    aVar.e = allocationCreateTyped;
                    for (int i3 = i2 + 1; i3 < cVar.d.size(); i3++) {
                        if (cVar.d.get(i3).c == aVar.c) {
                            cVar.d.get(i3).e = allocationCreateTyped;
                        }
                    }
                }
            }
        }
        for (c cVar2 : this.mNodes) {
            for (Script.KernelID kernelID : cVar2.b) {
                Allocation allocation = null;
                for (a aVar2 : cVar2.c) {
                    if (aVar2.b == kernelID) {
                        allocation = aVar2.e;
                    }
                }
                for (b bVar : this.mInputs) {
                    if (bVar.a == kernelID) {
                        allocation = bVar.b;
                    }
                }
                Allocation allocation2 = null;
                for (a aVar3 : cVar2.d) {
                    if (aVar3.c == kernelID) {
                        allocation2 = aVar3.e;
                    }
                }
                for (b bVar2 : this.mOutputs) {
                    if (bVar2.a == kernelID) {
                        allocation2 = bVar2.b;
                    }
                }
                kernelID.mScript.forEach(kernelID.mSlot, allocation, allocation2, (FieldPacker) null);
            }
        }
    }
}
