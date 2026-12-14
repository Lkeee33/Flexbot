package com.amazon.geostudiogam.model;

import a.c$$ExternalSyntheticOutline0;
import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.geostudio.models.RabbitGeoStudioLaunchContext;
import com.amazon.rabbit.platform.MessageBusConstant;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GeoAiSentimentDetailData.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0014\u0018\u0000 #2\u00020\u0001:\u0002#$B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0013\u001a\u00020\u00002\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00110\u0010H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0015\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\bR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\bR\u0017\u0010\u001a\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u000bR\u0017\u0010\u001d\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0016\u001a\u0004\b\u001e\u0010\bR\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0016\u001a\u0004\b \u0010\bR\u0017\u0010!\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\u0016\u001a\u0004\b\"\u0010\b\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006%"}, d2 = {"Lcom/amazon/geostudiogam/model/GeoAiSentimentDetailData;", "", "Lcom/amazon/geostudiogam/model/GeoAiSentimentDetailData$Builder;", "builder", "<init>", "(Lcom/amazon/geostudiogam/model/GeoAiSentimentDetailData$Builder;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lkotlin/Function1;", "", "block", "copy", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/geostudiogam/model/GeoAiSentimentDetailData;", "dspShortCode", "Ljava/lang/String;", "getDspShortCode", "imageS3Path", "getImageS3Path", MessageBusConstant.MESSAGE_ID, "I", "getMessageId", "sessionId", "getSessionId", "text", "getText", RabbitGeoStudioLaunchContext.PARAM_USER_ID, "getUserId", "Companion", "Builder", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class GeoAiSentimentDetailData {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String dspShortCode;
    private final String imageS3Path;
    private final int messageId;
    private final String sessionId;
    private final String text;
    private final String userId;

    /* JADX INFO: compiled from: GeoAiSentimentDetailData.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0011\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\u0006J\b\u0010 \u001a\u00020\u0005H\u0001J\r\u0010!\u001a\u00020\u0000H\u0000¢\u0006\u0002\b\"R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u000f\u0010\fR\u001e\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0016\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\n\"\u0004\b\u0019\u0010\fR\u001c\u0010\u001a\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\n\"\u0004\b\u001c\u0010\fR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\n\"\u0004\b\u001f\u0010\f¨\u0006#"}, d2 = {"Lcom/amazon/geostudiogam/model/GeoAiSentimentDetailData$Builder;", "", "<init>", "()V", "x", "Lcom/amazon/geostudiogam/model/GeoAiSentimentDetailData;", "(Lcom/amazon/geostudiogam/model/GeoAiSentimentDetailData;)V", "dspShortCode", "", "getDspShortCode", "()Ljava/lang/String;", "setDspShortCode", "(Ljava/lang/String;)V", "imageS3Path", "getImageS3Path", "setImageS3Path", MessageBusConstant.MESSAGE_ID, "", "getMessageId", "()Ljava/lang/Integer;", "setMessageId", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "sessionId", "getSessionId", "setSessionId", "text", "getText", "setText", RabbitGeoStudioLaunchContext.PARAM_USER_ID, "getUserId", "setUserId", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "correctErrors", "correctErrors$GeoStudioGAMKotlinClient", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private String dspShortCode;
        private String imageS3Path;
        private Integer messageId;
        private String sessionId;
        private String text;
        private String userId;

        public Builder() {
            this.dspShortCode = "";
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Builder(GeoAiSentimentDetailData x2) {
            this();
            Intrinsics.checkNotNullParameter(x2, "x");
            this.dspShortCode = x2.getDspShortCode();
            this.imageS3Path = x2.getImageS3Path();
            this.messageId = Integer.valueOf(x2.getMessageId());
            this.sessionId = x2.getSessionId();
            this.text = x2.getText();
            this.userId = x2.getUserId();
        }

        public final GeoAiSentimentDetailData build() {
            return new GeoAiSentimentDetailData(this, null);
        }

        public final Builder correctErrors$GeoStudioGAMKotlinClient() {
            if (this.messageId == null) {
                this.messageId = 0;
            }
            if (this.sessionId == null) {
                this.sessionId = "";
            }
            if (this.userId == null) {
                this.userId = "";
            }
            return this;
        }

        public final String getDspShortCode() {
            return this.dspShortCode;
        }

        public final String getImageS3Path() {
            return this.imageS3Path;
        }

        public final Integer getMessageId() {
            return this.messageId;
        }

        public final String getSessionId() {
            return this.sessionId;
        }

        public final String getText() {
            return this.text;
        }

        public final String getUserId() {
            return this.userId;
        }

        public final void setDspShortCode(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.dspShortCode = str;
        }

        public final void setImageS3Path(String str) {
            this.imageS3Path = str;
        }

        public final void setMessageId(Integer num) {
            this.messageId = num;
        }

        public final void setSessionId(String str) {
            this.sessionId = str;
        }

        public final void setText(String str) {
            this.text = str;
        }

        public final void setUserId(String str) {
            this.userId = str;
        }
    }

    /* JADX INFO: compiled from: GeoAiSentimentDetailData.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\t\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0086\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/geostudiogam/model/GeoAiSentimentDetailData$Companion;", "", "<init>", "()V", "Lkotlin/Function1;", "Lcom/amazon/geostudiogam/model/GeoAiSentimentDetailData$Builder;", "", "block", "Lcom/amazon/geostudiogam/model/GeoAiSentimentDetailData;", "invoke", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/geostudiogam/model/GeoAiSentimentDetailData;", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final GeoAiSentimentDetailData invoke(Function1<? super Builder, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            Builder builder = new Builder();
            block.invoke(builder);
            return builder.build();
        }
    }

    private GeoAiSentimentDetailData(Builder builder) {
        this.dspShortCode = builder.getDspShortCode();
        this.imageS3Path = builder.getImageS3Path();
        Integer messageId = builder.getMessageId();
        if (messageId == null) {
            throw new IllegalArgumentException("A non-null value must be provided for messageId");
        }
        this.messageId = messageId.intValue();
        String sessionId = builder.getSessionId();
        if (sessionId == null) {
            throw new IllegalArgumentException("A non-null value must be provided for sessionId");
        }
        this.sessionId = sessionId;
        this.text = builder.getText();
        String userId = builder.getUserId();
        if (userId == null) {
            throw new IllegalArgumentException("A non-null value must be provided for userId");
        }
        this.userId = userId;
    }

    public /* synthetic */ GeoAiSentimentDetailData(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public static /* synthetic */ GeoAiSentimentDetailData copy$default(GeoAiSentimentDetailData geoAiSentimentDetailData, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: com.amazon.geostudiogam.model.GeoAiSentimentDetailData.copy.1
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
        Builder builder = new Builder(geoAiSentimentDetailData);
        block.invoke(builder);
        return builder.build();
    }

    public final GeoAiSentimentDetailData copy(Function1<? super Builder, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Builder builder = new Builder(this);
        block.invoke(builder);
        return builder.build();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || GeoAiSentimentDetailData.class != other.getClass()) {
            return false;
        }
        GeoAiSentimentDetailData geoAiSentimentDetailData = (GeoAiSentimentDetailData) other;
        return Intrinsics.areEqual(this.dspShortCode, geoAiSentimentDetailData.dspShortCode) && Intrinsics.areEqual(this.imageS3Path, geoAiSentimentDetailData.imageS3Path) && this.messageId == geoAiSentimentDetailData.messageId && Intrinsics.areEqual(this.sessionId, geoAiSentimentDetailData.sessionId) && Intrinsics.areEqual(this.text, geoAiSentimentDetailData.text) && Intrinsics.areEqual(this.userId, geoAiSentimentDetailData.userId);
    }

    public final String getDspShortCode() {
        return this.dspShortCode;
    }

    public final String getImageS3Path() {
        return this.imageS3Path;
    }

    public final int getMessageId() {
        return this.messageId;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final String getText() {
        return this.text;
    }

    public final String getUserId() {
        return this.userId;
    }

    public int hashCode() {
        int iHashCode = this.dspShortCode.hashCode() * 31;
        String str = this.imageS3Path;
        int iM = c$$ExternalSyntheticOutline0.m((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.messageId) * 31, 31, this.sessionId);
        String str2 = this.text;
        return this.userId.hashCode() + ((iM + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("GeoAiSentimentDetailData(");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "dspShortCode=", this.dspShortCode, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "imageS3Path=", this.imageS3Path, ",");
        sb.append("messageId=" + this.messageId + ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "sessionId=", this.sessionId, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "text=", this.text, ",");
        return AccessAttributeData$$ExternalSyntheticOutline0.m(sb, "userId=", this.userId, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
