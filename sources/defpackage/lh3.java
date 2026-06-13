package defpackage;

import android.view.View;
import android.widget.AdapterView;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.RatingBar;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TimePicker;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class lh3 {
    public static final List<Class<? extends View>> a = new ArrayList(Arrays.asList(Switch.class, Spinner.class, DatePicker.class, TimePicker.class, RadioGroup.class, RatingBar.class, EditText.class, AdapterView.class));

    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.ArrayList, java.util.List<java.lang.Class<? extends android.view.View>>] */
    public static List<View> a(View view) {
        ArrayList arrayList = new ArrayList();
        Iterator it = a.iterator();
        while (it.hasNext()) {
            if (((Class) it.next()).isInstance(view)) {
                return arrayList;
            }
        }
        if (view.isClickable()) {
            arrayList.add(view);
        }
        Iterator it2 = ((ArrayList) du3.a(view)).iterator();
        while (it2.hasNext()) {
            arrayList.addAll(a((View) it2.next()));
        }
        return arrayList;
    }

    public static JSONObject b(View view, View view2) {
        JSONObject jSONObject = new JSONObject();
        if (view == view2) {
            try {
                jSONObject.put("is_interacted", true);
            } catch (JSONException unused) {
            }
        }
        c(view, jSONObject);
        JSONArray jSONArray = new JSONArray();
        List<View> listA = du3.a(view);
        int i = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) listA;
            if (i >= arrayList.size()) {
                break;
            }
            jSONArray.put(b((View) arrayList.get(i), view2));
            i++;
        }
        jSONObject.put("childviews", jSONArray);
        return jSONObject;
    }

    public static void c(View view, JSONObject jSONObject) {
        try {
            String strI = du3.i(view);
            String strG = du3.g(view);
            jSONObject.put("classname", view.getClass().getSimpleName());
            jSONObject.put("classtypebitmask", du3.b(view));
            if (!strI.isEmpty()) {
                jSONObject.put("text", strI);
            }
            if (!strG.isEmpty()) {
                jSONObject.put("hint", strG);
            }
            if (view instanceof EditText) {
                jSONObject.put("inputtype", ((EditText) view).getInputType());
            }
        } catch (JSONException unused) {
        }
    }
}
