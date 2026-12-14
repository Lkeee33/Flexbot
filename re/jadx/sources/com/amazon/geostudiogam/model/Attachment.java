package com.amazon.geostudiogam.model;

import a.c$$ExternalSyntheticOutline0;
import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Attachment.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0007\u0018\u0000 )2\u00020\u0001:\u0002)*B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0013\u001a\u00020\u00002\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00110\u0010H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0016\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u001a\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\bR\u0017\u0010\u001d\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001e\u0010\bR\u0017\u0010 \u001a\u00020\u001f8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R%\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010$8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006+"}, d2 = {"Lcom/amazon/geostudiogam/model/Attachment;", "", "Lcom/amazon/geostudiogam/model/Attachment$Builder;", "builder", "<init>", "(Lcom/amazon/geostudiogam/model/Attachment$Builder;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lkotlin/Function1;", "", "block", "copy", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/geostudiogam/model/Attachment;", "", "creationDate", "J", "getCreationDate", "()J", "format", "Ljava/lang/String;", "getFormat", "ref", "getRef", "Lcom/amazon/geostudiogam/model/AttachmentSource;", "source", "Lcom/amazon/geostudiogam/model/AttachmentSource;", "getSource", "()Lcom/amazon/geostudiogam/model/AttachmentSource;", "", "tags", "Ljava/util/Map;", "getTags", "()Ljava/util/Map;", "Companion", "Builder", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class Attachment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final long creationDate;
    private final String format;
    private final String ref;
    private final AttachmentSource source;
    private final Map<String, String> tags;

    /* JADX INFO: compiled from: Attachment.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0011\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\u0006J\b\u0010#\u001a\u00020\u0005H\u0001J\r\u0010$\u001a\u00020\u0000H\u0000¢\u0006\u0002\b%R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\r\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0013R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR(\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006&"}, d2 = {"Lcom/amazon/geostudiogam/model/Attachment$Builder;", "", "<init>", "()V", "x", "Lcom/amazon/geostudiogam/model/Attachment;", "(Lcom/amazon/geostudiogam/model/Attachment;)V", "creationDate", "", "getCreationDate", "()Ljava/lang/Long;", "setCreationDate", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "format", "", "getFormat", "()Ljava/lang/String;", "setFormat", "(Ljava/lang/String;)V", "ref", "getRef", "setRef", "source", "Lcom/amazon/geostudiogam/model/AttachmentSource;", "getSource", "()Lcom/amazon/geostudiogam/model/AttachmentSource;", "setSource", "(Lcom/amazon/geostudiogam/model/AttachmentSource;)V", "tags", "", "getTags", "()Ljava/util/Map;", "setTags", "(Ljava/util/Map;)V", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "correctErrors", "correctErrors$GeoStudioGAMKotlinClient", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private Long creationDate;
        private String format;
        private String ref;
        private AttachmentSource source;
        private Map<String, String> tags;

        public Builder() {
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Builder(Attachment x2) {
            this();
            Intrinsics.checkNotNullParameter(x2, "x");
            this.creationDate = Long.valueOf(x2.getCreationDate());
            this.format = x2.getFormat();
            this.ref = x2.getRef();
            this.source = x2.getSource();
            this.tags = x2.getTags();
        }

        public final Attachment build() {
            return new Attachment(this, null);
        }

        public final Builder correctErrors$GeoStudioGAMKotlinClient() {
            if (this.creationDate == null) {
                this.creationDate = 0L;
            }
            if (this.format == null) {
                this.format = "";
            }
            if (this.ref == null) {
                this.ref = "";
            }
            if (this.source == null) {
                this.source = new AttachmentSource.SdkUnknown("no value provided");
            }
            return this;
        }

        public final Long getCreationDate() {
            return this.creationDate;
        }

        public final String getFormat() {
            return this.format;
        }

        public final String getRef() {
            return this.ref;
        }

        public final AttachmentSource getSource() {
            return this.source;
        }

        public final Map<String, String> getTags() {
            return this.tags;
        }

        public final void setCreationDate(Long l2) {
            this.creationDate = l2;
        }

        public final void setFormat(String str) {
            this.format = str;
        }

        public final void setRef(String str) {
            this.ref = str;
        }

        public final void setSource(AttachmentSource attachmentSource) {
            this.source = attachmentSource;
        }

        public final void setTags(Map<String, String> map) {
            this.tags = map;
        }
    }

    /* JADX INFO: compiled from: Attachment.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\t\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0086\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/geostudiogam/model/Attachment$Companion;", "", "<init>", "()V", "Lkotlin/Function1;", "Lcom/amazon/geostudiogam/model/Attachment$Builder;", "", "block", "Lcom/amazon/geostudiogam/model/Attachment;", "invoke", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/geostudiogam/model/Attachment;", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Attachment invoke(Function1<? super Builder, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            Builder builder = new Builder();
            block.invoke(builder);
            return builder.build();
        }
    }

    private Attachment(Builder builder) {
        Long creationDate = builder.getCreationDate();
        if (creationDate == null) {
            throw new IllegalArgumentException("A non-null value must be provided for creationDate");
        }
        this.creationDate = creationDate.longValue();
        String format = builder.getFormat();
        if (format == null) {
            throw new IllegalArgumentException("A non-null value must be provided for format");
        }
        this.format = format;
        String ref = builder.getRef();
        if (ref == null) {
            throw new IllegalArgumentException("A non-null value must be provided for ref");
        }
        this.ref = ref;
        AttachmentSource source = builder.getSource();
        if (source == null) {
            throw new IllegalArgumentException("A non-null value must be provided for source");
        }
        this.source = source;
        this.tags = builder.getTags();
    }

    public /* synthetic */ Attachment(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public static /* synthetic */ Attachment copy$default(Attachment attachment, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: com.amazon.geostudiogam.model.Attachment.copy.1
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
        Builder builder = new Builder(attachment);
        block.invoke(builder);
        return builder.build();
    }

    public final Attachment copy(Function1<? super Builder, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Builder builder = new Builder(this);
        block.invoke(builder);
        return builder.build();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || Attachment.class != other.getClass()) {
            return false;
        }
        Attachment attachment = (Attachment) other;
        return this.creationDate == attachment.creationDate && Intrinsics.areEqual(this.format, attachment.format) && Intrinsics.areEqual(this.ref, attachment.ref) && Intrinsics.areEqual(this.source, attachment.source) && Intrinsics.areEqual(this.tags, attachment.tags);
    }

    public final long getCreationDate() {
        return this.creationDate;
    }

    public final String getFormat() {
        return this.format;
    }

    public final String getRef() {
        return this.ref;
    }

    public final AttachmentSource getSource() {
        return this.source;
    }

    public final Map<String, String> getTags() {
        return this.tags;
    }

    public int hashCode() {
        int iHashCode = (this.source.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(Long.hashCode(this.creationDate) * 31, 31, this.format), 31, this.ref)) * 31;
        Map<String, String> map = this.tags;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Attachment(");
        sb.append("creationDate=" + this.creationDate + ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "format=", this.format, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "ref=", this.ref, ",");
        sb.append("source=" + this.source + ",");
        sb.append("tags=" + this.tags);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
