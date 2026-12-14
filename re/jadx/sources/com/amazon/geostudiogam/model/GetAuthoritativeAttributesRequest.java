package com.amazon.geostudiogam.model;

import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.geostudio.models.RabbitGeoStudioLaunchContext;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GetAuthoritativeAttributesRequest.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0002\u001d\u001eB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0013\u001a\u00020\u00002\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00110\u0010H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\bR\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u001f"}, d2 = {"Lcom/amazon/geostudiogam/model/GetAuthoritativeAttributesRequest;", "", "Lcom/amazon/geostudiogam/model/GetAuthoritativeAttributesRequest$Builder;", "builder", "<init>", "(Lcom/amazon/geostudiogam/model/GetAuthoritativeAttributesRequest$Builder;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lkotlin/Function1;", "", "block", "copy", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/geostudiogam/model/GetAuthoritativeAttributesRequest;", RabbitGeoStudioLaunchContext.PARAM_ENTITY_ID, "Ljava/lang/String;", "getEntityId", "Lcom/amazon/geostudiogam/model/NodeType;", "entityType", "Lcom/amazon/geostudiogam/model/NodeType;", "getEntityType", "()Lcom/amazon/geostudiogam/model/NodeType;", "Companion", "Builder", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class GetAuthoritativeAttributesRequest {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String entityId;
    private final NodeType entityType;

    /* JADX INFO: compiled from: GetAuthoritativeAttributesRequest.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0011\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\u0006J\b\u0010\u0013\u001a\u00020\u0005H\u0001J\r\u0010\u0014\u001a\u00020\u0000H\u0000¢\u0006\u0002\b\u0015R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/amazon/geostudiogam/model/GetAuthoritativeAttributesRequest$Builder;", "", "<init>", "()V", "x", "Lcom/amazon/geostudiogam/model/GetAuthoritativeAttributesRequest;", "(Lcom/amazon/geostudiogam/model/GetAuthoritativeAttributesRequest;)V", RabbitGeoStudioLaunchContext.PARAM_ENTITY_ID, "", "getEntityId", "()Ljava/lang/String;", "setEntityId", "(Ljava/lang/String;)V", "entityType", "Lcom/amazon/geostudiogam/model/NodeType;", "getEntityType", "()Lcom/amazon/geostudiogam/model/NodeType;", "setEntityType", "(Lcom/amazon/geostudiogam/model/NodeType;)V", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "correctErrors", "correctErrors$GeoStudioGAMKotlinClient", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private String entityId;
        private NodeType entityType;

        public Builder() {
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Builder(GetAuthoritativeAttributesRequest x2) {
            this();
            Intrinsics.checkNotNullParameter(x2, "x");
            this.entityId = x2.getEntityId();
            this.entityType = x2.getEntityType();
        }

        public final GetAuthoritativeAttributesRequest build() {
            return new GetAuthoritativeAttributesRequest(this, null);
        }

        public final Builder correctErrors$GeoStudioGAMKotlinClient() {
            return this;
        }

        public final String getEntityId() {
            return this.entityId;
        }

        public final NodeType getEntityType() {
            return this.entityType;
        }

        public final void setEntityId(String str) {
            this.entityId = str;
        }

        public final void setEntityType(NodeType nodeType) {
            this.entityType = nodeType;
        }
    }

    /* JADX INFO: compiled from: GetAuthoritativeAttributesRequest.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\t\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0086\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/geostudiogam/model/GetAuthoritativeAttributesRequest$Companion;", "", "<init>", "()V", "Lkotlin/Function1;", "Lcom/amazon/geostudiogam/model/GetAuthoritativeAttributesRequest$Builder;", "", "block", "Lcom/amazon/geostudiogam/model/GetAuthoritativeAttributesRequest;", "invoke", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/geostudiogam/model/GetAuthoritativeAttributesRequest;", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final GetAuthoritativeAttributesRequest invoke(Function1<? super Builder, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            Builder builder = new Builder();
            block.invoke(builder);
            return builder.build();
        }
    }

    private GetAuthoritativeAttributesRequest(Builder builder) {
        this.entityId = builder.getEntityId();
        this.entityType = builder.getEntityType();
    }

    public /* synthetic */ GetAuthoritativeAttributesRequest(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public static /* synthetic */ GetAuthoritativeAttributesRequest copy$default(GetAuthoritativeAttributesRequest getAuthoritativeAttributesRequest, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: com.amazon.geostudiogam.model.GetAuthoritativeAttributesRequest.copy.1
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
        Builder builder = new Builder(getAuthoritativeAttributesRequest);
        block.invoke(builder);
        return builder.build();
    }

    public final GetAuthoritativeAttributesRequest copy(Function1<? super Builder, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Builder builder = new Builder(this);
        block.invoke(builder);
        return builder.build();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || GetAuthoritativeAttributesRequest.class != other.getClass()) {
            return false;
        }
        GetAuthoritativeAttributesRequest getAuthoritativeAttributesRequest = (GetAuthoritativeAttributesRequest) other;
        return Intrinsics.areEqual(this.entityId, getAuthoritativeAttributesRequest.entityId) && Intrinsics.areEqual(this.entityType, getAuthoritativeAttributesRequest.entityType);
    }

    public final String getEntityId() {
        return this.entityId;
    }

    public final NodeType getEntityType() {
        return this.entityType;
    }

    public int hashCode() {
        String str = this.entityId;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        NodeType nodeType = this.entityType;
        return iHashCode + (nodeType != null ? nodeType.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("GetAuthoritativeAttributesRequest(");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "entityId=", this.entityId, ",");
        sb.append("entityType=" + this.entityType);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
