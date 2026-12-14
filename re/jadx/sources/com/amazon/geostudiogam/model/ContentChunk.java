package com.amazon.geostudiogam.model;

import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContentChunk.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0007\u0018\u0000 !2\u00020\u0001:\u0002!\"B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0013\u001a\u00020\u00002\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00110\u0010H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0015\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\bR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006#"}, d2 = {"Lcom/amazon/geostudiogam/model/ContentChunk;", "", "Lcom/amazon/geostudiogam/model/ContentChunk$Builder;", "builder", "<init>", "(Lcom/amazon/geostudiogam/model/ContentChunk$Builder;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lkotlin/Function1;", "", "block", "copy", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/geostudiogam/model/ContentChunk;", "content", "Ljava/lang/String;", "getContent", "sequenceNumber", "Ljava/lang/Integer;", "getSequenceNumber", "()Ljava/lang/Integer;", "", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "Ljava/lang/Long;", "getTimestamp", "()Ljava/lang/Long;", "Companion", "Builder", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ContentChunk {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String content;
    private final Integer sequenceNumber;
    private final Long timestamp;

    /* JADX INFO: compiled from: ContentChunk.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0011\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\u0006J\b\u0010\u001b\u001a\u00020\u0005H\u0001J\r\u0010\u001c\u001a\u00020\u0000H\u0000¢\u0006\u0002\b\u001dR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0013\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001e"}, d2 = {"Lcom/amazon/geostudiogam/model/ContentChunk$Builder;", "", "<init>", "()V", "x", "Lcom/amazon/geostudiogam/model/ContentChunk;", "(Lcom/amazon/geostudiogam/model/ContentChunk;)V", "content", "", "getContent", "()Ljava/lang/String;", "setContent", "(Ljava/lang/String;)V", "sequenceNumber", "", "getSequenceNumber", "()Ljava/lang/Integer;", "setSequenceNumber", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "", "getTimestamp", "()Ljava/lang/Long;", "setTimestamp", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "correctErrors", "correctErrors$GeoStudioGAMKotlinClient", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private String content;
        private Integer sequenceNumber;
        private Long timestamp;

        public Builder() {
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Builder(ContentChunk x2) {
            this();
            Intrinsics.checkNotNullParameter(x2, "x");
            this.content = x2.getContent();
            this.sequenceNumber = x2.getSequenceNumber();
            this.timestamp = x2.getTimestamp();
        }

        public final ContentChunk build() {
            return new ContentChunk(this, null);
        }

        public final Builder correctErrors$GeoStudioGAMKotlinClient() {
            if (this.content == null) {
                this.content = "";
            }
            return this;
        }

        public final String getContent() {
            return this.content;
        }

        public final Integer getSequenceNumber() {
            return this.sequenceNumber;
        }

        public final Long getTimestamp() {
            return this.timestamp;
        }

        public final void setContent(String str) {
            this.content = str;
        }

        public final void setSequenceNumber(Integer num) {
            this.sequenceNumber = num;
        }

        public final void setTimestamp(Long l2) {
            this.timestamp = l2;
        }
    }

    /* JADX INFO: compiled from: ContentChunk.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\t\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0086\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/geostudiogam/model/ContentChunk$Companion;", "", "<init>", "()V", "Lkotlin/Function1;", "Lcom/amazon/geostudiogam/model/ContentChunk$Builder;", "", "block", "Lcom/amazon/geostudiogam/model/ContentChunk;", "invoke", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/geostudiogam/model/ContentChunk;", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ContentChunk invoke(Function1<? super Builder, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            Builder builder = new Builder();
            block.invoke(builder);
            return builder.build();
        }
    }

    private ContentChunk(Builder builder) {
        String content = builder.getContent();
        if (content == null) {
            throw new IllegalArgumentException("A non-null value must be provided for content");
        }
        this.content = content;
        this.sequenceNumber = builder.getSequenceNumber();
        this.timestamp = builder.getTimestamp();
    }

    public /* synthetic */ ContentChunk(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public static /* synthetic */ ContentChunk copy$default(ContentChunk contentChunk, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: com.amazon.geostudiogam.model.ContentChunk.copy.1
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
        Builder builder = new Builder(contentChunk);
        block.invoke(builder);
        return builder.build();
    }

    public final ContentChunk copy(Function1<? super Builder, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Builder builder = new Builder(this);
        block.invoke(builder);
        return builder.build();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || ContentChunk.class != other.getClass()) {
            return false;
        }
        ContentChunk contentChunk = (ContentChunk) other;
        return Intrinsics.areEqual(this.content, contentChunk.content) && Intrinsics.areEqual(this.sequenceNumber, contentChunk.sequenceNumber) && Intrinsics.areEqual(this.timestamp, contentChunk.timestamp);
    }

    public final String getContent() {
        return this.content;
    }

    public final Integer getSequenceNumber() {
        return this.sequenceNumber;
    }

    public final Long getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        int iHashCode = this.content.hashCode() * 31;
        Integer num = this.sequenceNumber;
        int iIntValue = (iHashCode + (num != null ? num.intValue() : 0)) * 31;
        Long l2 = this.timestamp;
        return iIntValue + (l2 != null ? Long.hashCode(l2.longValue()) : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ContentChunk(");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "content=", this.content, ",");
        AddressSuggestion$$ExternalSyntheticOutline1.m("sequenceNumber=", this.sequenceNumber, ",", sb);
        sb.append("timestamp=" + this.timestamp);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
