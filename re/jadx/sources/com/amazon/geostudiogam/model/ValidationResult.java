package com.amazon.geostudiogam.model;

import com.amazon.identity.auth.device.api.MAPWebViewEventHelper;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ValidationResult.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0002\u001f B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0013\u001a\u00020\u00002\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00110\u0010H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014R\u001f\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u001b\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006!"}, d2 = {"Lcom/amazon/geostudiogam/model/ValidationResult;", "", "Lcom/amazon/geostudiogam/model/ValidationResult$Builder;", "builder", "<init>", "(Lcom/amazon/geostudiogam/model/ValidationResult$Builder;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lkotlin/Function1;", "", "block", "copy", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/geostudiogam/model/ValidationResult;", "", MAPWebViewEventHelper.KEY_ERRORS, "Ljava/util/List;", "getErrors", "()Ljava/util/List;", "Lcom/amazon/geostudiogam/model/ResultStatus;", "status", "Lcom/amazon/geostudiogam/model/ResultStatus;", "getStatus", "()Lcom/amazon/geostudiogam/model/ResultStatus;", "Companion", "Builder", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ValidationResult {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final List<String> errors;
    private final ResultStatus status;

    /* JADX INFO: compiled from: ValidationResult.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0011\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\u0006J\b\u0010\u0014\u001a\u00020\u0005H\u0001J\r\u0010\u0015\u001a\u00020\u0000H\u0000¢\u0006\u0002\b\u0016R\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/amazon/geostudiogam/model/ValidationResult$Builder;", "", "<init>", "()V", "x", "Lcom/amazon/geostudiogam/model/ValidationResult;", "(Lcom/amazon/geostudiogam/model/ValidationResult;)V", MAPWebViewEventHelper.KEY_ERRORS, "", "", "getErrors", "()Ljava/util/List;", "setErrors", "(Ljava/util/List;)V", "status", "Lcom/amazon/geostudiogam/model/ResultStatus;", "getStatus", "()Lcom/amazon/geostudiogam/model/ResultStatus;", "setStatus", "(Lcom/amazon/geostudiogam/model/ResultStatus;)V", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "correctErrors", "correctErrors$GeoStudioGAMKotlinClient", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private List<String> errors;
        private ResultStatus status;

        public Builder() {
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Builder(ValidationResult x2) {
            this();
            Intrinsics.checkNotNullParameter(x2, "x");
            this.errors = x2.getErrors();
            this.status = x2.getStatus();
        }

        public final ValidationResult build() {
            return new ValidationResult(this, null);
        }

        public final Builder correctErrors$GeoStudioGAMKotlinClient() {
            if (this.status == null) {
                this.status = new ResultStatus.SdkUnknown("no value provided");
            }
            return this;
        }

        public final List<String> getErrors() {
            return this.errors;
        }

        public final ResultStatus getStatus() {
            return this.status;
        }

        public final void setErrors(List<String> list) {
            this.errors = list;
        }

        public final void setStatus(ResultStatus resultStatus) {
            this.status = resultStatus;
        }
    }

    /* JADX INFO: compiled from: ValidationResult.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\t\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0086\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/geostudiogam/model/ValidationResult$Companion;", "", "<init>", "()V", "Lkotlin/Function1;", "Lcom/amazon/geostudiogam/model/ValidationResult$Builder;", "", "block", "Lcom/amazon/geostudiogam/model/ValidationResult;", "invoke", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/geostudiogam/model/ValidationResult;", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ValidationResult invoke(Function1<? super Builder, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            Builder builder = new Builder();
            block.invoke(builder);
            return builder.build();
        }
    }

    private ValidationResult(Builder builder) {
        this.errors = builder.getErrors();
        ResultStatus status = builder.getStatus();
        if (status == null) {
            throw new IllegalArgumentException("A non-null value must be provided for status");
        }
        this.status = status;
    }

    public /* synthetic */ ValidationResult(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public static /* synthetic */ ValidationResult copy$default(ValidationResult validationResult, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: com.amazon.geostudiogam.model.ValidationResult.copy.1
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
        Builder builder = new Builder(validationResult);
        block.invoke(builder);
        return builder.build();
    }

    public final ValidationResult copy(Function1<? super Builder, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Builder builder = new Builder(this);
        block.invoke(builder);
        return builder.build();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || ValidationResult.class != other.getClass()) {
            return false;
        }
        ValidationResult validationResult = (ValidationResult) other;
        return Intrinsics.areEqual(this.errors, validationResult.errors) && Intrinsics.areEqual(this.status, validationResult.status);
    }

    public final List<String> getErrors() {
        return this.errors;
    }

    public final ResultStatus getStatus() {
        return this.status;
    }

    public int hashCode() {
        List<String> list = this.errors;
        return this.status.hashCode() + ((list != null ? list.hashCode() : 0) * 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ValidationResult(");
        AttributeData$$ExternalSyntheticOutline0.m("errors=", ",", sb, this.errors);
        sb.append("status=" + this.status);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
