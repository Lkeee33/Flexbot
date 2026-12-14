package com.amazon.lastmile.incidentreport.models;

import a.F$$ExternalSyntheticOutline1;
import a.G$$ExternalSyntheticOutline0;
import androidx.collection.FloatFloatMap$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.business.swa.containers.controllers.ShipperContainerMessagePayload;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import r.r1$$ExternalSyntheticLambda0;

/* JADX INFO: compiled from: IncidentReportModels.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 22\u00020\u0001:\u000212B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rBS\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\f\u0010\u0012J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\bHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\nHÆ\u0003JI\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0014\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010'\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010(\u001a\u00020\nHÖ\u0081\u0004J%\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u00002\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/H\u0001¢\u0006\u0002\b0R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001b¨\u00063"}, d2 = {"Lcom/amazon/lastmile/incidentreport/models/SubmitDriverSafetyAlertV1Request;", "", "alertType", "Lcom/amazon/lastmile/incidentreport/models/AlertType;", "alertTimestamp", "", "alertSubmissionTimestamp", "location", "Lcom/amazon/lastmile/incidentreport/models/AlertLocation;", ShipperContainerMessagePayload.SERVICE_AREA_ID, "", "countryCode", "<init>", "(Lcom/amazon/lastmile/incidentreport/models/AlertType;JJLcom/amazon/lastmile/incidentreport/models/AlertLocation;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/amazon/lastmile/incidentreport/models/AlertType;JJLcom/amazon/lastmile/incidentreport/models/AlertLocation;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAlertType", "()Lcom/amazon/lastmile/incidentreport/models/AlertType;", "getAlertTimestamp", "()J", "getAlertSubmissionTimestamp", "getLocation", "()Lcom/amazon/lastmile/incidentreport/models/AlertLocation;", "getServiceAreaId", "()Ljava/lang/String;", "getCountryCode", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$incident_service_client_public_release", "$serializer", "Companion", "incident-service-client-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class SubmitDriverSafetyAlertV1Request {
    private final long alertSubmissionTimestamp;
    private final long alertTimestamp;
    private final AlertType alertType;
    private final String countryCode;
    private final AlertLocation location;
    private final String serviceAreaId;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new r1$$ExternalSyntheticLambda0(4)), null, null, null, null, null};

    /* JADX INFO: compiled from: IncidentReportModels.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/amazon/lastmile/incidentreport/models/SubmitDriverSafetyAlertV1Request$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/amazon/lastmile/incidentreport/models/SubmitDriverSafetyAlertV1Request;", "incident-service-client-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<SubmitDriverSafetyAlertV1Request> serializer() {
            return SubmitDriverSafetyAlertV1Request$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ SubmitDriverSafetyAlertV1Request(int i2, AlertType alertType, long j2, long j3, AlertLocation alertLocation, String str, String str2, SerializationConstructorMarker serializationConstructorMarker) {
        if (15 != (i2 & 15)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 15, SubmitDriverSafetyAlertV1Request$$serializer.INSTANCE.getDescriptor());
        }
        this.alertType = alertType;
        this.alertTimestamp = j2;
        this.alertSubmissionTimestamp = j3;
        this.location = alertLocation;
        if ((i2 & 16) == 0) {
            this.serviceAreaId = null;
        } else {
            this.serviceAreaId = str;
        }
        if ((i2 & 32) == 0) {
            this.countryCode = null;
        } else {
            this.countryCode = str2;
        }
        String str3 = this.countryCode;
        if (str3 != null && !new Regex("^[A-Z]{2}$").matches(str3)) {
            throw new IllegalArgumentException("Country must be a 2-letter ISO 3166-1 alpha-2 code (e.g. 'US')");
        }
    }

    public SubmitDriverSafetyAlertV1Request(AlertType alertType, long j2, long j3, AlertLocation location, String str, String str2) {
        Intrinsics.checkNotNullParameter(alertType, "alertType");
        Intrinsics.checkNotNullParameter(location, "location");
        this.alertType = alertType;
        this.alertTimestamp = j2;
        this.alertSubmissionTimestamp = j3;
        this.location = location;
        this.serviceAreaId = str;
        this.countryCode = str2;
        if (str2 != null && !new Regex("^[A-Z]{2}$").matches(str2)) {
            throw new IllegalArgumentException("Country must be a 2-letter ISO 3166-1 alpha-2 code (e.g. 'US')");
        }
    }

    public /* synthetic */ SubmitDriverSafetyAlertV1Request(AlertType alertType, long j2, long j3, AlertLocation alertLocation, String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(alertType, j2, j3, alertLocation, (i2 & 16) != 0 ? null : str, (i2 & 32) != 0 ? null : str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return AlertType.INSTANCE.serializer();
    }

    public static /* synthetic */ SubmitDriverSafetyAlertV1Request copy$default(SubmitDriverSafetyAlertV1Request submitDriverSafetyAlertV1Request, AlertType alertType, long j2, long j3, AlertLocation alertLocation, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            alertType = submitDriverSafetyAlertV1Request.alertType;
        }
        if ((i2 & 2) != 0) {
            j2 = submitDriverSafetyAlertV1Request.alertTimestamp;
        }
        if ((i2 & 4) != 0) {
            j3 = submitDriverSafetyAlertV1Request.alertSubmissionTimestamp;
        }
        if ((i2 & 8) != 0) {
            alertLocation = submitDriverSafetyAlertV1Request.location;
        }
        if ((i2 & 16) != 0) {
            str = submitDriverSafetyAlertV1Request.serviceAreaId;
        }
        if ((i2 & 32) != 0) {
            str2 = submitDriverSafetyAlertV1Request.countryCode;
        }
        String str3 = str2;
        AlertLocation alertLocation2 = alertLocation;
        long j4 = j3;
        return submitDriverSafetyAlertV1Request.copy(alertType, j2, j4, alertLocation2, str, str3);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$incident_service_client_public_release(SubmitDriverSafetyAlertV1Request self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeSerializableElement(serialDesc, 0, $childSerializers[0].getValue(), self.alertType);
        output.encodeLongElement(serialDesc, 1, self.alertTimestamp);
        output.encodeLongElement(serialDesc, 2, self.alertSubmissionTimestamp);
        output.encodeSerializableElement(serialDesc, 3, AlertLocation$$serializer.INSTANCE, self.location);
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.serviceAreaId != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.serviceAreaId);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 5) && self.countryCode == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 5, StringSerializer.INSTANCE, self.countryCode);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AlertType getAlertType() {
        return this.alertType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getAlertTimestamp() {
        return this.alertTimestamp;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getAlertSubmissionTimestamp() {
        return this.alertSubmissionTimestamp;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final AlertLocation getLocation() {
        return this.location;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getServiceAreaId() {
        return this.serviceAreaId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCountryCode() {
        return this.countryCode;
    }

    public final SubmitDriverSafetyAlertV1Request copy(AlertType alertType, long alertTimestamp, long alertSubmissionTimestamp, AlertLocation location, String serviceAreaId, String countryCode) {
        Intrinsics.checkNotNullParameter(alertType, "alertType");
        Intrinsics.checkNotNullParameter(location, "location");
        return new SubmitDriverSafetyAlertV1Request(alertType, alertTimestamp, alertSubmissionTimestamp, location, serviceAreaId, countryCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubmitDriverSafetyAlertV1Request)) {
            return false;
        }
        SubmitDriverSafetyAlertV1Request submitDriverSafetyAlertV1Request = (SubmitDriverSafetyAlertV1Request) other;
        return this.alertType == submitDriverSafetyAlertV1Request.alertType && this.alertTimestamp == submitDriverSafetyAlertV1Request.alertTimestamp && this.alertSubmissionTimestamp == submitDriverSafetyAlertV1Request.alertSubmissionTimestamp && Intrinsics.areEqual(this.location, submitDriverSafetyAlertV1Request.location) && Intrinsics.areEqual(this.serviceAreaId, submitDriverSafetyAlertV1Request.serviceAreaId) && Intrinsics.areEqual(this.countryCode, submitDriverSafetyAlertV1Request.countryCode);
    }

    public final long getAlertSubmissionTimestamp() {
        return this.alertSubmissionTimestamp;
    }

    public final long getAlertTimestamp() {
        return this.alertTimestamp;
    }

    public final AlertType getAlertType() {
        return this.alertType;
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final AlertLocation getLocation() {
        return this.location;
    }

    public final String getServiceAreaId() {
        return this.serviceAreaId;
    }

    public int hashCode() {
        int iHashCode = (this.location.hashCode() + F$$ExternalSyntheticOutline1.m(F$$ExternalSyntheticOutline1.m(this.alertType.hashCode() * 31, 31, this.alertTimestamp), 31, this.alertSubmissionTimestamp)) * 31;
        String str = this.serviceAreaId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.countryCode;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        AlertType alertType = this.alertType;
        long j2 = this.alertTimestamp;
        long j3 = this.alertSubmissionTimestamp;
        AlertLocation alertLocation = this.location;
        String str = this.serviceAreaId;
        String str2 = this.countryCode;
        StringBuilder sb = new StringBuilder("SubmitDriverSafetyAlertV1Request(alertType=");
        sb.append(alertType);
        sb.append(", alertTimestamp=");
        sb.append(j2);
        FloatFloatMap$$ExternalSyntheticOutline1.m(j3, ", alertSubmissionTimestamp=", ", location=", sb);
        sb.append(alertLocation);
        sb.append(", serviceAreaId=");
        sb.append(str);
        sb.append(", countryCode=");
        return G$$ExternalSyntheticOutline0.m(sb, str2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
