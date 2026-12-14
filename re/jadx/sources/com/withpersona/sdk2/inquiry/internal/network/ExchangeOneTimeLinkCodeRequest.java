package com.withpersona.sdk2.inquiry.internal.network;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.squareup.moshi.JsonClass;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExchangeOneTimeLinkCodeRequest.kt */
/* JADX INFO: loaded from: classes19.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/inquiry/internal/network/ExchangeOneTimeLinkCodeRequest;", "", "Data", "Attributes", "inquiry-internal_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ExchangeOneTimeLinkCodeRequest {
    public final Data data;

    /* JADX INFO: compiled from: ExchangeOneTimeLinkCodeRequest.kt */
    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/internal/network/ExchangeOneTimeLinkCodeRequest$Attributes;", "", "inquiry-internal_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Attributes {
        public final String oneTimeLinkCode;

        public Attributes(String oneTimeLinkCode) {
            Intrinsics.checkNotNullParameter(oneTimeLinkCode, "oneTimeLinkCode");
            this.oneTimeLinkCode = oneTimeLinkCode;
        }

        public static Attributes copy$default(Attributes attributes, String oneTimeLinkCode, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                oneTimeLinkCode = attributes.oneTimeLinkCode;
            }
            attributes.getClass();
            Intrinsics.checkNotNullParameter(oneTimeLinkCode, "oneTimeLinkCode");
            return new Attributes(oneTimeLinkCode);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Attributes) && Intrinsics.areEqual(this.oneTimeLinkCode, ((Attributes) obj).oneTimeLinkCode);
        }

        public final int hashCode() {
            return this.oneTimeLinkCode.hashCode();
        }

        public final String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Attributes(oneTimeLinkCode=", this.oneTimeLinkCode, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: ExchangeOneTimeLinkCodeRequest.kt */
    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/internal/network/ExchangeOneTimeLinkCodeRequest$Data;", "", "inquiry-internal_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Data {
        public final Attributes attributes;
        public final String type;

        public Data(Attributes attributes, String type) {
            Intrinsics.checkNotNullParameter(attributes, "attributes");
            Intrinsics.checkNotNullParameter(type, "type");
            this.attributes = attributes;
            this.type = type;
        }

        public /* synthetic */ Data(Attributes attributes, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(attributes, (i2 & 2) != 0 ? "inquiry-session" : str);
        }

        public static Data copy$default(Data data, Attributes attributes, String type, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                attributes = data.attributes;
            }
            if ((i2 & 2) != 0) {
                type = data.type;
            }
            data.getClass();
            Intrinsics.checkNotNullParameter(attributes, "attributes");
            Intrinsics.checkNotNullParameter(type, "type");
            return new Data(attributes, type);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Data)) {
                return false;
            }
            Data data = (Data) obj;
            return Intrinsics.areEqual(this.attributes, data.attributes) && Intrinsics.areEqual(this.type, data.type);
        }

        public final int hashCode() {
            return this.type.hashCode() + (this.attributes.oneTimeLinkCode.hashCode() * 31);
        }

        public final String toString() {
            return "Data(attributes=" + this.attributes + ", type=" + this.type + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    public ExchangeOneTimeLinkCodeRequest(Data data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
    }
}
