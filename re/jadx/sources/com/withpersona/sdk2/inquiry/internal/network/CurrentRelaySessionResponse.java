package com.withpersona.sdk2.inquiry.internal.network;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.squareup.moshi.JsonClass;
import com.withpersona.sdk2.inquiry.network.dto.Relationships;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CurrentRelaySessionResponse.kt */
/* JADX INFO: loaded from: classes19.dex */
@JsonClass(generateAdapter = true)
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/inquiry/internal/network/CurrentRelaySessionResponse;", "", "Data", "Metadata", "inquiry-internal_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CurrentRelaySessionResponse {
    public final Data data;
    public final Metadata meta;

    /* JADX INFO: compiled from: CurrentRelaySessionResponse.kt */
    @JsonClass(generateAdapter = true)
    @kotlin.Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/internal/network/CurrentRelaySessionResponse$Data;", "", "inquiry-internal_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Data {
        public final Relationships relationships;

        public Data(Relationships relationships) {
            this.relationships = relationships;
        }

        public static Data copy$default(Data data, Relationships relationships, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                relationships = data.relationships;
            }
            data.getClass();
            return new Data(relationships);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Data) && Intrinsics.areEqual(this.relationships, ((Data) obj).relationships);
        }

        public final int hashCode() {
            Relationships relationships = this.relationships;
            if (relationships == null) {
                return 0;
            }
            return relationships.hashCode();
        }

        public final String toString() {
            return "Data(relationships=" + this.relationships + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: CurrentRelaySessionResponse.kt */
    @JsonClass(generateAdapter = true)
    @kotlin.Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/internal/network/CurrentRelaySessionResponse$Metadata;", "", "inquiry-internal_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Metadata {
        public final String inquirySessionToken;

        public Metadata(String str) {
            this.inquirySessionToken = str;
        }

        public static Metadata copy$default(Metadata metadata, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = metadata.inquirySessionToken;
            }
            metadata.getClass();
            return new Metadata(str);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Metadata) && Intrinsics.areEqual(this.inquirySessionToken, ((Metadata) obj).inquirySessionToken);
        }

        public final int hashCode() {
            String str = this.inquirySessionToken;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public final String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Metadata(inquirySessionToken=", this.inquirySessionToken, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    public CurrentRelaySessionResponse(Data data, Metadata metadata) {
        this.data = data;
        this.meta = metadata;
    }
}
