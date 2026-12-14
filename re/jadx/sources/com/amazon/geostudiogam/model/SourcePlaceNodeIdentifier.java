package com.amazon.geostudiogam.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SourcePlaceNodeIdentifier.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \"2\u00020\u0001:\u0002\"#B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0013\u001a\u00020\u00002\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00110\u0010H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0016\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u001b\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u001f\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\b\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006$"}, d2 = {"Lcom/amazon/geostudiogam/model/SourcePlaceNodeIdentifier;", "", "Lcom/amazon/geostudiogam/model/SourcePlaceNodeIdentifier$Builder;", "builder", "<init>", "(Lcom/amazon/geostudiogam/model/SourcePlaceNodeIdentifier$Builder;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lkotlin/Function1;", "", "block", "copy", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/geostudiogam/model/SourcePlaceNodeIdentifier;", "Lcom/amazon/geostudiogam/model/IdentifierType;", "idType", "Lcom/amazon/geostudiogam/model/IdentifierType;", "getIdType", "()Lcom/amazon/geostudiogam/model/IdentifierType;", "Lcom/amazon/geostudiogam/model/Producer;", "producer", "Lcom/amazon/geostudiogam/model/Producer;", "getProducer", "()Lcom/amazon/geostudiogam/model/Producer;", "producerSpecificIdentifier", "Ljava/lang/String;", "getProducerSpecificIdentifier", "Companion", "Builder", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SourcePlaceNodeIdentifier {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final IdentifierType idType;
    private final Producer producer;
    private final String producerSpecificIdentifier;

    /* JADX INFO: compiled from: SourcePlaceNodeIdentifier.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0011\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\u0006J\b\u0010\u0019\u001a\u00020\u0005H\u0001J\r\u0010\u001a\u001a\u00020\u0000H\u0000¢\u0006\u0002\b\u001bR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, d2 = {"Lcom/amazon/geostudiogam/model/SourcePlaceNodeIdentifier$Builder;", "", "<init>", "()V", "x", "Lcom/amazon/geostudiogam/model/SourcePlaceNodeIdentifier;", "(Lcom/amazon/geostudiogam/model/SourcePlaceNodeIdentifier;)V", "idType", "Lcom/amazon/geostudiogam/model/IdentifierType;", "getIdType", "()Lcom/amazon/geostudiogam/model/IdentifierType;", "setIdType", "(Lcom/amazon/geostudiogam/model/IdentifierType;)V", "producer", "Lcom/amazon/geostudiogam/model/Producer;", "getProducer", "()Lcom/amazon/geostudiogam/model/Producer;", "setProducer", "(Lcom/amazon/geostudiogam/model/Producer;)V", "producerSpecificIdentifier", "", "getProducerSpecificIdentifier", "()Ljava/lang/String;", "setProducerSpecificIdentifier", "(Ljava/lang/String;)V", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "correctErrors", "correctErrors$GeoStudioGAMKotlinClient", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private IdentifierType idType;
        private Producer producer;
        private String producerSpecificIdentifier;

        public Builder() {
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Builder(SourcePlaceNodeIdentifier x2) {
            this();
            Intrinsics.checkNotNullParameter(x2, "x");
            this.idType = x2.getIdType();
            this.producer = x2.getProducer();
            this.producerSpecificIdentifier = x2.getProducerSpecificIdentifier();
        }

        public final SourcePlaceNodeIdentifier build() {
            return new SourcePlaceNodeIdentifier(this, null);
        }

        public final Builder correctErrors$GeoStudioGAMKotlinClient() {
            if (this.idType == null) {
                this.idType = new IdentifierType.SdkUnknown("no value provided");
            }
            if (this.producer == null) {
                this.producer = new Producer.SdkUnknown("no value provided");
            }
            if (this.producerSpecificIdentifier == null) {
                this.producerSpecificIdentifier = "";
            }
            return this;
        }

        public final IdentifierType getIdType() {
            return this.idType;
        }

        public final Producer getProducer() {
            return this.producer;
        }

        public final String getProducerSpecificIdentifier() {
            return this.producerSpecificIdentifier;
        }

        public final void setIdType(IdentifierType identifierType) {
            this.idType = identifierType;
        }

        public final void setProducer(Producer producer) {
            this.producer = producer;
        }

        public final void setProducerSpecificIdentifier(String str) {
            this.producerSpecificIdentifier = str;
        }
    }

    /* JADX INFO: compiled from: SourcePlaceNodeIdentifier.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\t\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0086\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/geostudiogam/model/SourcePlaceNodeIdentifier$Companion;", "", "<init>", "()V", "Lkotlin/Function1;", "Lcom/amazon/geostudiogam/model/SourcePlaceNodeIdentifier$Builder;", "", "block", "Lcom/amazon/geostudiogam/model/SourcePlaceNodeIdentifier;", "invoke", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/geostudiogam/model/SourcePlaceNodeIdentifier;", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SourcePlaceNodeIdentifier invoke(Function1<? super Builder, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            Builder builder = new Builder();
            block.invoke(builder);
            return builder.build();
        }
    }

    private SourcePlaceNodeIdentifier(Builder builder) {
        IdentifierType idType = builder.getIdType();
        if (idType == null) {
            throw new IllegalArgumentException("A non-null value must be provided for idType");
        }
        this.idType = idType;
        Producer producer = builder.getProducer();
        if (producer == null) {
            throw new IllegalArgumentException("A non-null value must be provided for producer");
        }
        this.producer = producer;
        String producerSpecificIdentifier = builder.getProducerSpecificIdentifier();
        if (producerSpecificIdentifier == null) {
            throw new IllegalArgumentException("A non-null value must be provided for producerSpecificIdentifier");
        }
        this.producerSpecificIdentifier = producerSpecificIdentifier;
    }

    public /* synthetic */ SourcePlaceNodeIdentifier(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public static /* synthetic */ SourcePlaceNodeIdentifier copy$default(SourcePlaceNodeIdentifier sourcePlaceNodeIdentifier, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: com.amazon.geostudiogam.model.SourcePlaceNodeIdentifier.copy.1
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
        Builder builder = new Builder(sourcePlaceNodeIdentifier);
        block.invoke(builder);
        return builder.build();
    }

    public final SourcePlaceNodeIdentifier copy(Function1<? super Builder, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Builder builder = new Builder(this);
        block.invoke(builder);
        return builder.build();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || SourcePlaceNodeIdentifier.class != other.getClass()) {
            return false;
        }
        SourcePlaceNodeIdentifier sourcePlaceNodeIdentifier = (SourcePlaceNodeIdentifier) other;
        return Intrinsics.areEqual(this.idType, sourcePlaceNodeIdentifier.idType) && Intrinsics.areEqual(this.producer, sourcePlaceNodeIdentifier.producer) && Intrinsics.areEqual(this.producerSpecificIdentifier, sourcePlaceNodeIdentifier.producerSpecificIdentifier);
    }

    public final IdentifierType getIdType() {
        return this.idType;
    }

    public final Producer getProducer() {
        return this.producer;
    }

    public final String getProducerSpecificIdentifier() {
        return this.producerSpecificIdentifier;
    }

    public int hashCode() {
        return this.producerSpecificIdentifier.hashCode() + ((this.producer.hashCode() + (this.idType.hashCode() * 31)) * 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("SourcePlaceNodeIdentifier(");
        sb.append("idType=" + this.idType + ",");
        sb.append("producer=" + this.producer + ",");
        return AccessAttributeData$$ExternalSyntheticOutline0.m(sb, "producerSpecificIdentifier=", this.producerSpecificIdentifier, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
