package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.os.CancellationSignal;
import androidx.core.view.ViewCompat;
import androidx.fragment.R;
import defpackage.ad0;
import defpackage.l2;
import defpackage.v1;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class p {
    public final ViewGroup a;
    public final ArrayList<d> b = new ArrayList<>();
    public final ArrayList<d> c = new ArrayList<>();
    public boolean d = false;
    public boolean e = false;

    public class a implements Runnable {
        public final /* synthetic */ c a;

        public a(c cVar) {
            this.a = cVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (p.this.b.contains(this.a)) {
                c cVar = this.a;
                cVar.a.a(cVar.c.mView);
            }
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ c a;

        public b(c cVar) {
            this.a = cVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            p.this.b.remove(this.a);
            p.this.c.remove(this.a);
        }
    }

    public static class c extends d {

        @NonNull
        public final n h;

        public c(@NonNull d.c cVar, @NonNull d.b bVar, @NonNull n nVar, @NonNull CancellationSignal cancellationSignal) {
            super(cVar, bVar, nVar.c, cancellationSignal);
            this.h = nVar;
        }

        @Override // androidx.fragment.app.p.d
        public final void c() {
            super.c();
            this.h.j();
        }

        @Override // androidx.fragment.app.p.d
        public final void e() {
            d.b bVar = this.b;
            if (bVar != d.b.ADDING) {
                if (bVar == d.b.REMOVING) {
                    Fragment fragment = this.h.c;
                    View viewRequireView = fragment.requireView();
                    if (FragmentManager.isLoggingEnabled(2)) {
                        l2.c(viewRequireView.findFocus());
                        viewRequireView.toString();
                        fragment.toString();
                    }
                    viewRequireView.clearFocus();
                    return;
                }
                return;
            }
            Fragment fragment2 = this.h.c;
            View viewFindFocus = fragment2.mView.findFocus();
            if (viewFindFocus != null) {
                fragment2.setFocusedView(viewFindFocus);
                if (FragmentManager.isLoggingEnabled(2)) {
                    viewFindFocus.toString();
                    fragment2.toString();
                }
            }
            View viewRequireView2 = this.c.requireView();
            if (viewRequireView2.getParent() == null) {
                this.h.a();
                viewRequireView2.setAlpha(0.0f);
            }
            if (viewRequireView2.getAlpha() == 0.0f && viewRequireView2.getVisibility() == 0) {
                viewRequireView2.setVisibility(4);
            }
            viewRequireView2.setAlpha(fragment2.getPostOnViewCreatedAlpha());
        }
    }

    public static class d {

        @NonNull
        public c a;

        @NonNull
        public b b;

        @NonNull
        public final Fragment c;

        @NonNull
        public final List<Runnable> d = new ArrayList();

        @NonNull
        public final HashSet<CancellationSignal> e = new HashSet<>();
        public boolean f = false;
        public boolean g = false;

        public class a implements CancellationSignal.OnCancelListener {
            public a() {
            }

            @Override // androidx.core.os.CancellationSignal.OnCancelListener
            public final void onCancel() {
                d.this.b();
            }
        }

        public enum b {
            NONE,
            ADDING,
            REMOVING
        }

        public enum c {
            REMOVED,
            VISIBLE,
            GONE,
            INVISIBLE;

            @NonNull
            public static c b(int i) {
                if (i == 0) {
                    return VISIBLE;
                }
                if (i == 4) {
                    return INVISIBLE;
                }
                if (i == 8) {
                    return GONE;
                }
                throw new IllegalArgumentException(ad0.d("Unknown visibility ", i));
            }

            @NonNull
            public static c c(@NonNull View view) {
                return (view.getAlpha() == 0.0f && view.getVisibility() == 0) ? INVISIBLE : b(view.getVisibility());
            }

            public final void a(@NonNull View view) {
                int iOrdinal = ordinal();
                if (iOrdinal == 0) {
                    ViewGroup viewGroup = (ViewGroup) view.getParent();
                    if (viewGroup != null) {
                        if (FragmentManager.isLoggingEnabled(2)) {
                            view.toString();
                            viewGroup.toString();
                        }
                        viewGroup.removeView(view);
                        return;
                    }
                    return;
                }
                if (iOrdinal == 1) {
                    if (FragmentManager.isLoggingEnabled(2)) {
                        l2.c(view);
                    }
                    view.setVisibility(0);
                } else if (iOrdinal == 2) {
                    if (FragmentManager.isLoggingEnabled(2)) {
                        l2.c(view);
                    }
                    view.setVisibility(8);
                } else {
                    if (iOrdinal != 3) {
                        return;
                    }
                    if (FragmentManager.isLoggingEnabled(2)) {
                        l2.c(view);
                    }
                    view.setVisibility(4);
                }
            }
        }

        public d(@NonNull c cVar, @NonNull b bVar, @NonNull Fragment fragment, @NonNull CancellationSignal cancellationSignal) {
            this.a = cVar;
            this.b = bVar;
            this.c = fragment;
            cancellationSignal.setOnCancelListener(new a());
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<java.lang.Runnable>] */
        public final void a(@NonNull Runnable runnable) {
            this.d.add(runnable);
        }

        public final void b() {
            if (this.f) {
                return;
            }
            this.f = true;
            if (this.e.isEmpty()) {
                c();
                return;
            }
            Iterator it = new ArrayList(this.e).iterator();
            while (it.hasNext()) {
                ((CancellationSignal) it.next()).cancel();
            }
        }

        /* JADX WARN: Type inference failed for: r0v4, types: [java.util.ArrayList, java.util.List<java.lang.Runnable>] */
        @CallSuper
        public void c() {
            if (this.g) {
                return;
            }
            if (FragmentManager.isLoggingEnabled(2)) {
                toString();
            }
            this.g = true;
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }

        public final void d(@NonNull c cVar, @NonNull b bVar) {
            c cVar2 = c.REMOVED;
            int iOrdinal = bVar.ordinal();
            if (iOrdinal == 0) {
                if (this.a != cVar2) {
                    if (FragmentManager.isLoggingEnabled(2)) {
                        l2.c(this.c);
                        l2.c(this.a);
                        cVar.toString();
                    }
                    this.a = cVar;
                    return;
                }
                return;
            }
            if (iOrdinal == 1) {
                if (this.a == cVar2) {
                    if (FragmentManager.isLoggingEnabled(2)) {
                        l2.c(this.c);
                        l2.c(this.b);
                    }
                    this.a = c.VISIBLE;
                    this.b = b.ADDING;
                    return;
                }
                return;
            }
            if (iOrdinal != 2) {
                return;
            }
            if (FragmentManager.isLoggingEnabled(2)) {
                l2.c(this.c);
                l2.c(this.a);
                l2.c(this.b);
            }
            this.a = cVar2;
            this.b = b.REMOVING;
        }

        public void e() {
        }

        @NonNull
        public final String toString() {
            StringBuilder sbE = v1.e("Operation ", "{");
            sbE.append(Integer.toHexString(System.identityHashCode(this)));
            sbE.append("} ");
            sbE.append("{");
            sbE.append("mFinalState = ");
            sbE.append(this.a);
            sbE.append("} ");
            sbE.append("{");
            sbE.append("mLifecycleImpact = ");
            sbE.append(this.b);
            sbE.append("} ");
            sbE.append("{");
            sbE.append("mFragment = ");
            sbE.append(this.c);
            sbE.append("}");
            return sbE.toString();
        }
    }

    public p(@NonNull ViewGroup viewGroup) {
        this.a = viewGroup;
    }

    @NonNull
    public static p f(@NonNull ViewGroup viewGroup, @NonNull FragmentManager fragmentManager) {
        return g(viewGroup, fragmentManager.getSpecialEffectsControllerFactory());
    }

    @NonNull
    public static p g(@NonNull ViewGroup viewGroup, @NonNull SpecialEffectsControllerFactory specialEffectsControllerFactory) {
        int i = R.id.special_effects_controller_view_tag;
        Object tag = viewGroup.getTag(i);
        if (tag instanceof p) {
            return (p) tag;
        }
        p pVarCreateController = specialEffectsControllerFactory.createController(viewGroup);
        viewGroup.setTag(i, pVarCreateController);
        return pVarCreateController;
    }

    public final void a(@NonNull d.c cVar, @NonNull d.b bVar, @NonNull n nVar) {
        synchronized (this.b) {
            CancellationSignal cancellationSignal = new CancellationSignal();
            d dVarD = d(nVar.c);
            if (dVarD != null) {
                dVarD.d(cVar, bVar);
                return;
            }
            c cVar2 = new c(cVar, bVar, nVar, cancellationSignal);
            this.b.add(cVar2);
            cVar2.a(new a(cVar2));
            cVar2.a(new b(cVar2));
        }
    }

    public abstract void b(@NonNull List<d> list, boolean z);

    public final void c() {
        if (this.e) {
            return;
        }
        if (!ViewCompat.isAttachedToWindow(this.a)) {
            e();
            this.d = false;
            return;
        }
        synchronized (this.b) {
            if (!this.b.isEmpty()) {
                ArrayList<d> arrayList = new ArrayList(this.c);
                this.c.clear();
                for (d dVar : arrayList) {
                    if (FragmentManager.isLoggingEnabled(2)) {
                        l2.c(dVar);
                    }
                    dVar.b();
                    if (!dVar.g) {
                        this.c.add(dVar);
                    }
                }
                i();
                ArrayList arrayList2 = new ArrayList(this.b);
                this.b.clear();
                this.c.addAll(arrayList2);
                FragmentManager.isLoggingEnabled(2);
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((d) it.next()).e();
                }
                b(arrayList2, this.d);
                this.d = false;
                FragmentManager.isLoggingEnabled(2);
            }
        }
    }

    @Nullable
    public final d d(@NonNull Fragment fragment) {
        for (d dVar : this.b) {
            if (dVar.c.equals(fragment) && !dVar.f) {
                return dVar;
            }
        }
        return null;
    }

    public final void e() {
        FragmentManager.isLoggingEnabled(2);
        boolean zIsAttachedToWindow = ViewCompat.isAttachedToWindow(this.a);
        synchronized (this.b) {
            i();
            Iterator<d> it = this.b.iterator();
            while (it.hasNext()) {
                it.next().e();
            }
            for (d dVar : new ArrayList(this.c)) {
                if (FragmentManager.isLoggingEnabled(2)) {
                    if (!zIsAttachedToWindow) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("Container ");
                        sb.append(this.a);
                        sb.append(" is not attached to window. ");
                    }
                    l2.c(dVar);
                }
                dVar.b();
            }
            for (d dVar2 : new ArrayList(this.b)) {
                if (FragmentManager.isLoggingEnabled(2)) {
                    if (!zIsAttachedToWindow) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("Container ");
                        sb2.append(this.a);
                        sb2.append(" is not attached to window. ");
                    }
                    l2.c(dVar2);
                }
                dVar2.b();
            }
        }
    }

    public final void h() {
        synchronized (this.b) {
            i();
            this.e = false;
            int size = this.b.size() - 1;
            while (true) {
                if (size < 0) {
                    break;
                }
                d dVar = this.b.get(size);
                d.c cVarC = d.c.c(dVar.c.mView);
                d.c cVar = dVar.a;
                d.c cVar2 = d.c.VISIBLE;
                if (cVar == cVar2 && cVarC != cVar2) {
                    this.e = dVar.c.isPostponed();
                    break;
                }
                size--;
            }
        }
    }

    public final void i() {
        for (d dVar : this.b) {
            if (dVar.b == d.b.ADDING) {
                dVar.d(d.c.b(dVar.c.requireView().getVisibility()), d.b.NONE);
            }
        }
    }
}
