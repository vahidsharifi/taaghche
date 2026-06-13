package io.adtrace.sdk;

import com.yandex.metrica.plugins.PluginErrorDetails;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamField;
import java.io.Serializable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class AdTraceAttribution implements Serializable {
    private static final ObjectStreamField[] serialPersistentFields = {new ObjectStreamField("trackerToken", String.class), new ObjectStreamField("trackerName", String.class), new ObjectStreamField("network", String.class), new ObjectStreamField("campaign", String.class), new ObjectStreamField("adgroup", String.class), new ObjectStreamField("creative", String.class), new ObjectStreamField("clickLabel", String.class), new ObjectStreamField("adid", String.class)};
    private static final long serialVersionUID = 1;
    public String adgroup;
    public String adid;
    public String campaign;
    public String clickLabel;
    public String creative;
    public String network;
    public String trackerName;
    public String trackerToken;

    public static AdTraceAttribution fromJson(JSONObject jSONObject, String str, String str2) {
        if (jSONObject == null) {
            return null;
        }
        AdTraceAttribution adTraceAttribution = new AdTraceAttribution();
        if (PluginErrorDetails.Platform.UNITY.equals(str2)) {
            adTraceAttribution.trackerToken = jSONObject.optString("tracker_token", "");
            adTraceAttribution.trackerName = jSONObject.optString("tracker_name", "");
            adTraceAttribution.network = jSONObject.optString("network", "");
            adTraceAttribution.campaign = jSONObject.optString("campaign", "");
            adTraceAttribution.adgroup = jSONObject.optString("adgroup", "");
            adTraceAttribution.creative = jSONObject.optString("creative", "");
            adTraceAttribution.clickLabel = jSONObject.optString("click_label", "");
            if (str == null) {
                str = "";
            }
            adTraceAttribution.adid = str;
        } else {
            adTraceAttribution.trackerToken = jSONObject.optString("tracker_token", null);
            adTraceAttribution.trackerName = jSONObject.optString("tracker_name", null);
            adTraceAttribution.network = jSONObject.optString("network", null);
            adTraceAttribution.campaign = jSONObject.optString("campaign", null);
            adTraceAttribution.adgroup = jSONObject.optString("adgroup", null);
            adTraceAttribution.creative = jSONObject.optString("creative", null);
            adTraceAttribution.clickLabel = jSONObject.optString("click_label", null);
            adTraceAttribution.adid = str;
        }
        return adTraceAttribution;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AdTraceAttribution adTraceAttribution = (AdTraceAttribution) obj;
        return Util.equalString(this.trackerToken, adTraceAttribution.trackerToken) && Util.equalString(this.trackerName, adTraceAttribution.trackerName) && Util.equalString(this.network, adTraceAttribution.network) && Util.equalString(this.campaign, adTraceAttribution.campaign) && Util.equalString(this.adgroup, adTraceAttribution.adgroup) && Util.equalString(this.creative, adTraceAttribution.creative) && Util.equalString(this.clickLabel, adTraceAttribution.clickLabel) && Util.equalString(this.adid, adTraceAttribution.adid);
    }

    public int hashCode() {
        return Util.hashString(this.adid) + ((Util.hashString(this.clickLabel) + ((Util.hashString(this.creative) + ((Util.hashString(this.adgroup) + ((Util.hashString(this.campaign) + ((Util.hashString(this.network) + ((Util.hashString(this.trackerName) + ((Util.hashString(this.trackerToken) + 629) * 37)) * 37)) * 37)) * 37)) * 37)) * 37)) * 37);
    }

    public String toString() {
        return Util.formatString("tt:%s tn:%s net:%s cam:%s adg:%s cre:%s cl:%s adid:%s", this.trackerToken, this.trackerName, this.network, this.campaign, this.adgroup, this.creative, this.clickLabel, this.adid);
    }
}
