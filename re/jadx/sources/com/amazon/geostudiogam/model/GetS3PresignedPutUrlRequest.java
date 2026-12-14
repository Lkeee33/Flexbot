package com.amazon.geostudiogam.model;

import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GetS3PresignedPutUrlRequest.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u000b\u0018\u0000 !2\u00020\u0001:\u0002!\"B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0013\u001a\u00020\u00002\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00110\u0010H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\bR\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0016\u001a\u0004\b\u001e\u0010\bR\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0016\u001a\u0004\b \u0010\b\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006#"}, d2 = {"Lcom/amazon/geostudiogam/model/GetS3PresignedPutUrlRequest;", "", "Lcom/amazon/geostudiogam/model/GetS3PresignedPutUrlRequest$Builder;", "builder", "<init>", "(Lcom/amazon/geostudiogam/model/GetS3PresignedPutUrlRequest$Builder;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lkotlin/Function1;", "", "block", "copy", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/geostudiogam/model/GetS3PresignedPutUrlRequest;", "bucketName", "Ljava/lang/String;", "getBucketName", "", "durationMinutes", "Ljava/lang/Long;", "getDurationMinutes", "()Ljava/lang/Long;", "fileName", "getFileName", "prefix", "getPrefix", "Companion", "Builder", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class GetS3PresignedPutUrlRequest {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String bucketName;
    private final Long durationMinutes;
    private final String fileName;
    private final String prefix;

    /* JADX INFO: compiled from: GetS3PresignedPutUrlRequest.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0011\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\u0006J\b\u0010\u001a\u001a\u00020\u0005H\u0001J\r\u0010\u001b\u001a\u00020\u0000H\u0000¢\u0006\u0002\b\u001cR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0013\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\n\"\u0004\b\u0016\u0010\fR\u001c\u0010\u0017\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\n\"\u0004\b\u0019\u0010\f¨\u0006\u001d"}, d2 = {"Lcom/amazon/geostudiogam/model/GetS3PresignedPutUrlRequest$Builder;", "", "<init>", "()V", "x", "Lcom/amazon/geostudiogam/model/GetS3PresignedPutUrlRequest;", "(Lcom/amazon/geostudiogam/model/GetS3PresignedPutUrlRequest;)V", "bucketName", "", "getBucketName", "()Ljava/lang/String;", "setBucketName", "(Ljava/lang/String;)V", "durationMinutes", "", "getDurationMinutes", "()Ljava/lang/Long;", "setDurationMinutes", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "fileName", "getFileName", "setFileName", "prefix", "getPrefix", "setPrefix", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "correctErrors", "correctErrors$GeoStudioGAMKotlinClient", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private String bucketName;
        private Long durationMinutes;
        private String fileName;
        private String prefix;

        public Builder() {
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Builder(GetS3PresignedPutUrlRequest x2) {
            this();
            Intrinsics.checkNotNullParameter(x2, "x");
            this.bucketName = x2.getBucketName();
            this.durationMinutes = x2.getDurationMinutes();
            this.fileName = x2.getFileName();
            this.prefix = x2.getPrefix();
        }

        public final GetS3PresignedPutUrlRequest build() {
            return new GetS3PresignedPutUrlRequest(this, null);
        }

        public final Builder correctErrors$GeoStudioGAMKotlinClient() {
            return this;
        }

        public final String getBucketName() {
            return this.bucketName;
        }

        public final Long getDurationMinutes() {
            return this.durationMinutes;
        }

        public final String getFileName() {
            return this.fileName;
        }

        public final String getPrefix() {
            return this.prefix;
        }

        public final void setBucketName(String str) {
            this.bucketName = str;
        }

        public final void setDurationMinutes(Long l2) {
            this.durationMinutes = l2;
        }

        public final void setFileName(String str) {
            this.fileName = str;
        }

        public final void setPrefix(String str) {
            this.prefix = str;
        }
    }

    /* JADX INFO: compiled from: GetS3PresignedPutUrlRequest.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\t\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0086\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/geostudiogam/model/GetS3PresignedPutUrlRequest$Companion;", "", "<init>", "()V", "Lkotlin/Function1;", "Lcom/amazon/geostudiogam/model/GetS3PresignedPutUrlRequest$Builder;", "", "block", "Lcom/amazon/geostudiogam/model/GetS3PresignedPutUrlRequest;", "invoke", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/geostudiogam/model/GetS3PresignedPutUrlRequest;", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final GetS3PresignedPutUrlRequest invoke(Function1<? super Builder, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            Builder builder = new Builder();
            block.invoke(builder);
            return builder.build();
        }
    }

    private GetS3PresignedPutUrlRequest(Builder builder) {
        this.bucketName = builder.getBucketName();
        this.durationMinutes = builder.getDurationMinutes();
        this.fileName = builder.getFileName();
        this.prefix = builder.getPrefix();
    }

    public /* synthetic */ GetS3PresignedPutUrlRequest(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public static /* synthetic */ GetS3PresignedPutUrlRequest copy$default(GetS3PresignedPutUrlRequest getS3PresignedPutUrlRequest, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: com.amazon.geostudiogam.model.GetS3PresignedPutUrlRequest.copy.1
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
        Builder builder = new Builder(getS3PresignedPutUrlRequest);
        block.invoke(builder);
        return builder.build();
    }

    public final GetS3PresignedPutUrlRequest copy(Function1<? super Builder, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Builder builder = new Builder(this);
        block.invoke(builder);
        return builder.build();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || GetS3PresignedPutUrlRequest.class != other.getClass()) {
            return false;
        }
        GetS3PresignedPutUrlRequest getS3PresignedPutUrlRequest = (GetS3PresignedPutUrlRequest) other;
        return Intrinsics.areEqual(this.bucketName, getS3PresignedPutUrlRequest.bucketName) && Intrinsics.areEqual(this.durationMinutes, getS3PresignedPutUrlRequest.durationMinutes) && Intrinsics.areEqual(this.fileName, getS3PresignedPutUrlRequest.fileName) && Intrinsics.areEqual(this.prefix, getS3PresignedPutUrlRequest.prefix);
    }

    public final String getBucketName() {
        return this.bucketName;
    }

    public final Long getDurationMinutes() {
        return this.durationMinutes;
    }

    public final String getFileName() {
        return this.fileName;
    }

    public final String getPrefix() {
        return this.prefix;
    }

    public int hashCode() {
        String str = this.bucketName;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        Long l2 = this.durationMinutes;
        int iHashCode2 = (iHashCode + (l2 != null ? Long.hashCode(l2.longValue()) : 0)) * 31;
        String str2 = this.fileName;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.prefix;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("GetS3PresignedPutUrlRequest(");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "bucketName=", this.bucketName, ",");
        sb.append("durationMinutes=" + this.durationMinutes + ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "fileName=", this.fileName, ",");
        return AccessAttributeData$$ExternalSyntheticOutline0.m(sb, "prefix=", this.prefix, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
