package androidx.recyclerview.widget;

import androidx.core.util.Pools;
import androidx.recyclerview.widget.OpReorderer;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class AdapterHelper implements OpReorderer.Callback {
    public final Callback d;
    public Pools.Pool<a> a = new Pools.SimplePool(30);
    public final ArrayList<a> b = new ArrayList<>();
    public final ArrayList<a> c = new ArrayList<>();
    public int f = 0;
    public final OpReorderer e = new OpReorderer(this);

    public interface Callback {
        RecyclerView.ViewHolder findViewHolder(int i);

        void markViewHoldersUpdated(int i, int i2, Object obj);

        void offsetPositionsForAdd(int i, int i2);

        void offsetPositionsForMove(int i, int i2);

        void offsetPositionsForRemovingInvisible(int i, int i2);

        void offsetPositionsForRemovingLaidOutOrNewView(int i, int i2);

        void onDispatchFirstPass(a aVar);

        void onDispatchSecondPass(a aVar);
    }

    public static final class a {
        public int a;
        public int b;
        public Object c;
        public int d;

        public a(int i, int i2, int i3, Object obj) {
            this.a = i;
            this.b = i2;
            this.d = i3;
            this.c = obj;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            int i = this.a;
            if (i != aVar.a) {
                return false;
            }
            if (i == 8 && Math.abs(this.d - this.b) == 1 && this.d == aVar.b && this.b == aVar.d) {
                return true;
            }
            if (this.d != aVar.d || this.b != aVar.b) {
                return false;
            }
            Object obj2 = this.c;
            if (obj2 != null) {
                if (!obj2.equals(aVar.c)) {
                    return false;
                }
            } else if (aVar.c != null) {
                return false;
            }
            return true;
        }

        public final int hashCode() {
            return (((this.a * 31) + this.b) * 31) + this.d;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append("[");
            int i = this.a;
            sb.append(i != 1 ? i != 2 ? i != 4 ? i != 8 ? "??" : "mv" : "up" : "rm" : ProductAction.ACTION_ADD);
            sb.append(",s:");
            sb.append(this.b);
            sb.append("c:");
            sb.append(this.d);
            sb.append(",p:");
            sb.append(this.c);
            sb.append("]");
            return sb.toString();
        }
    }

    public AdapterHelper(Callback callback) {
        this.d = callback;
    }

    public final boolean a(int i) {
        int size = this.c.size();
        for (int i2 = 0; i2 < size; i2++) {
            a aVar = this.c.get(i2);
            int i3 = aVar.a;
            if (i3 == 8) {
                if (f(aVar.d, i2 + 1) == i) {
                    return true;
                }
            } else if (i3 == 1) {
                int i4 = aVar.b;
                int i5 = aVar.d + i4;
                while (i4 < i5) {
                    if (f(i4, i2 + 1) == i) {
                        return true;
                    }
                    i4++;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    public final void b() {
        int size = this.c.size();
        for (int i = 0; i < size; i++) {
            this.d.onDispatchSecondPass(this.c.get(i));
        }
        j(this.c);
        this.f = 0;
    }

    public final void c() {
        b();
        int size = this.b.size();
        for (int i = 0; i < size; i++) {
            a aVar = this.b.get(i);
            int i2 = aVar.a;
            if (i2 == 1) {
                this.d.onDispatchSecondPass(aVar);
                this.d.offsetPositionsForAdd(aVar.b, aVar.d);
            } else if (i2 == 2) {
                this.d.onDispatchSecondPass(aVar);
                this.d.offsetPositionsForRemovingInvisible(aVar.b, aVar.d);
            } else if (i2 == 4) {
                this.d.onDispatchSecondPass(aVar);
                this.d.markViewHoldersUpdated(aVar.b, aVar.d, aVar.c);
            } else if (i2 == 8) {
                this.d.onDispatchSecondPass(aVar);
                this.d.offsetPositionsForMove(aVar.b, aVar.d);
            }
        }
        j(this.b);
        this.f = 0;
    }

    public final void d(a aVar) {
        int i;
        int i2 = aVar.a;
        if (i2 == 1 || i2 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int iK = k(aVar.b, i2);
        int i3 = aVar.b;
        int i4 = aVar.a;
        if (i4 == 2) {
            i = 0;
        } else {
            if (i4 != 4) {
                throw new IllegalArgumentException("op should be remove or update." + aVar);
            }
            i = 1;
        }
        int i5 = 1;
        for (int i6 = 1; i6 < aVar.d; i6++) {
            int iK2 = k((i * i6) + aVar.b, aVar.a);
            int i7 = aVar.a;
            if (i7 == 2 ? iK2 == iK : i7 == 4 && iK2 == iK + 1) {
                i5++;
            } else {
                a aVarObtainUpdateOp = obtainUpdateOp(i7, iK, i5, aVar.c);
                e(aVarObtainUpdateOp, i3);
                aVarObtainUpdateOp.c = null;
                this.a.release(aVarObtainUpdateOp);
                if (aVar.a == 4) {
                    i3 += i5;
                }
                iK = iK2;
                i5 = 1;
            }
        }
        Object obj = aVar.c;
        aVar.c = null;
        this.a.release(aVar);
        if (i5 > 0) {
            a aVarObtainUpdateOp2 = obtainUpdateOp(aVar.a, iK, i5, obj);
            e(aVarObtainUpdateOp2, i3);
            aVarObtainUpdateOp2.c = null;
            this.a.release(aVarObtainUpdateOp2);
        }
    }

    public final void e(a aVar, int i) {
        this.d.onDispatchFirstPass(aVar);
        int i2 = aVar.a;
        if (i2 == 2) {
            this.d.offsetPositionsForRemovingInvisible(i, aVar.d);
        } else {
            if (i2 != 4) {
                throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
            }
            this.d.markViewHoldersUpdated(i, aVar.d, aVar.c);
        }
    }

    public final int f(int i, int i2) {
        int size = this.c.size();
        while (i2 < size) {
            a aVar = this.c.get(i2);
            int i3 = aVar.a;
            if (i3 == 8) {
                int i4 = aVar.b;
                if (i4 == i) {
                    i = aVar.d;
                } else {
                    if (i4 < i) {
                        i--;
                    }
                    if (aVar.d <= i) {
                        i++;
                    }
                }
            } else {
                int i5 = aVar.b;
                if (i5 > i) {
                    continue;
                } else if (i3 == 2) {
                    int i6 = aVar.d;
                    if (i < i5 + i6) {
                        return -1;
                    }
                    i -= i6;
                } else if (i3 == 1) {
                    i += aVar.d;
                }
            }
            i2++;
        }
        return i;
    }

    public final boolean g() {
        return this.b.size() > 0;
    }

    public final void h(a aVar) {
        this.c.add(aVar);
        int i = aVar.a;
        if (i == 1) {
            this.d.offsetPositionsForAdd(aVar.b, aVar.d);
            return;
        }
        if (i == 2) {
            this.d.offsetPositionsForRemovingLaidOutOrNewView(aVar.b, aVar.d);
            return;
        }
        if (i == 4) {
            this.d.markViewHoldersUpdated(aVar.b, aVar.d, aVar.c);
        } else {
            if (i == 8) {
                this.d.offsetPositionsForMove(aVar.b, aVar.d);
                return;
            }
            throw new IllegalArgumentException("Unknown update op type for " + aVar);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:180:0x009d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x011b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:184:0x010e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:186:0x00cc A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0009 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void i() {
        /*
            Method dump skipped, instruction units count: 664
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.AdapterHelper.i():void");
    }

    public final void j(List<a> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            recycleUpdateOp(list.get(i));
        }
        list.clear();
    }

    public final int k(int i, int i2) {
        int i3;
        int i4;
        for (int size = this.c.size() - 1; size >= 0; size--) {
            a aVar = this.c.get(size);
            int i5 = aVar.a;
            if (i5 == 8) {
                int i6 = aVar.b;
                int i7 = aVar.d;
                if (i6 < i7) {
                    i4 = i6;
                    i3 = i7;
                } else {
                    i3 = i6;
                    i4 = i7;
                }
                if (i < i4 || i > i3) {
                    if (i < i6) {
                        if (i2 == 1) {
                            aVar.b = i6 + 1;
                            aVar.d = i7 + 1;
                        } else if (i2 == 2) {
                            aVar.b = i6 - 1;
                            aVar.d = i7 - 1;
                        }
                    }
                } else if (i4 == i6) {
                    if (i2 == 1) {
                        aVar.d = i7 + 1;
                    } else if (i2 == 2) {
                        aVar.d = i7 - 1;
                    }
                    i++;
                } else {
                    if (i2 == 1) {
                        aVar.b = i6 + 1;
                    } else if (i2 == 2) {
                        aVar.b = i6 - 1;
                    }
                    i--;
                }
            } else {
                int i8 = aVar.b;
                if (i8 <= i) {
                    if (i5 == 1) {
                        i -= aVar.d;
                    } else if (i5 == 2) {
                        i += aVar.d;
                    }
                } else if (i2 == 1) {
                    aVar.b = i8 + 1;
                } else if (i2 == 2) {
                    aVar.b = i8 - 1;
                }
            }
        }
        for (int size2 = this.c.size() - 1; size2 >= 0; size2--) {
            a aVar2 = this.c.get(size2);
            if (aVar2.a == 8) {
                int i9 = aVar2.d;
                if (i9 == aVar2.b || i9 < 0) {
                    this.c.remove(size2);
                    aVar2.c = null;
                    this.a.release(aVar2);
                }
            } else if (aVar2.d <= 0) {
                this.c.remove(size2);
                aVar2.c = null;
                this.a.release(aVar2);
            }
        }
        return i;
    }

    @Override // androidx.recyclerview.widget.OpReorderer.Callback
    public final a obtainUpdateOp(int i, int i2, int i3, Object obj) {
        a aVarAcquire = this.a.acquire();
        if (aVarAcquire == null) {
            return new a(i, i2, i3, obj);
        }
        aVarAcquire.a = i;
        aVarAcquire.b = i2;
        aVarAcquire.d = i3;
        aVarAcquire.c = obj;
        return aVarAcquire;
    }

    @Override // androidx.recyclerview.widget.OpReorderer.Callback
    public final void recycleUpdateOp(a aVar) {
        aVar.c = null;
        this.a.release(aVar);
    }
}
