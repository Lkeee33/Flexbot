package com.amazon.geostudiogam.model;

import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UploadFileRequest.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u0012\n\u0002\b\r\u0018\u0000 %2\u00020\u0001:\u0002%&B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0013\u001a\u00020\u00002\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00110\u0010H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\bR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\bR\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0016\u001a\u0004\b \u0010\bR\u0019\u0010!\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\u0016\u001a\u0004\b\"\u0010\bR\u0019\u0010#\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b#\u0010\u0016\u001a\u0004\b$\u0010\b\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006'"}, d2 = {"Lcom/amazon/geostudiogam/model/UploadFileRequest;", "", "Lcom/amazon/geostudiogam/model/UploadFileRequest$Builder;", "builder", "<init>", "(Lcom/amazon/geostudiogam/model/UploadFileRequest$Builder;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lkotlin/Function1;", "", "block", "copy", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/geostudiogam/model/UploadFileRequest;", "countryCode", "Ljava/lang/String;", "getCountryCode", "dspShortCode", "getDspShortCode", "", "file", "[B", "getFile", "()[B", "fileName", "getFileName", "providerId", "getProviderId", "queueId", "getQueueId", "Companion", "Builder", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class UploadFileRequest {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String countryCode;
    private final String dspShortCode;
    private final byte[] file;
    private final String fileName;
    private final String providerId;
    private final String queueId;

    /* JADX INFO: compiled from: UploadFileRequest.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0012\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0011\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\u0006J\b\u0010\u001f\u001a\u00020\u0005H\u0001J\r\u0010 \u001a\u00020\u0000H\u0000¢\u0006\u0002\b!R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u000f\u0010\fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\n\"\u0004\b\u0018\u0010\fR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\n\"\u0004\b\u001b\u0010\fR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\n\"\u0004\b\u001e\u0010\f¨\u0006\""}, d2 = {"Lcom/amazon/geostudiogam/model/UploadFileRequest$Builder;", "", "<init>", "()V", "x", "Lcom/amazon/geostudiogam/model/UploadFileRequest;", "(Lcom/amazon/geostudiogam/model/UploadFileRequest;)V", "countryCode", "", "getCountryCode", "()Ljava/lang/String;", "setCountryCode", "(Ljava/lang/String;)V", "dspShortCode", "getDspShortCode", "setDspShortCode", "file", "", "getFile", "()[B", "setFile", "([B)V", "fileName", "getFileName", "setFileName", "providerId", "getProviderId", "setProviderId", "queueId", "getQueueId", "setQueueId", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "correctErrors", "correctErrors$GeoStudioGAMKotlinClient", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private String countryCode;
        private String dspShortCode;
        private byte[] file;
        private String fileName;
        private String providerId;
        private String queueId;

        public Builder() {
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Builder(UploadFileRequest x2) {
            this();
            Intrinsics.checkNotNullParameter(x2, "x");
            this.countryCode = x2.getCountryCode();
            this.dspShortCode = x2.getDspShortCode();
            this.file = x2.getFile();
            this.fileName = x2.getFileName();
            this.providerId = x2.getProviderId();
            this.queueId = x2.getQueueId();
        }

        public final UploadFileRequest build() {
            return new UploadFileRequest(this, null);
        }

        public final Builder correctErrors$GeoStudioGAMKotlinClient() {
            return this;
        }

        public final String getCountryCode() {
            return this.countryCode;
        }

        public final String getDspShortCode() {
            return this.dspShortCode;
        }

        public final byte[] getFile() {
            return this.file;
        }

        public final String getFileName() {
            return this.fileName;
        }

        public final String getProviderId() {
            return this.providerId;
        }

        public final String getQueueId() {
            return this.queueId;
        }

        public final void setCountryCode(String str) {
            this.countryCode = str;
        }

        public final void setDspShortCode(String str) {
            this.dspShortCode = str;
        }

        public final void setFile(byte[] bArr) {
            this.file = bArr;
        }

        public final void setFileName(String str) {
            this.fileName = str;
        }

        public final void setProviderId(String str) {
            this.providerId = str;
        }

        public final void setQueueId(String str) {
            this.queueId = str;
        }
    }

    /* JADX INFO: compiled from: UploadFileRequest.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\t\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0086\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/geostudiogam/model/UploadFileRequest$Companion;", "", "<init>", "()V", "Lkotlin/Function1;", "Lcom/amazon/geostudiogam/model/UploadFileRequest$Builder;", "", "block", "Lcom/amazon/geostudiogam/model/UploadFileRequest;", "invoke", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/geostudiogam/model/UploadFileRequest;", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final UploadFileRequest invoke(Function1<? super Builder, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            Builder builder = new Builder();
            block.invoke(builder);
            return builder.build();
        }
    }

    private UploadFileRequest(Builder builder) {
        this.countryCode = builder.getCountryCode();
        this.dspShortCode = builder.getDspShortCode();
        this.file = builder.getFile();
        this.fileName = builder.getFileName();
        this.providerId = builder.getProviderId();
        this.queueId = builder.getQueueId();
    }

    public /* synthetic */ UploadFileRequest(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public static /* synthetic */ UploadFileRequest copy$default(UploadFileRequest uploadFileRequest, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: com.amazon.geostudiogam.model.UploadFileRequest.copy.1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Builder builder) {
                    invoke2(builder);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Builder builder = new Builder(uploadFileRequest);
        block.invoke(builder);
        return builder.build();
    }

    public final UploadFileRequest copy(Function1<? super Builder, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Builder builder = new Builder(this);
        block.invoke(builder);
        return builder.build();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || UploadFileRequest.class != other.getClass()) {
            return false;
        }
        UploadFileRequest uploadFileRequest = (UploadFileRequest) other;
        if (!Intrinsics.areEqual(this.countryCode, uploadFileRequest.countryCode) || !Intrinsics.areEqual(this.dspShortCode, uploadFileRequest.dspShortCode)) {
            return false;
        }
        byte[] bArr = this.file;
        if (bArr != null) {
            byte[] bArr2 = uploadFileRequest.file;
            if (bArr2 == null || !Arrays.equals(bArr, bArr2)) {
                return false;
            }
        } else if (uploadFileRequest.file != null) {
            return false;
        }
        return Intrinsics.areEqual(this.fileName, uploadFileRequest.fileName) && Intrinsics.areEqual(this.providerId, uploadFileRequest.providerId) && Intrinsics.areEqual(this.queueId, uploadFileRequest.queueId);
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final String getDspShortCode() {
        return this.dspShortCode;
    }

    public final byte[] getFile() {
        return this.file;
    }

    public final String getFileName() {
        return this.fileName;
    }

    public final String getProviderId() {
        return this.providerId;
    }

    public final String getQueueId() {
        return this.queueId;
    }

    public int hashCode() {
        String str = this.countryCode;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.dspShortCode;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        byte[] bArr = this.file;
        int iHashCode3 = (iHashCode2 + (bArr != null ? Arrays.hashCode(bArr) : 0)) * 31;
        String str3 = this.fileName;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.providerId;
        int iHashCode5 = (iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.queueId;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("UploadFileRequest(");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "countryCode=", this.countryCode, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "dspShortCode=", this.dspShortCode, ",");
        sb.append("file=" + this.file + ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "fileName=", this.fileName, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "providerId=", this.providerId, ",");
        return AccessAttributeData$$ExternalSyntheticOutline0.m(sb, "queueId=", this.queueId, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
