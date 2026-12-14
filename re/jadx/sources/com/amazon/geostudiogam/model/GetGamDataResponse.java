package com.amazon.geostudiogam.model;

import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GetGamDataResponse.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0011\u0018\u0000  2\u00020\u0001:\u0002 !B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0013\u001a\u00020\u00002\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00110\u0010H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\bR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\bR\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001b\u0010\bR\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001d\u0010\bR\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0016\u001a\u0004\b\u001f\u0010\b\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\""}, d2 = {"Lcom/amazon/geostudiogam/model/GetGamDataResponse;", "", "Lcom/amazon/geostudiogam/model/GetGamDataResponse$Builder;", "builder", "<init>", "(Lcom/amazon/geostudiogam/model/GetGamDataResponse$Builder;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lkotlin/Function1;", "", "block", "copy", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/geostudiogam/model/GetGamDataResponse;", "canonicalAddress", "Ljava/lang/String;", "getCanonicalAddress", "id", "getId", "metadata", "getMetadata", "relationships", "getRelationships", "sourceAddress", "getSourceAddress", "Companion", "Builder", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class GetGamDataResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String canonicalAddress;
    private final String id;
    private final String metadata;
    private final String relationships;
    private final String sourceAddress;

    /* JADX INFO: compiled from: GetGamDataResponse.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0011\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\u0006J\b\u0010\u0019\u001a\u00020\u0005H\u0001J\r\u0010\u001a\u001a\u00020\u0000H\u0000¢\u0006\u0002\b\u001bR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u000f\u0010\fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\fR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\n\"\u0004\b\u0015\u0010\fR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\n\"\u0004\b\u0018\u0010\f¨\u0006\u001c"}, d2 = {"Lcom/amazon/geostudiogam/model/GetGamDataResponse$Builder;", "", "<init>", "()V", "x", "Lcom/amazon/geostudiogam/model/GetGamDataResponse;", "(Lcom/amazon/geostudiogam/model/GetGamDataResponse;)V", "canonicalAddress", "", "getCanonicalAddress", "()Ljava/lang/String;", "setCanonicalAddress", "(Ljava/lang/String;)V", "id", "getId", "setId", "metadata", "getMetadata", "setMetadata", "relationships", "getRelationships", "setRelationships", "sourceAddress", "getSourceAddress", "setSourceAddress", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "correctErrors", "correctErrors$GeoStudioGAMKotlinClient", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private String canonicalAddress;
        private String id;
        private String metadata;
        private String relationships;
        private String sourceAddress;

        public Builder() {
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Builder(GetGamDataResponse x2) {
            this();
            Intrinsics.checkNotNullParameter(x2, "x");
            this.canonicalAddress = x2.getCanonicalAddress();
            this.id = x2.getId();
            this.metadata = x2.getMetadata();
            this.relationships = x2.getRelationships();
            this.sourceAddress = x2.getSourceAddress();
        }

        public final GetGamDataResponse build() {
            return new GetGamDataResponse(this, null);
        }

        public final Builder correctErrors$GeoStudioGAMKotlinClient() {
            return this;
        }

        public final String getCanonicalAddress() {
            return this.canonicalAddress;
        }

        public final String getId() {
            return this.id;
        }

        public final String getMetadata() {
            return this.metadata;
        }

        public final String getRelationships() {
            return this.relationships;
        }

        public final String getSourceAddress() {
            return this.sourceAddress;
        }

        public final void setCanonicalAddress(String str) {
            this.canonicalAddress = str;
        }

        public final void setId(String str) {
            this.id = str;
        }

        public final void setMetadata(String str) {
            this.metadata = str;
        }

        public final void setRelationships(String str) {
            this.relationships = str;
        }

        public final void setSourceAddress(String str) {
            this.sourceAddress = str;
        }
    }

    /* JADX INFO: compiled from: GetGamDataResponse.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\t\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0086\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/geostudiogam/model/GetGamDataResponse$Companion;", "", "<init>", "()V", "Lkotlin/Function1;", "Lcom/amazon/geostudiogam/model/GetGamDataResponse$Builder;", "", "block", "Lcom/amazon/geostudiogam/model/GetGamDataResponse;", "invoke", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/geostudiogam/model/GetGamDataResponse;", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final GetGamDataResponse invoke(Function1<? super Builder, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            Builder builder = new Builder();
            block.invoke(builder);
            return builder.build();
        }
    }

    private GetGamDataResponse(Builder builder) {
        this.canonicalAddress = builder.getCanonicalAddress();
        this.id = builder.getId();
        this.metadata = builder.getMetadata();
        this.relationships = builder.getRelationships();
        this.sourceAddress = builder.getSourceAddress();
    }

    public /* synthetic */ GetGamDataResponse(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public static /* synthetic */ GetGamDataResponse copy$default(GetGamDataResponse getGamDataResponse, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: com.amazon.geostudiogam.model.GetGamDataResponse.copy.1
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
        Builder builder = new Builder(getGamDataResponse);
        block.invoke(builder);
        return builder.build();
    }

    public final GetGamDataResponse copy(Function1<? super Builder, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Builder builder = new Builder(this);
        block.invoke(builder);
        return builder.build();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || GetGamDataResponse.class != other.getClass()) {
            return false;
        }
        GetGamDataResponse getGamDataResponse = (GetGamDataResponse) other;
        return Intrinsics.areEqual(this.canonicalAddress, getGamDataResponse.canonicalAddress) && Intrinsics.areEqual(this.id, getGamDataResponse.id) && Intrinsics.areEqual(this.metadata, getGamDataResponse.metadata) && Intrinsics.areEqual(this.relationships, getGamDataResponse.relationships) && Intrinsics.areEqual(this.sourceAddress, getGamDataResponse.sourceAddress);
    }

    public final String getCanonicalAddress() {
        return this.canonicalAddress;
    }

    public final String getId() {
        return this.id;
    }

    public final String getMetadata() {
        return this.metadata;
    }

    public final String getRelationships() {
        return this.relationships;
    }

    public final String getSourceAddress() {
        return this.sourceAddress;
    }

    public int hashCode() {
        String str = this.canonicalAddress;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.id;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.metadata;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.relationships;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.sourceAddress;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("GetGamDataResponse(");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "canonicalAddress=", this.canonicalAddress, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "id=", this.id, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "metadata=", this.metadata, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "relationships=", this.relationships, ",");
        return AccessAttributeData$$ExternalSyntheticOutline0.m(sb, "sourceAddress=", this.sourceAddress, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
