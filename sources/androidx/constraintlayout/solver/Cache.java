package androidx.constraintlayout.solver;

/* JADX INFO: loaded from: classes.dex */
public class Cache {
    public Pools$Pool<ArrayRow> optimizedArrayRowPool = new a();
    public Pools$Pool<ArrayRow> arrayRowPool = new a();
    public Pools$Pool<SolverVariable> solverVariablePool = new a();
    public SolverVariable[] mIndexedVariables = new SolverVariable[32];
}
