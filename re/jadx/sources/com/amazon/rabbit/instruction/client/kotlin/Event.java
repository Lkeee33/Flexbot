package com.amazon.rabbit.instruction.client.kotlin;

import a.F$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import com.amazon.switchyard.sdk.core.device.DeviceInformationInspector;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Event.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001&B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010%\u001a\u00020\u000bH\u0096\u0080\u0004R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\tR\u0011\u0010\u0018\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\rR\u0011\u0010\u001a\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\tR\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\tR\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u001f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u0006'"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/Event;", "", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/Event$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/Event$Builder;)V", ExecutionEventDaoConstants.COLUMN_EVENT_TYPE, "", "getEventType", "()Ljava/lang/String;", "eventSchemaVersion", "", "getEventSchemaVersion", "()I", "eventContent", "Lcom/amazon/rabbit/instruction/client/kotlin/EventContent;", "getEventContent", "()Lcom/amazon/rabbit/instruction/client/kotlin/EventContent;", "eventTimestamp", "Ljava/util/Date;", "getEventTimestamp", "()Ljava/util/Date;", "documentId", "getDocumentId", "documentRevision", "getDocumentRevision", "appInstanceId", "getAppInstanceId", ExecutionEventDaoConstants.COLUMN_EVENT_ID, "getEventId", DeviceInformationInspector.LAST_KNOWN_LOCATION, "Lcom/amazon/rabbit/instruction/client/kotlin/Geocode;", "getLastKnownLocation", "()Lcom/amazon/rabbit/instruction/client/kotlin/Geocode;", "equals", "", "other", "hashCode", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class Event {
    private final String appInstanceId;
    private final String documentId;
    private final int documentRevision;
    private final EventContent eventContent;
    private final String eventId;
    private final int eventSchemaVersion;
    private final Date eventTimestamp;
    private final String eventType;
    private final Geocode lastKnownLocation;

    /* JADX INFO: compiled from: Event.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010/\u001a\u00020\u00002\b\u0010/\u001a\u0004\u0018\u00010\u0005J\u0010\u00100\u001a\u00020\u00002\b\u00100\u001a\u0004\u0018\u00010\u0005J\u0015\u00101\u001a\u00020\u00002\b\u00101\u001a\u0004\u0018\u00010\u000e¢\u0006\u0002\u00102J\u0010\u00103\u001a\u00020\u00002\b\u00103\u001a\u0004\u0018\u00010\u0015J\u0010\u00104\u001a\u00020\u00002\b\u00104\u001a\u0004\u0018\u00010\u001bJ\u0010\u00105\u001a\u00020\u00002\b\u00105\u001a\u0004\u0018\u00010\u0005J\u0015\u00106\u001a\u00020\u00002\b\u00106\u001a\u0004\u0018\u00010\u000e¢\u0006\u0002\u00102J\u0010\u00107\u001a\u00020\u00002\b\u00107\u001a\u0004\u0018\u00010\u0005J\u0010\u00108\u001a\u00020\u00002\b\u00108\u001a\u0004\u0018\u00010*J\u0006\u00109\u001a\u00020:R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001e\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0080\u000e¢\u0006\u0010\n\u0002\u0010\u0013\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010 \u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0007\"\u0004\b\"\u0010\tR\u001e\u0010#\u001a\u0004\u0018\u00010\u000eX\u0080\u000e¢\u0006\u0010\n\u0002\u0010\u0013\u001a\u0004\b$\u0010\u0010\"\u0004\b%\u0010\u0012R\u001c\u0010&\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0007\"\u0004\b(\u0010\tR\u001c\u0010)\u001a\u0004\u0018\u00010*X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u0006;"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/Event$Builder;", "", "<init>", "()V", "internaleventId", "", "getInternaleventId$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/String;", "setInternaleventId$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/String;)V", "internaleventType", "getInternaleventType$RabbitInstructionServiceClient_Kotlin_release", "setInternaleventType$RabbitInstructionServiceClient_Kotlin_release", "internaleventSchemaVersion", "", "getInternaleventSchemaVersion$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/Integer;", "setInternaleventSchemaVersion$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "internaleventContent", "Lcom/amazon/rabbit/instruction/client/kotlin/EventContent;", "getInternaleventContent$RabbitInstructionServiceClient_Kotlin_release", "()Lcom/amazon/rabbit/instruction/client/kotlin/EventContent;", "setInternaleventContent$RabbitInstructionServiceClient_Kotlin_release", "(Lcom/amazon/rabbit/instruction/client/kotlin/EventContent;)V", "internaleventTimestamp", "Ljava/util/Date;", "getInternaleventTimestamp$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/util/Date;", "setInternaleventTimestamp$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/util/Date;)V", "internaldocumentId", "getInternaldocumentId$RabbitInstructionServiceClient_Kotlin_release", "setInternaldocumentId$RabbitInstructionServiceClient_Kotlin_release", "internaldocumentRevision", "getInternaldocumentRevision$RabbitInstructionServiceClient_Kotlin_release", "setInternaldocumentRevision$RabbitInstructionServiceClient_Kotlin_release", "internalappInstanceId", "getInternalappInstanceId$RabbitInstructionServiceClient_Kotlin_release", "setInternalappInstanceId$RabbitInstructionServiceClient_Kotlin_release", "internallastKnownLocation", "Lcom/amazon/rabbit/instruction/client/kotlin/Geocode;", "getInternallastKnownLocation$RabbitInstructionServiceClient_Kotlin_release", "()Lcom/amazon/rabbit/instruction/client/kotlin/Geocode;", "setInternallastKnownLocation$RabbitInstructionServiceClient_Kotlin_release", "(Lcom/amazon/rabbit/instruction/client/kotlin/Geocode;)V", ExecutionEventDaoConstants.COLUMN_EVENT_ID, ExecutionEventDaoConstants.COLUMN_EVENT_TYPE, "eventSchemaVersion", "(Ljava/lang/Integer;)Lcom/amazon/rabbit/instruction/client/kotlin/Event$Builder;", "eventContent", "eventTimestamp", "documentId", "documentRevision", "appInstanceId", DeviceInformationInspector.LAST_KNOWN_LOCATION, JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/Event;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private String internalappInstanceId;
        private String internaldocumentId;
        private Integer internaldocumentRevision;
        private EventContent internaleventContent;
        private String internaleventId;
        private Integer internaleventSchemaVersion;
        private Date internaleventTimestamp;
        private String internaleventType;
        private Geocode internallastKnownLocation;

        public final Builder appInstanceId(String appInstanceId) {
            this.internalappInstanceId = appInstanceId;
            return this;
        }

        public final Event build() {
            return new Event(this, null);
        }

        public final Builder documentId(String documentId) {
            this.internaldocumentId = documentId;
            return this;
        }

        public final Builder documentRevision(Integer documentRevision) {
            this.internaldocumentRevision = documentRevision;
            return this;
        }

        public final Builder eventContent(EventContent eventContent) {
            this.internaleventContent = eventContent;
            return this;
        }

        public final Builder eventId(String eventId) {
            this.internaleventId = eventId;
            return this;
        }

        public final Builder eventSchemaVersion(Integer eventSchemaVersion) {
            this.internaleventSchemaVersion = eventSchemaVersion;
            return this;
        }

        public final Builder eventTimestamp(Date eventTimestamp) {
            this.internaleventTimestamp = eventTimestamp;
            return this;
        }

        public final Builder eventType(String eventType) {
            this.internaleventType = eventType;
            return this;
        }

        /* JADX INFO: renamed from: getInternalappInstanceId$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalappInstanceId() {
            return this.internalappInstanceId;
        }

        /* JADX INFO: renamed from: getInternaldocumentId$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternaldocumentId() {
            return this.internaldocumentId;
        }

        /* JADX INFO: renamed from: getInternaldocumentRevision$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Integer getInternaldocumentRevision() {
            return this.internaldocumentRevision;
        }

        /* JADX INFO: renamed from: getInternaleventContent$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final EventContent getInternaleventContent() {
            return this.internaleventContent;
        }

        /* JADX INFO: renamed from: getInternaleventId$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternaleventId() {
            return this.internaleventId;
        }

        /* JADX INFO: renamed from: getInternaleventSchemaVersion$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Integer getInternaleventSchemaVersion() {
            return this.internaleventSchemaVersion;
        }

        /* JADX INFO: renamed from: getInternaleventTimestamp$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Date getInternaleventTimestamp() {
            return this.internaleventTimestamp;
        }

        /* JADX INFO: renamed from: getInternaleventType$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternaleventType() {
            return this.internaleventType;
        }

        /* JADX INFO: renamed from: getInternallastKnownLocation$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Geocode getInternallastKnownLocation() {
            return this.internallastKnownLocation;
        }

        public final Builder lastKnownLocation(Geocode lastKnownLocation) {
            this.internallastKnownLocation = lastKnownLocation;
            return this;
        }

        public final void setInternalappInstanceId$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalappInstanceId = str;
        }

        public final void setInternaldocumentId$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internaldocumentId = str;
        }

        public final void setInternaldocumentRevision$RabbitInstructionServiceClient_Kotlin_release(Integer num) {
            this.internaldocumentRevision = num;
        }

        public final void setInternaleventContent$RabbitInstructionServiceClient_Kotlin_release(EventContent eventContent) {
            this.internaleventContent = eventContent;
        }

        public final void setInternaleventId$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internaleventId = str;
        }

        public final void setInternaleventSchemaVersion$RabbitInstructionServiceClient_Kotlin_release(Integer num) {
            this.internaleventSchemaVersion = num;
        }

        public final void setInternaleventTimestamp$RabbitInstructionServiceClient_Kotlin_release(Date date) {
            this.internaleventTimestamp = date;
        }

        public final void setInternaleventType$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internaleventType = str;
        }

        public final void setInternallastKnownLocation$RabbitInstructionServiceClient_Kotlin_release(Geocode geocode) {
            this.internallastKnownLocation = geocode;
        }
    }

    private Event(Builder builder) {
        String internaleventType = builder.getInternaleventType();
        Intrinsics.checkNotNull(internaleventType);
        this.eventType = internaleventType;
        Integer internaleventSchemaVersion = builder.getInternaleventSchemaVersion();
        Intrinsics.checkNotNull(internaleventSchemaVersion);
        this.eventSchemaVersion = internaleventSchemaVersion.intValue();
        EventContent internaleventContent = builder.getInternaleventContent();
        Intrinsics.checkNotNull(internaleventContent);
        this.eventContent = internaleventContent;
        Date internaleventTimestamp = builder.getInternaleventTimestamp();
        Intrinsics.checkNotNull(internaleventTimestamp);
        this.eventTimestamp = internaleventTimestamp;
        String internaldocumentId = builder.getInternaldocumentId();
        Intrinsics.checkNotNull(internaldocumentId);
        this.documentId = internaldocumentId;
        Integer internaldocumentRevision = builder.getInternaldocumentRevision();
        Intrinsics.checkNotNull(internaldocumentRevision);
        this.documentRevision = internaldocumentRevision.intValue();
        String internalappInstanceId = builder.getInternalappInstanceId();
        Intrinsics.checkNotNull(internalappInstanceId);
        this.appInstanceId = internalappInstanceId;
        this.eventId = builder.getInternaleventId();
        this.lastKnownLocation = builder.getInternallastKnownLocation();
    }

    public /* synthetic */ Event(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, Event.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.Event");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((Event) other).hashCode()));
    }

    public final String getAppInstanceId() {
        return this.appInstanceId;
    }

    public final String getDocumentId() {
        return this.documentId;
    }

    public final int getDocumentRevision() {
        return this.documentRevision;
    }

    public final EventContent getEventContent() {
        return this.eventContent;
    }

    public final String getEventId() {
        return this.eventId;
    }

    public final int getEventSchemaVersion() {
        return this.eventSchemaVersion;
    }

    public final Date getEventTimestamp() {
        return this.eventTimestamp;
    }

    public final String getEventType() {
        return this.eventType;
    }

    public final Geocode getLastKnownLocation() {
        return this.lastKnownLocation;
    }

    public int hashCode() {
        String str = this.eventId;
        int iM = c$$ExternalSyntheticOutline0.m(F$$ExternalSyntheticOutline0.m(this.documentRevision, c$$ExternalSyntheticOutline0.m((this.eventTimestamp.toString().hashCode() + ((this.eventContent.toString().hashCode() + F$$ExternalSyntheticOutline0.m(this.eventSchemaVersion, c$$ExternalSyntheticOutline0.m((str != null ? str.hashCode() : 0) * 31, 31, this.eventType), 31)) * 31)) * 31, 31, this.documentId), 31), 31, this.appInstanceId);
        Geocode geocode = this.lastKnownLocation;
        String string = geocode != null ? geocode.toString() : null;
        return iM + (string != null ? string.hashCode() : 0);
    }
}
