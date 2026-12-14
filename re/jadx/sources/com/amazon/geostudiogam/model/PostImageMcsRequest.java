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

/* JADX INFO: compiled from: PostImageMcsRequest.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0002\b\n\n\u0002\u0010\u0006\n\u0002\b\u000b\u0018\u0000 ,2\u00020\u0001:\u0002,-B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0013\u001a\u00020\u00002\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00110\u0010H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\bR\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0016\u001a\u0004\b\u001e\u0010\bR\u0019\u0010\u001f\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010$\u001a\u0004\u0018\u00010#8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010(\u001a\u0004\u0018\u00010#8\u0006¢\u0006\f\n\u0004\b(\u0010%\u001a\u0004\b)\u0010'R\u0019\u0010*\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b*\u0010 \u001a\u0004\b+\u0010\"\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006."}, d2 = {"Lcom/amazon/geostudiogam/model/PostImageMcsRequest;", "", "Lcom/amazon/geostudiogam/model/PostImageMcsRequest$Builder;", "builder", "<init>", "(Lcom/amazon/geostudiogam/model/PostImageMcsRequest$Builder;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lkotlin/Function1;", "", "block", "copy", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/geostudiogam/model/PostImageMcsRequest;", "deviceId", "Ljava/lang/String;", "getDeviceId", "", "file", "[B", "getFile", "()[B", "fileName", "getFileName", "height", "Ljava/lang/Integer;", "getHeight", "()Ljava/lang/Integer;", "", "lat", "Ljava/lang/Double;", "getLat", "()Ljava/lang/Double;", "lng", "getLng", "width", "getWidth", "Companion", "Builder", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PostImageMcsRequest {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String deviceId;
    private final byte[] file;
    private final String fileName;
    private final Integer height;
    private final Double lat;
    private final Double lng;
    private final Integer width;

    /* JADX INFO: compiled from: PostImageMcsRequest.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0011\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\u0006J\b\u0010*\u001a\u00020\u0005H\u0001J\r\u0010+\u001a\u00020\u0000H\u0000¢\u0006\u0002\b,R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\n\"\u0004\b\u0015\u0010\fR\u001e\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001e\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0086\u000e¢\u0006\u0010\n\u0002\u0010#\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001e\u0010$\u001a\u0004\u0018\u00010\u001eX\u0086\u000e¢\u0006\u0010\n\u0002\u0010#\u001a\u0004\b%\u0010 \"\u0004\b&\u0010\"R\u001e\u0010'\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b(\u0010\u0019\"\u0004\b)\u0010\u001b¨\u0006-"}, d2 = {"Lcom/amazon/geostudiogam/model/PostImageMcsRequest$Builder;", "", "<init>", "()V", "x", "Lcom/amazon/geostudiogam/model/PostImageMcsRequest;", "(Lcom/amazon/geostudiogam/model/PostImageMcsRequest;)V", "deviceId", "", "getDeviceId", "()Ljava/lang/String;", "setDeviceId", "(Ljava/lang/String;)V", "file", "", "getFile", "()[B", "setFile", "([B)V", "fileName", "getFileName", "setFileName", "height", "", "getHeight", "()Ljava/lang/Integer;", "setHeight", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "lat", "", "getLat", "()Ljava/lang/Double;", "setLat", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "lng", "getLng", "setLng", "width", "getWidth", "setWidth", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "correctErrors", "correctErrors$GeoStudioGAMKotlinClient", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private String deviceId;
        private byte[] file;
        private String fileName;
        private Integer height;
        private Double lat;
        private Double lng;
        private Integer width;

        public Builder() {
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Builder(PostImageMcsRequest x2) {
            this();
            Intrinsics.checkNotNullParameter(x2, "x");
            this.deviceId = x2.getDeviceId();
            this.file = x2.getFile();
            this.fileName = x2.getFileName();
            this.height = x2.getHeight();
            this.lat = x2.getLat();
            this.lng = x2.getLng();
            this.width = x2.getWidth();
        }

        public final PostImageMcsRequest build() {
            return new PostImageMcsRequest(this, null);
        }

        public final Builder correctErrors$GeoStudioGAMKotlinClient() {
            return this;
        }

        public final String getDeviceId() {
            return this.deviceId;
        }

        public final byte[] getFile() {
            return this.file;
        }

        public final String getFileName() {
            return this.fileName;
        }

        public final Integer getHeight() {
            return this.height;
        }

        public final Double getLat() {
            return this.lat;
        }

        public final Double getLng() {
            return this.lng;
        }

        public final Integer getWidth() {
            return this.width;
        }

        public final void setDeviceId(String str) {
            this.deviceId = str;
        }

        public final void setFile(byte[] bArr) {
            this.file = bArr;
        }

        public final void setFileName(String str) {
            this.fileName = str;
        }

        public final void setHeight(Integer num) {
            this.height = num;
        }

        public final void setLat(Double d2) {
            this.lat = d2;
        }

        public final void setLng(Double d2) {
            this.lng = d2;
        }

        public final void setWidth(Integer num) {
            this.width = num;
        }
    }

    /* JADX INFO: compiled from: PostImageMcsRequest.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\t\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0086\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/geostudiogam/model/PostImageMcsRequest$Companion;", "", "<init>", "()V", "Lkotlin/Function1;", "Lcom/amazon/geostudiogam/model/PostImageMcsRequest$Builder;", "", "block", "Lcom/amazon/geostudiogam/model/PostImageMcsRequest;", "invoke", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/geostudiogam/model/PostImageMcsRequest;", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final PostImageMcsRequest invoke(Function1<? super Builder, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            Builder builder = new Builder();
            block.invoke(builder);
            return builder.build();
        }
    }

    private PostImageMcsRequest(Builder builder) {
        this.deviceId = builder.getDeviceId();
        this.file = builder.getFile();
        this.fileName = builder.getFileName();
        this.height = builder.getHeight();
        this.lat = builder.getLat();
        this.lng = builder.getLng();
        this.width = builder.getWidth();
    }

    public /* synthetic */ PostImageMcsRequest(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public static /* synthetic */ PostImageMcsRequest copy$default(PostImageMcsRequest postImageMcsRequest, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: com.amazon.geostudiogam.model.PostImageMcsRequest.copy.1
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
        Builder builder = new Builder(postImageMcsRequest);
        block.invoke(builder);
        return builder.build();
    }

    public final PostImageMcsRequest copy(Function1<? super Builder, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Builder builder = new Builder(this);
        block.invoke(builder);
        return builder.build();
    }

    public boolean equals(Object other) {
        boolean zEquals;
        boolean zEquals2;
        if (this == other) {
            return true;
        }
        if (other == null || PostImageMcsRequest.class != other.getClass()) {
            return false;
        }
        PostImageMcsRequest postImageMcsRequest = (PostImageMcsRequest) other;
        if (!Intrinsics.areEqual(this.deviceId, postImageMcsRequest.deviceId)) {
            return false;
        }
        byte[] bArr = this.file;
        if (bArr != null) {
            byte[] bArr2 = postImageMcsRequest.file;
            if (bArr2 == null || !Arrays.equals(bArr, bArr2)) {
                return false;
            }
        } else if (postImageMcsRequest.file != null) {
            return false;
        }
        if (!Intrinsics.areEqual(this.fileName, postImageMcsRequest.fileName) || !Intrinsics.areEqual(this.height, postImageMcsRequest.height)) {
            return false;
        }
        Double d2 = this.lat;
        if (d2 != null) {
            zEquals = d2.equals(postImageMcsRequest.lat);
        } else {
            zEquals = postImageMcsRequest.lat == null;
        }
        if (!zEquals) {
            return false;
        }
        Double d3 = this.lng;
        if (d3 != null) {
            zEquals2 = d3.equals(postImageMcsRequest.lng);
        } else {
            zEquals2 = postImageMcsRequest.lng == null;
        }
        return zEquals2 && Intrinsics.areEqual(this.width, postImageMcsRequest.width);
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final byte[] getFile() {
        return this.file;
    }

    public final String getFileName() {
        return this.fileName;
    }

    public final Integer getHeight() {
        return this.height;
    }

    public final Double getLat() {
        return this.lat;
    }

    public final Double getLng() {
        return this.lng;
    }

    public final Integer getWidth() {
        return this.width;
    }

    public int hashCode() {
        String str = this.deviceId;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        byte[] bArr = this.file;
        int iHashCode2 = (iHashCode + (bArr != null ? Arrays.hashCode(bArr) : 0)) * 31;
        String str2 = this.fileName;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        Integer num = this.height;
        int iIntValue = (iHashCode3 + (num != null ? num.intValue() : 0)) * 31;
        Double d2 = this.lat;
        int iHashCode4 = (iIntValue + (d2 != null ? Double.hashCode(d2.doubleValue()) : 0)) * 31;
        Double d3 = this.lng;
        int iHashCode5 = (iHashCode4 + (d3 != null ? Double.hashCode(d3.doubleValue()) : 0)) * 31;
        Integer num2 = this.width;
        return iHashCode5 + (num2 != null ? num2.intValue() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("PostImageMcsRequest(");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "deviceId=", this.deviceId, ",");
        sb.append("file=" + this.file + ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "fileName=", this.fileName, ",");
        AddressSuggestion$$ExternalSyntheticOutline1.m("height=", this.height, ",", sb);
        sb.append("lat=" + this.lat + ",");
        sb.append("lng=" + this.lng + ",");
        sb.append("width=" + this.width);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
