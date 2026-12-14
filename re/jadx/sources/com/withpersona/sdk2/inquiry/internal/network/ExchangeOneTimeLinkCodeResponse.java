package com.withpersona.sdk2.inquiry.internal.network;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.squareup.moshi.JsonClass;
import com.withpersona.sdk2.inquiry.network.dto.InquirySessionData;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExchangeOneTimeLinkCodeResponse.kt */
/* JADX INFO: loaded from: classes19.dex */
@JsonClass(generateAdapter = true)
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/withpersona/sdk2/inquiry/internal/network/ExchangeOneTimeLinkCodeResponse;", "", "Metadata", "inquiry-internal_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ExchangeOneTimeLinkCodeResponse {
    public final InquirySessionData data;
    public final Metadata meta;

    /* JADX INFO: compiled from: ExchangeOneTimeLinkCodeResponse.kt */
    @JsonClass(generateAdapter = true)
    @kotlin.Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/internal/network/ExchangeOneTimeLinkCodeResponse$Metadata;", "", "inquiry-internal_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Metadata {
        public final String accessToken;
        public final String trackingEventsUrl;

        public Metadata(String str, String str2) {
            this.accessToken = str;
            this.trackingEventsUrl = str2;
        }

        public /* synthetic */ Metadata(String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i2 & 2) != 0 ? null : str2);
        }

        public static Metadata copy$default(Metadata metadata, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = metadata.accessToken;
            }
            if ((i2 & 2) != 0) {
                str2 = metadata.trackingEventsUrl;
            }
            metadata.getClass();
            return new Metadata(str, str2);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Metadata)) {
                return false;
            }
            Metadata metadata = (Metadata) obj;
            return Intrinsics.areEqual(this.accessToken, metadata.accessToken) && Intrinsics.areEqual(this.trackingEventsUrl, metadata.trackingEventsUrl);
        }

        public final int hashCode() {
            String str = this.accessToken;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.trackingEventsUrl;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public final String toString() {
            return Q$$ExternalSyntheticOutline0.m("Metadata(accessToken=", this.accessToken, ", trackingEventsUrl=", this.trackingEventsUrl, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    public ExchangeOneTimeLinkCodeResponse(InquirySessionData inquirySessionData, Metadata metadata) {
        this.data = inquirySessionData;
        this.meta = metadata;
    }
}
