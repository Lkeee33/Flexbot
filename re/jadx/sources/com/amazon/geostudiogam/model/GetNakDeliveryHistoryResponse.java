package com.amazon.geostudiogam.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GetNakDeliveryHistoryResponse.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0002\u001a\u001bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0013\u001a\u00020\u00002\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00110\u0010H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u001c"}, d2 = {"Lcom/amazon/geostudiogam/model/GetNakDeliveryHistoryResponse;", "", "Lcom/amazon/geostudiogam/model/GetNakDeliveryHistoryResponse$Builder;", "builder", "<init>", "(Lcom/amazon/geostudiogam/model/GetNakDeliveryHistoryResponse$Builder;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lkotlin/Function1;", "", "block", "copy", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/geostudiogam/model/GetNakDeliveryHistoryResponse;", "Lcom/amazon/geostudiogam/model/NormalizedDeliveryHistory;", "normalizedDeliveryHistory", "Lcom/amazon/geostudiogam/model/NormalizedDeliveryHistory;", "getNormalizedDeliveryHistory", "()Lcom/amazon/geostudiogam/model/NormalizedDeliveryHistory;", "Companion", "Builder", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class GetNakDeliveryHistoryResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final NormalizedDeliveryHistory normalizedDeliveryHistory;

    /* JADX INFO: compiled from: GetNakDeliveryHistoryResponse.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0011\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\r\u001a\u00020\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0011\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u000f\u0010\u0010R$\u0010\r\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/amazon/geostudiogam/model/GetNakDeliveryHistoryResponse$Builder;", "", "<init>", "()V", "Lcom/amazon/geostudiogam/model/GetNakDeliveryHistoryResponse;", "x", "(Lcom/amazon/geostudiogam/model/GetNakDeliveryHistoryResponse;)V", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "()Lcom/amazon/geostudiogam/model/GetNakDeliveryHistoryResponse;", "Lkotlin/Function1;", "Lcom/amazon/geostudiogam/model/NormalizedDeliveryHistory$Builder;", "", "block", "normalizedDeliveryHistory", "(Lkotlin/jvm/functions/Function1;)V", "correctErrors$GeoStudioGAMKotlinClient", "()Lcom/amazon/geostudiogam/model/GetNakDeliveryHistoryResponse$Builder;", "correctErrors", "Lcom/amazon/geostudiogam/model/NormalizedDeliveryHistory;", "Lcom/amazon/geostudiogam/model/NormalizedDeliveryHistory;", "getNormalizedDeliveryHistory", "()Lcom/amazon/geostudiogam/model/NormalizedDeliveryHistory;", "setNormalizedDeliveryHistory", "(Lcom/amazon/geostudiogam/model/NormalizedDeliveryHistory;)V", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private NormalizedDeliveryHistory normalizedDeliveryHistory;

        public Builder() {
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Builder(GetNakDeliveryHistoryResponse x2) {
            this();
            Intrinsics.checkNotNullParameter(x2, "x");
            this.normalizedDeliveryHistory = x2.getNormalizedDeliveryHistory();
        }

        public final GetNakDeliveryHistoryResponse build() {
            return new GetNakDeliveryHistoryResponse(this, null);
        }

        public final Builder correctErrors$GeoStudioGAMKotlinClient() {
            return this;
        }

        public final NormalizedDeliveryHistory getNormalizedDeliveryHistory() {
            return this.normalizedDeliveryHistory;
        }

        public final void normalizedDeliveryHistory(Function1<? super NormalizedDeliveryHistory.Builder, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            this.normalizedDeliveryHistory = GetNakDeliveryHistoryResponseKt.comAmazonGeostudiogamModelNormalizedDeliveryHistoryDslBuilderRef.invoke(block);
        }

        public final void setNormalizedDeliveryHistory(NormalizedDeliveryHistory normalizedDeliveryHistory) {
            this.normalizedDeliveryHistory = normalizedDeliveryHistory;
        }
    }

    /* JADX INFO: compiled from: GetNakDeliveryHistoryResponse.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\t\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0086\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/geostudiogam/model/GetNakDeliveryHistoryResponse$Companion;", "", "<init>", "()V", "Lkotlin/Function1;", "Lcom/amazon/geostudiogam/model/GetNakDeliveryHistoryResponse$Builder;", "", "block", "Lcom/amazon/geostudiogam/model/GetNakDeliveryHistoryResponse;", "invoke", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/geostudiogam/model/GetNakDeliveryHistoryResponse;", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final GetNakDeliveryHistoryResponse invoke(Function1<? super Builder, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            Builder builder = new Builder();
            block.invoke(builder);
            return builder.build();
        }
    }

    private GetNakDeliveryHistoryResponse(Builder builder) {
        this.normalizedDeliveryHistory = builder.getNormalizedDeliveryHistory();
    }

    public /* synthetic */ GetNakDeliveryHistoryResponse(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public static /* synthetic */ GetNakDeliveryHistoryResponse copy$default(GetNakDeliveryHistoryResponse getNakDeliveryHistoryResponse, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: com.amazon.geostudiogam.model.GetNakDeliveryHistoryResponse.copy.1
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
        Builder builder = new Builder(getNakDeliveryHistoryResponse);
        block.invoke(builder);
        return builder.build();
    }

    public final GetNakDeliveryHistoryResponse copy(Function1<? super Builder, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Builder builder = new Builder(this);
        block.invoke(builder);
        return builder.build();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return other != null && GetNakDeliveryHistoryResponse.class == other.getClass() && Intrinsics.areEqual(this.normalizedDeliveryHistory, ((GetNakDeliveryHistoryResponse) other).normalizedDeliveryHistory);
    }

    public final NormalizedDeliveryHistory getNormalizedDeliveryHistory() {
        return this.normalizedDeliveryHistory;
    }

    public int hashCode() {
        NormalizedDeliveryHistory normalizedDeliveryHistory = this.normalizedDeliveryHistory;
        if (normalizedDeliveryHistory != null) {
            return normalizedDeliveryHistory.hashCode();
        }
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("GetNakDeliveryHistoryResponse(");
        sb.append("normalizedDeliveryHistory=" + this.normalizedDeliveryHistory);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
