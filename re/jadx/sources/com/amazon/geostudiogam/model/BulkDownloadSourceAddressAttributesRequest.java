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

/* JADX INFO: compiled from: BulkDownloadSourceAddressAttributesRequest.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\f\u0018\u0000 \u001f2\u00020\u0001:\u0002\u001f B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0013\u001a\u00020\u00002\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00110\u0010H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\bR\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001e\u0010\b\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006!"}, d2 = {"Lcom/amazon/geostudiogam/model/BulkDownloadSourceAddressAttributesRequest;", "", "Lcom/amazon/geostudiogam/model/BulkDownloadSourceAddressAttributesRequest$Builder;", "builder", "<init>", "(Lcom/amazon/geostudiogam/model/BulkDownloadSourceAddressAttributesRequest$Builder;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lkotlin/Function1;", "", "block", "copy", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/geostudiogam/model/BulkDownloadSourceAddressAttributesRequest;", "", "fileBinary", "[B", "getFileBinary", "()[B", "fileName", "Ljava/lang/String;", "getFileName", "idType", "getIdType", "Companion", "Builder", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BulkDownloadSourceAddressAttributesRequest {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final byte[] fileBinary;
    private final String fileName;
    private final String idType;

    /* JADX INFO: compiled from: BulkDownloadSourceAddressAttributesRequest.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0011\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\u0006J\b\u0010\u0016\u001a\u00020\u0005H\u0001J\r\u0010\u0017\u001a\u00020\u0000H\u0000¢\u0006\u0002\b\u0018R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012¨\u0006\u0019"}, d2 = {"Lcom/amazon/geostudiogam/model/BulkDownloadSourceAddressAttributesRequest$Builder;", "", "<init>", "()V", "x", "Lcom/amazon/geostudiogam/model/BulkDownloadSourceAddressAttributesRequest;", "(Lcom/amazon/geostudiogam/model/BulkDownloadSourceAddressAttributesRequest;)V", "fileBinary", "", "getFileBinary", "()[B", "setFileBinary", "([B)V", "fileName", "", "getFileName", "()Ljava/lang/String;", "setFileName", "(Ljava/lang/String;)V", "idType", "getIdType", "setIdType", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "correctErrors", "correctErrors$GeoStudioGAMKotlinClient", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private byte[] fileBinary;
        private String fileName;
        private String idType;

        public Builder() {
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Builder(BulkDownloadSourceAddressAttributesRequest x2) {
            this();
            Intrinsics.checkNotNullParameter(x2, "x");
            this.fileBinary = x2.getFileBinary();
            this.fileName = x2.getFileName();
            this.idType = x2.getIdType();
        }

        public final BulkDownloadSourceAddressAttributesRequest build() {
            return new BulkDownloadSourceAddressAttributesRequest(this, null);
        }

        public final Builder correctErrors$GeoStudioGAMKotlinClient() {
            return this;
        }

        public final byte[] getFileBinary() {
            return this.fileBinary;
        }

        public final String getFileName() {
            return this.fileName;
        }

        public final String getIdType() {
            return this.idType;
        }

        public final void setFileBinary(byte[] bArr) {
            this.fileBinary = bArr;
        }

        public final void setFileName(String str) {
            this.fileName = str;
        }

        public final void setIdType(String str) {
            this.idType = str;
        }
    }

    /* JADX INFO: compiled from: BulkDownloadSourceAddressAttributesRequest.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\t\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0086\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/geostudiogam/model/BulkDownloadSourceAddressAttributesRequest$Companion;", "", "<init>", "()V", "Lkotlin/Function1;", "Lcom/amazon/geostudiogam/model/BulkDownloadSourceAddressAttributesRequest$Builder;", "", "block", "Lcom/amazon/geostudiogam/model/BulkDownloadSourceAddressAttributesRequest;", "invoke", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/geostudiogam/model/BulkDownloadSourceAddressAttributesRequest;", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final BulkDownloadSourceAddressAttributesRequest invoke(Function1<? super Builder, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            Builder builder = new Builder();
            block.invoke(builder);
            return builder.build();
        }
    }

    private BulkDownloadSourceAddressAttributesRequest(Builder builder) {
        this.fileBinary = builder.getFileBinary();
        this.fileName = builder.getFileName();
        this.idType = builder.getIdType();
    }

    public /* synthetic */ BulkDownloadSourceAddressAttributesRequest(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public static /* synthetic */ BulkDownloadSourceAddressAttributesRequest copy$default(BulkDownloadSourceAddressAttributesRequest bulkDownloadSourceAddressAttributesRequest, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: com.amazon.geostudiogam.model.BulkDownloadSourceAddressAttributesRequest.copy.1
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
        Builder builder = new Builder(bulkDownloadSourceAddressAttributesRequest);
        block.invoke(builder);
        return builder.build();
    }

    public final BulkDownloadSourceAddressAttributesRequest copy(Function1<? super Builder, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Builder builder = new Builder(this);
        block.invoke(builder);
        return builder.build();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || BulkDownloadSourceAddressAttributesRequest.class != other.getClass()) {
            return false;
        }
        BulkDownloadSourceAddressAttributesRequest bulkDownloadSourceAddressAttributesRequest = (BulkDownloadSourceAddressAttributesRequest) other;
        byte[] bArr = this.fileBinary;
        if (bArr != null) {
            byte[] bArr2 = bulkDownloadSourceAddressAttributesRequest.fileBinary;
            if (bArr2 == null || !Arrays.equals(bArr, bArr2)) {
                return false;
            }
        } else if (bulkDownloadSourceAddressAttributesRequest.fileBinary != null) {
            return false;
        }
        return Intrinsics.areEqual(this.fileName, bulkDownloadSourceAddressAttributesRequest.fileName) && Intrinsics.areEqual(this.idType, bulkDownloadSourceAddressAttributesRequest.idType);
    }

    public final byte[] getFileBinary() {
        return this.fileBinary;
    }

    public final String getFileName() {
        return this.fileName;
    }

    public final String getIdType() {
        return this.idType;
    }

    public int hashCode() {
        byte[] bArr = this.fileBinary;
        int iHashCode = (bArr != null ? Arrays.hashCode(bArr) : 0) * 31;
        String str = this.fileName;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.idType;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("BulkDownloadSourceAddressAttributesRequest(");
        sb.append("fileBinary=" + this.fileBinary + ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "fileName=", this.fileName, ",");
        return AccessAttributeData$$ExternalSyntheticOutline0.m(sb, "idType=", this.idType, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
