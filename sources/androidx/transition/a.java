package androidx.transition;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"ViewConstructor"})
public final class a extends FrameLayout {
    public static final /* synthetic */ int c = 0;

    @NonNull
    public ViewGroup a;
    public boolean b;

    public a(ViewGroup viewGroup) {
        super(viewGroup.getContext());
        setClipChildren(false);
        this.a = viewGroup;
        viewGroup.setTag(R.id.ghost_view_holder, this);
        h.b(this.a).add(this);
        this.b = true;
    }

    public static void b(View view, ArrayList<View> arrayList) {
        Object parent = view.getParent();
        if (parent instanceof ViewGroup) {
            b((View) parent, arrayList);
        }
        arrayList.add(view);
    }

    public final void a(c cVar) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        b(cVar.c, arrayList);
        ArrayList arrayList2 = new ArrayList();
        int childCount = getChildCount() - 1;
        int i = 0;
        while (i <= childCount) {
            int i2 = (i + childCount) / 2;
            b(((c) getChildAt(i2)).c, arrayList2);
            if (arrayList.isEmpty() || arrayList2.isEmpty() || arrayList.get(0) != arrayList2.get(0)) {
                z = true;
            } else {
                int iMin = Math.min(arrayList.size(), arrayList2.size());
                int i3 = 1;
                while (true) {
                    if (i3 >= iMin) {
                        if (arrayList2.size() != iMin) {
                            z = false;
                            break;
                        }
                        break;
                    }
                    View view = (View) arrayList.get(i3);
                    View view2 = (View) arrayList2.get(i3);
                    if (view != view2) {
                        ViewGroup viewGroup = (ViewGroup) view.getParent();
                        int childCount2 = viewGroup.getChildCount();
                        if (Build.VERSION.SDK_INT >= 21 && view.getZ() != view2.getZ()) {
                            if (view.getZ() <= view2.getZ()) {
                                z = false;
                                break;
                            }
                            break;
                        } else {
                            for (int i4 = 0; i4 < childCount2; i4++) {
                                View childAt = viewGroup.getChildAt(h.a(viewGroup, i4));
                                if (childAt != view) {
                                    if (childAt == view2) {
                                        break;
                                    }
                                }
                            }
                        }
                    } else {
                        i3++;
                    }
                }
                z = true;
            }
            if (z) {
                i = i2 + 1;
            } else {
                childCount = i2 - 1;
            }
            arrayList2.clear();
        }
        if (i < 0 || i >= getChildCount()) {
            addView(cVar);
        } else {
            addView(cVar, i);
        }
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        if (!this.b) {
            throw new IllegalStateException("This GhostViewHolder is detached!");
        }
        super.onViewAdded(view);
    }

    @Override // android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if ((getChildCount() == 1 && getChildAt(0) == view) || getChildCount() == 0) {
            this.a.setTag(R.id.ghost_view_holder, null);
            h.b(this.a).remove(this);
            this.b = false;
        }
    }
}
