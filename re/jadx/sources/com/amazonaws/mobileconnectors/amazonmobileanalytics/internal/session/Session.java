package com.amazonaws.mobileconnectors.amazonmobileanalytics.internal.session;

import com.amazonaws.mobileconnectors.amazonmobileanalytics.internal.core.AnalyticsContext;
import com.amazonaws.mobileconnectors.amazonmobileanalytics.internal.core.util.JSONBuilder;
import com.amazonaws.mobileconnectors.amazonmobileanalytics.internal.core.util.JSONSerializable;
import com.amazonaws.mobileconnectors.amazonmobileanalytics.internal.core.util.Preconditions;
import com.amazonaws.mobileconnectors.amazonmobileanalytics.internal.core.util.StringUtil;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.Scanner;
import java.util.TimeZone;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes18.dex */
@Deprecated
public class Session implements JSONSerializable {
    private static final String JSON_SESSION_ID_ATTR = "session_id";
    private static final String JSON_START_TIME_ATTR = "start_time";
    private static final String JSON_STOP_TIME_ATTR = "stop_time";
    protected static final int SESSION_ID_APPKEY_LENGTH = 8;
    protected static final String SESSION_ID_DATE_FORMAT = "yyyyMMdd";
    protected static final char SESSION_ID_DELIMITER = '-';
    protected static final char SESSION_ID_PAD_CHAR = '_';
    protected static final String SESSION_ID_TIME_FORMAT = "HHmmssSSS";
    protected static final int SESSION_ID_UNIQID_LENGTH = 8;
    private final String sessionID;
    private final DateFormat sessionIdTimeFormat;
    private final Long startTime;
    private Long stopTime;

    public Session(AnalyticsContext analyticsContext) {
        this.stopTime = null;
        Preconditions.checkNotNull(analyticsContext, "A valid AnalyticsContext must be provided!");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd-HHmmssSSS", Locale.US);
        this.sessionIdTimeFormat = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        this.startTime = Long.valueOf(System.currentTimeMillis());
        this.stopTime = null;
        this.sessionID = generateSessionID(analyticsContext);
    }

    public Session(String str, String str2, String str3) {
        this.stopTime = null;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd-HHmmssSSS", Locale.US);
        this.sessionIdTimeFormat = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        this.startTime = Long.valueOf(new Scanner(str2).nextLong());
        Long lValueOf = Long.valueOf(new Scanner(str3).nextLong());
        this.stopTime = lValueOf;
        this.sessionID = str;
        if (lValueOf.longValue() == Long.MIN_VALUE) {
            this.stopTime = null;
        }
    }

    public static Session getSessionFromSerializedSession(String str) {
        if (StringUtil.isBlank(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            return new Session(jSONObject.getString("session_id"), jSONObject.getString(JSON_START_TIME_ATTR), jSONObject.getString(JSON_STOP_TIME_ATTR));
        } catch (JSONException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static Session newInstance(AnalyticsContext analyticsContext) {
        return new Session(analyticsContext);
    }

    public String generateSessionID(AnalyticsContext analyticsContext) {
        String value = analyticsContext.getUniqueId().getValue();
        return StringUtil.trimOrPadString(value, 8, SESSION_ID_PAD_CHAR) + SESSION_ID_DELIMITER + this.sessionIdTimeFormat.format(this.startTime);
    }

    public Long getSessionDuration() {
        Long lValueOf = this.stopTime;
        if (lValueOf == null) {
            lValueOf = Long.valueOf(System.currentTimeMillis());
        }
        if (lValueOf.longValue() < this.startTime.longValue()) {
            return 0L;
        }
        try {
            return Long.valueOf(lValueOf.longValue() - this.startTime.longValue());
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    public String getSessionID() {
        return this.sessionID;
    }

    public long getStartTime() {
        return this.startTime.longValue();
    }

    public Long getStopTime() {
        return this.stopTime;
    }

    public boolean isPaused() {
        return this.stopTime != null;
    }

    public void pause() {
        if (isPaused()) {
            return;
        }
        this.stopTime = Long.valueOf(System.currentTimeMillis());
    }

    public void resume() {
        this.stopTime = null;
    }

    @Override // com.amazonaws.mobileconnectors.amazonmobileanalytics.internal.core.util.JSONSerializable
    public JSONObject toJSONObject() {
        long j2 = this.stopTime;
        if (j2 == null) {
            j2 = Long.MIN_VALUE;
        }
        JSONBuilder jSONBuilder = new JSONBuilder(this);
        jSONBuilder.withAttribute("session_id", this.sessionID);
        jSONBuilder.withAttribute(JSON_START_TIME_ATTR, this.startTime);
        jSONBuilder.withAttribute(JSON_STOP_TIME_ATTR, j2);
        return jSONBuilder.toJSONObject();
    }

    public String toString() {
        JSONObject jSONObject = toJSONObject();
        try {
            return jSONObject.toString(4);
        } catch (JSONException unused) {
            return jSONObject.toString();
        }
    }
}
