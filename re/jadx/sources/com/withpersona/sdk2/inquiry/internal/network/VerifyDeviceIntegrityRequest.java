package com.withpersona.sdk2.inquiry.internal.network;

import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: VerifyDeviceIntegrityRequest.kt */
/* JADX INFO: loaded from: classes19.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/withpersona/sdk2/inquiry/internal/network/VerifyDeviceIntegrityRequest;", "", "Meta", "inquiry-internal_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class VerifyDeviceIntegrityRequest {
    public final Meta meta;

    /* JADX INFO: compiled from: VerifyDeviceIntegrityRequest.kt */
    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/internal/network/VerifyDeviceIntegrityRequest$Meta;", "", "inquiry-internal_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Meta {
        public final String integrityToken;
        public final String packageName;

        /* JADX WARN: Multi-variable type inference failed */
        public Meta() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public Meta(String str, String str2) {
            this.packageName = str;
            this.integrityToken = str2;
        }

        public /* synthetic */ Meta(String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public VerifyDeviceIntegrityRequest() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public VerifyDeviceIntegrityRequest(Meta meta) {
        this.meta = meta;
    }

    public /* synthetic */ VerifyDeviceIntegrityRequest(Meta meta, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : meta);
    }
}
