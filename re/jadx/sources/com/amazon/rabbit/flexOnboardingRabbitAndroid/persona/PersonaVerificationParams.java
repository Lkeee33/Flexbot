package com.amazon.rabbit.flexOnboardingRabbitAndroid.persona;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: PersonaVerificationParams.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/flexOnboardingRabbitAndroid/persona/PersonaVerificationParams;", "", "inquiryId", "", "sessionToken", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getInquiryId", "()Ljava/lang/String;", "getSessionToken", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "FlexOnboardingRabbitAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PersonaVerificationParams {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String inquiryId;
    private final String sessionToken;

    /* JADX INFO: compiled from: PersonaVerificationParams.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/flexOnboardingRabbitAndroid/persona/PersonaVerificationParams$Companion;", "", "<init>", "()V", "fromJson", "Lcom/amazon/rabbit/flexOnboardingRabbitAndroid/persona/PersonaVerificationParams;", "json", "", "FlexOnboardingRabbitAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final PersonaVerificationParams fromJson(String json) {
            Intrinsics.checkNotNullParameter(json, "json");
            JSONObject jSONObject = new JSONObject(json);
            String string = jSONObject.getString("inquiryId");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return new PersonaVerificationParams(string, (!jSONObject.has("sessionToken") || jSONObject.isNull("sessionToken")) ? null : jSONObject.getString("sessionToken"));
        }
    }

    public PersonaVerificationParams(String inquiryId, String str) {
        Intrinsics.checkNotNullParameter(inquiryId, "inquiryId");
        this.inquiryId = inquiryId;
        this.sessionToken = str;
    }

    public /* synthetic */ PersonaVerificationParams(String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : str2);
    }

    public static /* synthetic */ PersonaVerificationParams copy$default(PersonaVerificationParams personaVerificationParams, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = personaVerificationParams.inquiryId;
        }
        if ((i2 & 2) != 0) {
            str2 = personaVerificationParams.sessionToken;
        }
        return personaVerificationParams.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getInquiryId() {
        return this.inquiryId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSessionToken() {
        return this.sessionToken;
    }

    public final PersonaVerificationParams copy(String inquiryId, String sessionToken) {
        Intrinsics.checkNotNullParameter(inquiryId, "inquiryId");
        return new PersonaVerificationParams(inquiryId, sessionToken);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PersonaVerificationParams)) {
            return false;
        }
        PersonaVerificationParams personaVerificationParams = (PersonaVerificationParams) other;
        return Intrinsics.areEqual(this.inquiryId, personaVerificationParams.inquiryId) && Intrinsics.areEqual(this.sessionToken, personaVerificationParams.sessionToken);
    }

    public final String getInquiryId() {
        return this.inquiryId;
    }

    public final String getSessionToken() {
        return this.sessionToken;
    }

    public int hashCode() {
        int iHashCode = this.inquiryId.hashCode() * 31;
        String str = this.sessionToken;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return Q$$ExternalSyntheticOutline0.m("PersonaVerificationParams(inquiryId=", this.inquiryId, ", sessionToken=", this.sessionToken, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
