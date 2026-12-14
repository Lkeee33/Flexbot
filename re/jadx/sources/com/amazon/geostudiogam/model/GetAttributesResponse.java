package com.amazon.geostudiogam.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GetAttributesResponse.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001e\u001fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0013\u001a\u00020\u00002\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00110\u0010H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006 "}, d2 = {"Lcom/amazon/geostudiogam/model/GetAttributesResponse;", "", "Lcom/amazon/geostudiogam/model/GetAttributesResponse$Builder;", "builder", "<init>", "(Lcom/amazon/geostudiogam/model/GetAttributesResponse$Builder;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lkotlin/Function1;", "", "block", "copy", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/geostudiogam/model/GetAttributesResponse;", "Lcom/amazon/geostudiogam/model/NodeAttribute;", "building", "Lcom/amazon/geostudiogam/model/NodeAttribute;", "getBuilding", "()Lcom/amazon/geostudiogam/model/NodeAttribute;", "customer", "getCustomer", "unit", "getUnit", "Companion", "Builder", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class GetAttributesResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final NodeAttribute building;
    private final NodeAttribute customer;
    private final NodeAttribute unit;

    /* JADX INFO: compiled from: GetAttributesResponse.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0011\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\r\u001a\u00020\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u000f\u001a\u00020\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0004\b\u000f\u0010\u000eJ!\u0010\u0010\u001a\u00020\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0004\b\u0010\u0010\u000eJ\u000f\u0010\u0013\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0011\u0010\u0012R$\u0010\r\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R$\u0010\u000f\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0015\u001a\u0004\b\u001a\u0010\u0017\"\u0004\b\u001b\u0010\u0019R$\u0010\u0010\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0015\u001a\u0004\b\u001c\u0010\u0017\"\u0004\b\u001d\u0010\u0019¨\u0006\u001e"}, d2 = {"Lcom/amazon/geostudiogam/model/GetAttributesResponse$Builder;", "", "<init>", "()V", "Lcom/amazon/geostudiogam/model/GetAttributesResponse;", "x", "(Lcom/amazon/geostudiogam/model/GetAttributesResponse;)V", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "()Lcom/amazon/geostudiogam/model/GetAttributesResponse;", "Lkotlin/Function1;", "Lcom/amazon/geostudiogam/model/NodeAttribute$Builder;", "", "block", "building", "(Lkotlin/jvm/functions/Function1;)V", "customer", "unit", "correctErrors$GeoStudioGAMKotlinClient", "()Lcom/amazon/geostudiogam/model/GetAttributesResponse$Builder;", "correctErrors", "Lcom/amazon/geostudiogam/model/NodeAttribute;", "Lcom/amazon/geostudiogam/model/NodeAttribute;", "getBuilding", "()Lcom/amazon/geostudiogam/model/NodeAttribute;", "setBuilding", "(Lcom/amazon/geostudiogam/model/NodeAttribute;)V", "getCustomer", "setCustomer", "getUnit", "setUnit", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private NodeAttribute building;
        private NodeAttribute customer;
        private NodeAttribute unit;

        public Builder() {
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Builder(GetAttributesResponse x2) {
            this();
            Intrinsics.checkNotNullParameter(x2, "x");
            this.building = x2.getBuilding();
            this.customer = x2.getCustomer();
            this.unit = x2.getUnit();
        }

        public final GetAttributesResponse build() {
            return new GetAttributesResponse(this, null);
        }

        public final void building(Function1<? super NodeAttribute.Builder, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            this.building = GetAttributesResponseKt.comAmazonGeostudiogamModelNodeAttributeDslBuilderRef.invoke(block);
        }

        public final Builder correctErrors$GeoStudioGAMKotlinClient() {
            return this;
        }

        public final void customer(Function1<? super NodeAttribute.Builder, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            this.customer = GetAttributesResponseKt.comAmazonGeostudiogamModelNodeAttributeDslBuilderRef.invoke(block);
        }

        public final NodeAttribute getBuilding() {
            return this.building;
        }

        public final NodeAttribute getCustomer() {
            return this.customer;
        }

        public final NodeAttribute getUnit() {
            return this.unit;
        }

        public final void setBuilding(NodeAttribute nodeAttribute) {
            this.building = nodeAttribute;
        }

        public final void setCustomer(NodeAttribute nodeAttribute) {
            this.customer = nodeAttribute;
        }

        public final void setUnit(NodeAttribute nodeAttribute) {
            this.unit = nodeAttribute;
        }

        public final void unit(Function1<? super NodeAttribute.Builder, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            this.unit = GetAttributesResponseKt.comAmazonGeostudiogamModelNodeAttributeDslBuilderRef.invoke(block);
        }
    }

    /* JADX INFO: compiled from: GetAttributesResponse.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\t\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0086\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/geostudiogam/model/GetAttributesResponse$Companion;", "", "<init>", "()V", "Lkotlin/Function1;", "Lcom/amazon/geostudiogam/model/GetAttributesResponse$Builder;", "", "block", "Lcom/amazon/geostudiogam/model/GetAttributesResponse;", "invoke", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/geostudiogam/model/GetAttributesResponse;", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final GetAttributesResponse invoke(Function1<? super Builder, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            Builder builder = new Builder();
            block.invoke(builder);
            return builder.build();
        }
    }

    private GetAttributesResponse(Builder builder) {
        this.building = builder.getBuilding();
        this.customer = builder.getCustomer();
        this.unit = builder.getUnit();
    }

    public /* synthetic */ GetAttributesResponse(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public static /* synthetic */ GetAttributesResponse copy$default(GetAttributesResponse getAttributesResponse, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: com.amazon.geostudiogam.model.GetAttributesResponse.copy.1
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
        Builder builder = new Builder(getAttributesResponse);
        block.invoke(builder);
        return builder.build();
    }

    public final GetAttributesResponse copy(Function1<? super Builder, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Builder builder = new Builder(this);
        block.invoke(builder);
        return builder.build();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || GetAttributesResponse.class != other.getClass()) {
            return false;
        }
        GetAttributesResponse getAttributesResponse = (GetAttributesResponse) other;
        return Intrinsics.areEqual(this.building, getAttributesResponse.building) && Intrinsics.areEqual(this.customer, getAttributesResponse.customer) && Intrinsics.areEqual(this.unit, getAttributesResponse.unit);
    }

    public final NodeAttribute getBuilding() {
        return this.building;
    }

    public final NodeAttribute getCustomer() {
        return this.customer;
    }

    public final NodeAttribute getUnit() {
        return this.unit;
    }

    public int hashCode() {
        NodeAttribute nodeAttribute = this.building;
        int iHashCode = (nodeAttribute != null ? nodeAttribute.hashCode() : 0) * 31;
        NodeAttribute nodeAttribute2 = this.customer;
        int iHashCode2 = (iHashCode + (nodeAttribute2 != null ? nodeAttribute2.hashCode() : 0)) * 31;
        NodeAttribute nodeAttribute3 = this.unit;
        return iHashCode2 + (nodeAttribute3 != null ? nodeAttribute3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("GetAttributesResponse(");
        sb.append("building=" + this.building + ",");
        sb.append("customer=" + this.customer + ",");
        sb.append("unit=" + this.unit);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
