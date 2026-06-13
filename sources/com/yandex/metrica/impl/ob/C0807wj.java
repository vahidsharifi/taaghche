package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.Bm;
import com.yandex.metrica.impl.ob.C0580ng;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.wj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0807wj {
    public void a(@NonNull C0862yj c0862yj, @NonNull Bm.a aVar) {
        JSONObject jSONObjectOptJSONObject;
        if (!c0862yj.O() || (jSONObjectOptJSONObject = aVar.optJSONObject("socket")) == null) {
            return;
        }
        C0580ng.p pVar = new C0580ng.p();
        long jOptLong = jSONObjectOptJSONObject.optLong("seconds_to_live");
        long jOptLong2 = jSONObjectOptJSONObject.optLong("first_delay_seconds", pVar.f);
        int iOptInt = jSONObjectOptJSONObject.optInt("launch_delay_seconds", pVar.g);
        long jOptLong3 = jSONObjectOptJSONObject.optLong("open_event_interval_seconds", pVar.h);
        long jOptLong4 = jSONObjectOptJSONObject.optLong("min_failed_request_interval_seconds", pVar.i);
        long jOptLong5 = jSONObjectOptJSONObject.optLong("min_successful_request_interval_seconds", pVar.j);
        long jOptLong6 = jSONObjectOptJSONObject.optLong("open_retry_interval_seconds", pVar.k);
        String strOptString = jSONObjectOptJSONObject.optString("token");
        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("ports_https");
        JSONArray jSONArray = new JSONArray();
        if (jSONArrayOptJSONArray == null) {
            jSONArrayOptJSONArray = jSONArray;
        }
        JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("ports_http");
        JSONArray jSONArray2 = new JSONArray();
        if (jSONArrayOptJSONArray2 == null) {
            jSONArrayOptJSONArray2 = jSONArray2;
        }
        boolean z = jSONArrayOptJSONArray.length() > 0 || jSONArrayOptJSONArray2.length() > 0;
        if (jOptLong <= 0 || TextUtils.isEmpty(strOptString) || !z) {
            return;
        }
        List<Integer> listA = a(jSONArrayOptJSONArray);
        List<Integer> listA2 = a(jSONArrayOptJSONArray2);
        if (((ArrayList) listA).isEmpty() && ((ArrayList) listA2).isEmpty()) {
            return;
        }
        c0862yj.a(new Hi(jOptLong, strOptString, listA, listA2, jOptLong2, iOptInt, jOptLong3, jOptLong4, jOptLong5, jOptLong6));
    }

    @NonNull
    private List<Integer> a(@NonNull JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList(jSONArray.length());
        for (int i = 0; i < jSONArray.length(); i++) {
            int iOptInt = jSONArray.optInt(i);
            if (iOptInt != 0) {
                arrayList.add(Integer.valueOf(iOptInt));
            }
        }
        return arrayList;
    }
}
