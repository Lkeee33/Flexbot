package com.amazon.minerva.client.thirdparty.configuration;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.minerva.client.thirdparty.utils.MinervaLogger;
import com.amazonaws.services.s3.model.InstructionFileId;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes26.dex */
public class DenyListConfiguration {
    private static final MinervaLogger log = new MinervaLogger(MetricsConfigurationConstants.DENYLIST_CONFIGURATION);
    private String mDenyListBits;
    public Set<GroupSchemaPair> mDenylist = new HashSet();

    public static class GroupSchemaPair {
        private String mGroup;
        private String mSchema;

        public GroupSchemaPair(String str, String str2) {
            if (str == null) {
                throw new IllegalArgumentException("Group may not be null");
            }
            this.mGroup = str;
            this.mSchema = str2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && getClass() == obj.getClass()) {
                GroupSchemaPair groupSchemaPair = (GroupSchemaPair) obj;
                String str = this.mGroup;
                if (str == null ? groupSchemaPair.mGroup != null : !str.equals(groupSchemaPair.mGroup)) {
                    return false;
                }
                String str2 = this.mSchema;
                if (str2 != null) {
                    return str2.equals(groupSchemaPair.mSchema);
                }
                if (groupSchemaPair.mSchema == null) {
                    return true;
                }
            }
            return false;
        }

        public String getGroupId() {
            return this.mGroup;
        }

        public String getSchemaId() {
            return this.mSchema;
        }

        public int hashCode() {
            String str = this.mGroup;
            int iHashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.mSchema;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }
    }

    public DenyListConfiguration(JSONArray jSONArray, String str, int i2) {
        log.info("DenyListConfiguration : Syncing from Remote configuration Denylist JSON");
        if (isValidInput(str, i2)) {
            this.mDenyListBits = str;
            updateDenylist(jSONArray);
        }
    }

    private boolean isValidInput(String str, int i2) {
        if (str != null && str.length() == i2) {
            return true;
        }
        log.error("Invalid denyListBits: " + str + InstructionFileId.DOT);
        return false;
    }

    public String getDenyListBits() {
        return this.mDenyListBits;
    }

    public boolean isDenylisted(String str, String str2) {
        if (str != null) {
            return this.mDenylist.contains(new GroupSchemaPair(str, null)) || this.mDenylist.contains(new GroupSchemaPair(str, str2));
        }
        MinervaLogger minervaLogger = log;
        Locale locale = Locale.US;
        minervaLogger.error("groupID can't be null. group: " + str + "; Schema: " + str2);
        return true;
    }

    public void updateDenylist(JSONArray jSONArray) {
        this.mDenylist.clear();
        if (jSONArray != null) {
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i2);
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("metricGroupId", null);
                    String strOptString2 = jSONObjectOptJSONObject.optString(MetricsConfigurationConstants.SCHEMA_ID, null);
                    if (strOptString != null) {
                        this.mDenylist.add(new GroupSchemaPair(strOptString, strOptString2));
                        MinervaLogger minervaLogger = log;
                        Locale locale = Locale.US;
                        minervaLogger.debug(Q$$ExternalSyntheticOutline0.m("The GroupID = ", strOptString, " SchemaID = ", strOptString2, " has been added for blocklisting"));
                    } else {
                        MinervaLogger minervaLogger2 = log;
                        Locale locale2 = Locale.US;
                        minervaLogger2.error("groupID can't be null. group: " + strOptString);
                    }
                }
            }
        }
    }
}
