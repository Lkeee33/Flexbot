package com.amazon.geostudiogam.model;

import a.c$$ExternalSyntheticOutline0;
import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.geostudio.models.RabbitGeoStudioLaunchContext;
import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AttributeUpdateMetaData.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\t\n\u0002\b\u000b\u0018\u0000 >2\u00020\u0001:\u0002>?B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0013\u001a\u00020\u00002\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00110\u0010H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0016\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u001a\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\bR\u0017\u0010\u001d\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001e\u0010\bR\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b \u0010\bR\u0017\u0010!\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\u001b\u001a\u0004\b\"\u0010\bR\u0019\u0010#\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b#\u0010\u001b\u001a\u0004\b$\u0010\bR\u0019\u0010%\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b%\u0010\u001b\u001a\u0004\b&\u0010\bR\u0017\u0010'\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b'\u0010\u001b\u001a\u0004\b(\u0010\bR\u0019\u0010)\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b)\u0010\u001b\u001a\u0004\b*\u0010\bR\u0019\u0010+\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b+\u0010\u001b\u001a\u0004\b,\u0010\bR\u0017\u0010-\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b-\u0010\u001b\u001a\u0004\b.\u0010\bR\u0019\u0010/\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0019\u00103\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b3\u0010\u001b\u001a\u0004\b4\u0010\bR\u0019\u00106\u001a\u0004\u0018\u0001058\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0019\u0010:\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b:\u0010\u001b\u001a\u0004\b;\u0010\bR\u0017\u0010<\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b<\u0010\u001b\u001a\u0004\b=\u0010\b\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006@"}, d2 = {"Lcom/amazon/geostudiogam/model/AttributeUpdateMetaData;", "", "Lcom/amazon/geostudiogam/model/AttributeUpdateMetaData$Builder;", "builder", "<init>", "(Lcom/amazon/geostudiogam/model/AttributeUpdateMetaData$Builder;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lkotlin/Function1;", "", "block", "copy", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/geostudiogam/model/AttributeUpdateMetaData;", "Lcom/amazon/geostudiogam/model/AttributeActionType;", "attributeActionType", "Lcom/amazon/geostudiogam/model/AttributeActionType;", "getAttributeActionType", "()Lcom/amazon/geostudiogam/model/AttributeActionType;", "attributeName", "Ljava/lang/String;", "getAttributeName", "attributeSource", "getAttributeSource", "attributeSourceId", "getAttributeSourceId", "countryCode", "getCountryCode", "fileUpdatedBySystem", "getFileUpdatedBySystem", "fileUploadedByUser", "getFileUploadedByUser", "idType", "getIdType", "inputFileSignedUrl", "getInputFileSignedUrl", "originalFileName", "getOriginalFileName", "placeIdType", "getPlaceIdType", "shouldStage", "Ljava/lang/Boolean;", "getShouldStage", "()Ljava/lang/Boolean;", "systemFileName", "getSystemFileName", "", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "Ljava/lang/Long;", "getTimestamp", "()Ljava/lang/Long;", "updateId", "getUpdateId", RabbitGeoStudioLaunchContext.PARAM_USER_ID, "getUserId", "Companion", "Builder", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AttributeUpdateMetaData {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final AttributeActionType attributeActionType;
    private final String attributeName;
    private final String attributeSource;
    private final String attributeSourceId;
    private final String countryCode;
    private final String fileUpdatedBySystem;
    private final String fileUploadedByUser;
    private final String idType;
    private final String inputFileSignedUrl;
    private final String originalFileName;
    private final String placeIdType;
    private final Boolean shouldStage;
    private final String systemFileName;
    private final Long timestamp;
    private final String updateId;
    private final String userId;

    /* JADX INFO: compiled from: AttributeUpdateMetaData.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0011\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\u0006J\b\u0010E\u001a\u00020\u0005H\u0001J\r\u0010F\u001a\u00020\u0000H\u0000¢\u0006\u0002\bGR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0012R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0010\"\u0004\b\u001b\u0010\u0012R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0010\"\u0004\b\u001e\u0010\u0012R\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0010\"\u0004\b!\u0010\u0012R\u001c\u0010\"\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0010\"\u0004\b$\u0010\u0012R\u001c\u0010%\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0010\"\u0004\b'\u0010\u0012R\u001c\u0010(\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0010\"\u0004\b*\u0010\u0012R\u001c\u0010+\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0010\"\u0004\b-\u0010\u0012R\u001e\u0010.\u001a\u0004\u0018\u00010/X\u0086\u000e¢\u0006\u0010\n\u0002\u00104\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001c\u00105\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010\u0010\"\u0004\b7\u0010\u0012R\u001e\u00108\u001a\u0004\u0018\u000109X\u0086\u000e¢\u0006\u0010\n\u0002\u0010>\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u001c\u0010?\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010\u0010\"\u0004\bA\u0010\u0012R\u001c\u0010B\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010\u0010\"\u0004\bD\u0010\u0012¨\u0006H"}, d2 = {"Lcom/amazon/geostudiogam/model/AttributeUpdateMetaData$Builder;", "", "<init>", "()V", "x", "Lcom/amazon/geostudiogam/model/AttributeUpdateMetaData;", "(Lcom/amazon/geostudiogam/model/AttributeUpdateMetaData;)V", "attributeActionType", "Lcom/amazon/geostudiogam/model/AttributeActionType;", "getAttributeActionType", "()Lcom/amazon/geostudiogam/model/AttributeActionType;", "setAttributeActionType", "(Lcom/amazon/geostudiogam/model/AttributeActionType;)V", "attributeName", "", "getAttributeName", "()Ljava/lang/String;", "setAttributeName", "(Ljava/lang/String;)V", "attributeSource", "getAttributeSource", "setAttributeSource", "attributeSourceId", "getAttributeSourceId", "setAttributeSourceId", "countryCode", "getCountryCode", "setCountryCode", "fileUpdatedBySystem", "getFileUpdatedBySystem", "setFileUpdatedBySystem", "fileUploadedByUser", "getFileUploadedByUser", "setFileUploadedByUser", "idType", "getIdType", "setIdType", "inputFileSignedUrl", "getInputFileSignedUrl", "setInputFileSignedUrl", "originalFileName", "getOriginalFileName", "setOriginalFileName", "placeIdType", "getPlaceIdType", "setPlaceIdType", "shouldStage", "", "getShouldStage", "()Ljava/lang/Boolean;", "setShouldStage", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "systemFileName", "getSystemFileName", "setSystemFileName", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "", "getTimestamp", "()Ljava/lang/Long;", "setTimestamp", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "updateId", "getUpdateId", "setUpdateId", RabbitGeoStudioLaunchContext.PARAM_USER_ID, "getUserId", "setUserId", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "correctErrors", "correctErrors$GeoStudioGAMKotlinClient", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private AttributeActionType attributeActionType;
        private String attributeName;
        private String attributeSource;
        private String attributeSourceId;
        private String countryCode;
        private String fileUpdatedBySystem;
        private String fileUploadedByUser;
        private String idType;
        private String inputFileSignedUrl;
        private String originalFileName;
        private String placeIdType;
        private Boolean shouldStage;
        private String systemFileName;
        private Long timestamp;
        private String updateId;
        private String userId;

        public Builder() {
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Builder(AttributeUpdateMetaData x2) {
            this();
            Intrinsics.checkNotNullParameter(x2, "x");
            this.attributeActionType = x2.getAttributeActionType();
            this.attributeName = x2.getAttributeName();
            this.attributeSource = x2.getAttributeSource();
            this.attributeSourceId = x2.getAttributeSourceId();
            this.countryCode = x2.getCountryCode();
            this.fileUpdatedBySystem = x2.getFileUpdatedBySystem();
            this.fileUploadedByUser = x2.getFileUploadedByUser();
            this.idType = x2.getIdType();
            this.inputFileSignedUrl = x2.getInputFileSignedUrl();
            this.originalFileName = x2.getOriginalFileName();
            this.placeIdType = x2.getPlaceIdType();
            this.shouldStage = x2.getShouldStage();
            this.systemFileName = x2.getSystemFileName();
            this.timestamp = x2.getTimestamp();
            this.updateId = x2.getUpdateId();
            this.userId = x2.getUserId();
        }

        public final AttributeUpdateMetaData build() {
            return new AttributeUpdateMetaData(this, null);
        }

        public final Builder correctErrors$GeoStudioGAMKotlinClient() {
            if (this.attributeActionType == null) {
                this.attributeActionType = new AttributeActionType.SdkUnknown("no value provided");
            }
            if (this.attributeName == null) {
                this.attributeName = "";
            }
            if (this.attributeSource == null) {
                this.attributeSource = "";
            }
            if (this.countryCode == null) {
                this.countryCode = "";
            }
            if (this.idType == null) {
                this.idType = "";
            }
            if (this.placeIdType == null) {
                this.placeIdType = "";
            }
            if (this.userId == null) {
                this.userId = "";
            }
            return this;
        }

        public final AttributeActionType getAttributeActionType() {
            return this.attributeActionType;
        }

        public final String getAttributeName() {
            return this.attributeName;
        }

        public final String getAttributeSource() {
            return this.attributeSource;
        }

        public final String getAttributeSourceId() {
            return this.attributeSourceId;
        }

        public final String getCountryCode() {
            return this.countryCode;
        }

        public final String getFileUpdatedBySystem() {
            return this.fileUpdatedBySystem;
        }

        public final String getFileUploadedByUser() {
            return this.fileUploadedByUser;
        }

        public final String getIdType() {
            return this.idType;
        }

        public final String getInputFileSignedUrl() {
            return this.inputFileSignedUrl;
        }

        public final String getOriginalFileName() {
            return this.originalFileName;
        }

        public final String getPlaceIdType() {
            return this.placeIdType;
        }

        public final Boolean getShouldStage() {
            return this.shouldStage;
        }

        public final String getSystemFileName() {
            return this.systemFileName;
        }

        public final Long getTimestamp() {
            return this.timestamp;
        }

        public final String getUpdateId() {
            return this.updateId;
        }

        public final String getUserId() {
            return this.userId;
        }

        public final void setAttributeActionType(AttributeActionType attributeActionType) {
            this.attributeActionType = attributeActionType;
        }

        public final void setAttributeName(String str) {
            this.attributeName = str;
        }

        public final void setAttributeSource(String str) {
            this.attributeSource = str;
        }

        public final void setAttributeSourceId(String str) {
            this.attributeSourceId = str;
        }

        public final void setCountryCode(String str) {
            this.countryCode = str;
        }

        public final void setFileUpdatedBySystem(String str) {
            this.fileUpdatedBySystem = str;
        }

        public final void setFileUploadedByUser(String str) {
            this.fileUploadedByUser = str;
        }

        public final void setIdType(String str) {
            this.idType = str;
        }

        public final void setInputFileSignedUrl(String str) {
            this.inputFileSignedUrl = str;
        }

        public final void setOriginalFileName(String str) {
            this.originalFileName = str;
        }

        public final void setPlaceIdType(String str) {
            this.placeIdType = str;
        }

        public final void setShouldStage(Boolean bool) {
            this.shouldStage = bool;
        }

        public final void setSystemFileName(String str) {
            this.systemFileName = str;
        }

        public final void setTimestamp(Long l2) {
            this.timestamp = l2;
        }

        public final void setUpdateId(String str) {
            this.updateId = str;
        }

        public final void setUserId(String str) {
            this.userId = str;
        }
    }

    /* JADX INFO: compiled from: AttributeUpdateMetaData.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\t\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0086\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/geostudiogam/model/AttributeUpdateMetaData$Companion;", "", "<init>", "()V", "Lkotlin/Function1;", "Lcom/amazon/geostudiogam/model/AttributeUpdateMetaData$Builder;", "", "block", "Lcom/amazon/geostudiogam/model/AttributeUpdateMetaData;", "invoke", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/geostudiogam/model/AttributeUpdateMetaData;", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AttributeUpdateMetaData invoke(Function1<? super Builder, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            Builder builder = new Builder();
            block.invoke(builder);
            return builder.build();
        }
    }

    private AttributeUpdateMetaData(Builder builder) {
        AttributeActionType attributeActionType = builder.getAttributeActionType();
        if (attributeActionType == null) {
            throw new IllegalArgumentException("A non-null value must be provided for attributeActionType");
        }
        this.attributeActionType = attributeActionType;
        String attributeName = builder.getAttributeName();
        if (attributeName == null) {
            throw new IllegalArgumentException("A non-null value must be provided for attributeName");
        }
        this.attributeName = attributeName;
        String attributeSource = builder.getAttributeSource();
        if (attributeSource == null) {
            throw new IllegalArgumentException("A non-null value must be provided for attributeSource");
        }
        this.attributeSource = attributeSource;
        this.attributeSourceId = builder.getAttributeSourceId();
        String countryCode = builder.getCountryCode();
        if (countryCode == null) {
            throw new IllegalArgumentException("A non-null value must be provided for countryCode");
        }
        this.countryCode = countryCode;
        this.fileUpdatedBySystem = builder.getFileUpdatedBySystem();
        this.fileUploadedByUser = builder.getFileUploadedByUser();
        String idType = builder.getIdType();
        if (idType == null) {
            throw new IllegalArgumentException("A non-null value must be provided for idType");
        }
        this.idType = idType;
        this.inputFileSignedUrl = builder.getInputFileSignedUrl();
        this.originalFileName = builder.getOriginalFileName();
        String placeIdType = builder.getPlaceIdType();
        if (placeIdType == null) {
            throw new IllegalArgumentException("A non-null value must be provided for placeIdType");
        }
        this.placeIdType = placeIdType;
        this.shouldStage = builder.getShouldStage();
        this.systemFileName = builder.getSystemFileName();
        this.timestamp = builder.getTimestamp();
        this.updateId = builder.getUpdateId();
        String userId = builder.getUserId();
        if (userId == null) {
            throw new IllegalArgumentException("A non-null value must be provided for userId");
        }
        this.userId = userId;
    }

    public /* synthetic */ AttributeUpdateMetaData(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public static /* synthetic */ AttributeUpdateMetaData copy$default(AttributeUpdateMetaData attributeUpdateMetaData, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: com.amazon.geostudiogam.model.AttributeUpdateMetaData.copy.1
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
        Builder builder = new Builder(attributeUpdateMetaData);
        block.invoke(builder);
        return builder.build();
    }

    public final AttributeUpdateMetaData copy(Function1<? super Builder, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Builder builder = new Builder(this);
        block.invoke(builder);
        return builder.build();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || AttributeUpdateMetaData.class != other.getClass()) {
            return false;
        }
        AttributeUpdateMetaData attributeUpdateMetaData = (AttributeUpdateMetaData) other;
        return Intrinsics.areEqual(this.attributeActionType, attributeUpdateMetaData.attributeActionType) && Intrinsics.areEqual(this.attributeName, attributeUpdateMetaData.attributeName) && Intrinsics.areEqual(this.attributeSource, attributeUpdateMetaData.attributeSource) && Intrinsics.areEqual(this.attributeSourceId, attributeUpdateMetaData.attributeSourceId) && Intrinsics.areEqual(this.countryCode, attributeUpdateMetaData.countryCode) && Intrinsics.areEqual(this.fileUpdatedBySystem, attributeUpdateMetaData.fileUpdatedBySystem) && Intrinsics.areEqual(this.fileUploadedByUser, attributeUpdateMetaData.fileUploadedByUser) && Intrinsics.areEqual(this.idType, attributeUpdateMetaData.idType) && Intrinsics.areEqual(this.inputFileSignedUrl, attributeUpdateMetaData.inputFileSignedUrl) && Intrinsics.areEqual(this.originalFileName, attributeUpdateMetaData.originalFileName) && Intrinsics.areEqual(this.placeIdType, attributeUpdateMetaData.placeIdType) && Intrinsics.areEqual(this.shouldStage, attributeUpdateMetaData.shouldStage) && Intrinsics.areEqual(this.systemFileName, attributeUpdateMetaData.systemFileName) && Intrinsics.areEqual(this.timestamp, attributeUpdateMetaData.timestamp) && Intrinsics.areEqual(this.updateId, attributeUpdateMetaData.updateId) && Intrinsics.areEqual(this.userId, attributeUpdateMetaData.userId);
    }

    public final AttributeActionType getAttributeActionType() {
        return this.attributeActionType;
    }

    public final String getAttributeName() {
        return this.attributeName;
    }

    public final String getAttributeSource() {
        return this.attributeSource;
    }

    public final String getAttributeSourceId() {
        return this.attributeSourceId;
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final String getFileUpdatedBySystem() {
        return this.fileUpdatedBySystem;
    }

    public final String getFileUploadedByUser() {
        return this.fileUploadedByUser;
    }

    public final String getIdType() {
        return this.idType;
    }

    public final String getInputFileSignedUrl() {
        return this.inputFileSignedUrl;
    }

    public final String getOriginalFileName() {
        return this.originalFileName;
    }

    public final String getPlaceIdType() {
        return this.placeIdType;
    }

    public final Boolean getShouldStage() {
        return this.shouldStage;
    }

    public final String getSystemFileName() {
        return this.systemFileName;
    }

    public final Long getTimestamp() {
        return this.timestamp;
    }

    public final String getUpdateId() {
        return this.updateId;
    }

    public final String getUserId() {
        return this.userId;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.attributeActionType.hashCode() * 31, 31, this.attributeName), 31, this.attributeSource);
        String str = this.attributeSourceId;
        int iM2 = c$$ExternalSyntheticOutline0.m((iM + (str != null ? str.hashCode() : 0)) * 31, 31, this.countryCode);
        String str2 = this.fileUpdatedBySystem;
        int iHashCode = (iM2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.fileUploadedByUser;
        int iM3 = c$$ExternalSyntheticOutline0.m((iHashCode + (str3 != null ? str3.hashCode() : 0)) * 31, 31, this.idType);
        String str4 = this.inputFileSignedUrl;
        int iHashCode2 = (iM3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.originalFileName;
        int iM4 = c$$ExternalSyntheticOutline0.m((iHashCode2 + (str5 != null ? str5.hashCode() : 0)) * 31, 31, this.placeIdType);
        Boolean bool = this.shouldStage;
        int iHashCode3 = (iM4 + (bool != null ? Boolean.hashCode(bool.booleanValue()) : 0)) * 31;
        String str6 = this.systemFileName;
        int iHashCode4 = (iHashCode3 + (str6 != null ? str6.hashCode() : 0)) * 31;
        Long l2 = this.timestamp;
        int iHashCode5 = (iHashCode4 + (l2 != null ? Long.hashCode(l2.longValue()) : 0)) * 31;
        String str7 = this.updateId;
        return this.userId.hashCode() + ((iHashCode5 + (str7 != null ? str7.hashCode() : 0)) * 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AttributeUpdateMetaData(");
        sb.append("attributeActionType=" + this.attributeActionType + ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "attributeName=", this.attributeName, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "attributeSource=", this.attributeSource, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "attributeSourceId=", this.attributeSourceId, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "countryCode=", this.countryCode, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "fileUpdatedBySystem=", this.fileUpdatedBySystem, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "fileUploadedByUser=", this.fileUploadedByUser, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "idType=", this.idType, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "inputFileSignedUrl=", this.inputFileSignedUrl, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "originalFileName=", this.originalFileName, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "placeIdType=", this.placeIdType, ",");
        AddressSuggestion$$ExternalSyntheticOutline0.m("shouldStage=", this.shouldStage, ",", sb);
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "systemFileName=", this.systemFileName, ",");
        sb.append("timestamp=" + this.timestamp + ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "updateId=", this.updateId, ",");
        return AccessAttributeData$$ExternalSyntheticOutline0.m(sb, "userId=", this.userId, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
