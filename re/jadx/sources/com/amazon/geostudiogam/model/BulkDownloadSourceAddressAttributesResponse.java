package com.amazon.geostudiogam.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BulkDownloadSourceAddressAttributesResponse.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0002\u001a\u001bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0013\u001a\u00020\u00002\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00110\u0010H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u001c"}, d2 = {"Lcom/amazon/geostudiogam/model/BulkDownloadSourceAddressAttributesResponse;", "", "Lcom/amazon/geostudiogam/model/BulkDownloadSourceAddressAttributesResponse$Builder;", "builder", "<init>", "(Lcom/amazon/geostudiogam/model/BulkDownloadSourceAddressAttributesResponse$Builder;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lkotlin/Function1;", "", "block", "copy", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/geostudiogam/model/BulkDownloadSourceAddressAttributesResponse;", "", "file", "[B", "getFile", "()[B", "Companion", "Builder", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BulkDownloadSourceAddressAttributesResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final byte[] file;

    /* JADX INFO: compiled from: BulkDownloadSourceAddressAttributesResponse.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0011\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\u0006J\b\u0010\r\u001a\u00020\u0005H\u0001J\r\u0010\u000e\u001a\u00020\u0000H\u0000¢\u0006\u0002\b\u000fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/amazon/geostudiogam/model/BulkDownloadSourceAddressAttributesResponse$Builder;", "", "<init>", "()V", "x", "Lcom/amazon/geostudiogam/model/BulkDownloadSourceAddressAttributesResponse;", "(Lcom/amazon/geostudiogam/model/BulkDownloadSourceAddressAttributesResponse;)V", "file", "", "getFile", "()[B", "setFile", "([B)V", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "correctErrors", "correctErrors$GeoStudioGAMKotlinClient", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private byte[] file;

        public Builder() {
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Builder(BulkDownloadSourceAddressAttributesResponse x2) {
            this();
            Intrinsics.checkNotNullParameter(x2, "x");
            this.file = x2.getFile();
        }

        public final BulkDownloadSourceAddressAttributesResponse build() {
            return new BulkDownloadSourceAddressAttributesResponse(this, null);
        }

        public final Builder correctErrors$GeoStudioGAMKotlinClient() {
            return this;
        }

        public final byte[] getFile() {
            return this.file;
        }

        public final void setFile(byte[] bArr) {
            this.file = bArr;
        }
    }

    /* JADX INFO: compiled from: BulkDownloadSourceAddressAttributesResponse.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\t\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0086\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/geostudiogam/model/BulkDownloadSourceAddressAttributesResponse$Companion;", "", "<init>", "()V", "Lkotlin/Function1;", "Lcom/amazon/geostudiogam/model/BulkDownloadSourceAddressAttributesResponse$Builder;", "", "block", "Lcom/amazon/geostudiogam/model/BulkDownloadSourceAddressAttributesResponse;", "invoke", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/geostudiogam/model/BulkDownloadSourceAddressAttributesResponse;", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final BulkDownloadSourceAddressAttributesResponse invoke(Function1<? super Builder, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            Builder builder = new Builder();
            block.invoke(builder);
            return builder.build();
        }
    }

    private BulkDownloadSourceAddressAttributesResponse(Builder builder) {
        this.file = builder.getFile();
    }

    public /* synthetic */ BulkDownloadSourceAddressAttributesResponse(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public static /* synthetic */ BulkDownloadSourceAddressAttributesResponse copy$default(BulkDownloadSourceAddressAttributesResponse bulkDownloadSourceAddressAttributesResponse, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: com.amazon.geostudiogam.model.BulkDownloadSourceAddressAttributesResponse.copy.1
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
        Builder builder = new Builder(bulkDownloadSourceAddressAttributesResponse);
        block.invoke(builder);
        return builder.build();
    }

    public final BulkDownloadSourceAddressAttributesResponse copy(Function1<? super Builder, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Builder builder = new Builder(this);
        block.invoke(builder);
        return builder.build();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || BulkDownloadSourceAddressAttributesResponse.class != other.getClass()) {
            return false;
        }
        BulkDownloadSourceAddressAttributesResponse bulkDownloadSourceAddressAttributesResponse = (BulkDownloadSourceAddressAttributesResponse) other;
        byte[] bArr = this.file;
        if (bArr != null) {
            byte[] bArr2 = bulkDownloadSourceAddressAttributesResponse.file;
            if (bArr2 == null || !Arrays.equals(bArr, bArr2)) {
                return false;
            }
        } else if (bulkDownloadSourceAddressAttributesResponse.file != null) {
            return false;
        }
        return true;
    }

    public final byte[] getFile() {
        return this.file;
    }

    public int hashCode() {
        byte[] bArr = this.file;
        if (bArr != null) {
            return Arrays.hashCode(bArr);
        }
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("BulkDownloadSourceAddressAttributesResponse(");
        sb.append("file=" + this.file);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
