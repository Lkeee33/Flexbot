package com.amazon.weblab.mobile.repository;

import com.amazon.weblab.mobile.model.SessionInfo;
import com.amazon.weblab.mobile.model.TreatmentAssignment;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes18.dex */
class FileStorageJSONParser {
    private static final String JSON_APP_VERSION_ID = "app_version";
    private static final String JSON_SESSION_INFO = "session_info";
    private static final String JSON_SESSION_MARKETPLACE_ID = "marketplace_id";
    private static final String JSON_SESSION_SESSION_ID = "session_id";
    private static final String JSON_TREATMENT_ASSIGNMENTS = "treatment_assignments";
    private static final String JSON_TREATMENT_ASSIGNMENT_CAN_TRIGGER = "can_trigger";
    private static final String JSON_TREATMENT_ASSIGNMENT_DATE_MODIFIED = "date_modified";
    private static final String JSON_TREATMENT_ASSIGNMENT_IS_LOCKED = "is_locked";
    private static final String JSON_TREATMENT_ASSIGNMENT_KEEP_IN_CACHE_DATE_IN_MILLIS = "keep_in_cache_date_in_millis";
    private static final String JSON_TREATMENT_ASSIGNMENT_SUGGESTED_EXPIRATION = "suggested_expiration";
    private static final String JSON_TREATMENT_ASSIGNMENT_TREATMENT = "treatment";
    private static final String JSON_TREATMENT_ASSIGNMENT_VERSION = "version";
    private static final String JSON_TREATMENT_ASSIGNMENT_WEBLAB = "weblab";
    private JSONObject mRoot;

    public FileStorageJSONParser() {
        this.mRoot = new JSONObject();
    }

    public FileStorageJSONParser(String str) throws JSONException {
        this.mRoot = new JSONObject(str);
    }

    public String getApplicationVersion() throws JSONException {
        if (this.mRoot.has(JSON_APP_VERSION_ID)) {
            return this.mRoot.getString(JSON_APP_VERSION_ID);
        }
        return null;
    }

    public SessionInfo getSessionInfo() throws JSONException {
        if (!this.mRoot.has(JSON_SESSION_INFO)) {
            return null;
        }
        JSONObject jSONObject = this.mRoot.getJSONObject(JSON_SESSION_INFO);
        return new SessionInfo(jSONObject.getString("session_id"), jSONObject.getString(JSON_SESSION_MARKETPLACE_ID));
    }

    public Map<String, TreatmentAssignment> getTreatmentAssignments(String str) throws JSONException {
        if (!this.mRoot.has(JSON_TREATMENT_ASSIGNMENTS)) {
            return null;
        }
        HashMap map = new HashMap();
        JSONArray jSONArray = this.mRoot.getJSONArray(JSON_TREATMENT_ASSIGNMENTS);
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i2);
            long jOptLong = jSONObject.optLong(JSON_TREATMENT_ASSIGNMENT_KEEP_IN_CACHE_DATE_IN_MILLIS);
            if (jOptLong == 0) {
                jOptLong = System.currentTimeMillis();
            }
            TreatmentAssignment treatmentAssignment = new TreatmentAssignment(jSONObject.getString(JSON_TREATMENT_ASSIGNMENT_WEBLAB), jSONObject.getString("treatment"), jSONObject.getString("version"), Long.valueOf(jSONObject.getLong(JSON_TREATMENT_ASSIGNMENT_DATE_MODIFIED)), Long.valueOf(jSONObject.getLong(JSON_TREATMENT_ASSIGNMENT_SUGGESTED_EXPIRATION)), jSONObject.getBoolean(JSON_TREATMENT_ASSIGNMENT_CAN_TRIGGER), jOptLong);
            treatmentAssignment.setLocked(jSONObject.getBoolean(JSON_TREATMENT_ASSIGNMENT_IS_LOCKED));
            map.put(treatmentAssignment.getWeblabName(), treatmentAssignment);
        }
        return map;
    }

    public FileStorageJSONParser putApplicationVersion(String str) throws JSONException, IllegalArgumentException {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("appVersion cannot be null nor empty");
        }
        this.mRoot.put(JSON_APP_VERSION_ID, str);
        return this;
    }

    public FileStorageJSONParser putSessionInfo(SessionInfo sessionInfo) throws JSONException, IllegalArgumentException {
        if (sessionInfo == null) {
            throw new IllegalArgumentException("sessionInfo cannot be null");
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("session_id", sessionInfo.getSessionId());
        jSONObject.put(JSON_SESSION_MARKETPLACE_ID, sessionInfo.getMarketplaceId());
        this.mRoot.put(JSON_SESSION_INFO, jSONObject);
        return this;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public FileStorageJSONParser putTreatmentAssignments(Collection<TreatmentAssignment> collection) throws JSONException, IllegalArgumentException {
        if (collection == null) {
            throw new IllegalArgumentException("treatmentAssignments cannot be null");
        }
        JSONArray jSONArray = new JSONArray();
        for (TreatmentAssignment treatmentAssignment : collection) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JSON_TREATMENT_ASSIGNMENT_CAN_TRIGGER, treatmentAssignment.canTrigger());
            jSONObject.put(JSON_TREATMENT_ASSIGNMENT_DATE_MODIFIED, treatmentAssignment.getDateModified());
            jSONObject.put(JSON_TREATMENT_ASSIGNMENT_SUGGESTED_EXPIRATION, treatmentAssignment.getSuggestedExpiration());
            jSONObject.put(JSON_TREATMENT_ASSIGNMENT_IS_LOCKED, treatmentAssignment.isLocked());
            jSONObject.put("treatment", treatmentAssignment.getTreatment());
            jSONObject.put("version", treatmentAssignment.getVersion());
            jSONObject.put(JSON_TREATMENT_ASSIGNMENT_WEBLAB, treatmentAssignment.getWeblabName());
            jSONObject.put(JSON_TREATMENT_ASSIGNMENT_KEEP_IN_CACHE_DATE_IN_MILLIS, treatmentAssignment.getKeepInCacheDateInMillis());
            jSONArray.put(jSONObject);
        }
        this.mRoot.put(JSON_TREATMENT_ASSIGNMENTS, jSONArray);
        return this;
    }

    public String toString() {
        return this.mRoot.toString();
    }
}
