package com.amazon.rabbit.remoteconfig.evaluator;

import com.amazon.identity.auth.device.api.MAPWebViewEventHelper;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ValidationResult.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0006HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/remoteconfig/evaluator/ValidationResult;", "", "valid", "", MAPWebViewEventHelper.KEY_ERRORS, "", "", "<init>", "(ZLjava/util/List;)V", "getValid", "()Z", "getErrors", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "appconfig-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ValidationResult {
    private final List<String> errors;
    private final boolean valid;

    public ValidationResult(boolean z2, List<String> errors) {
        Intrinsics.checkNotNullParameter(errors, "errors");
        this.valid = z2;
        this.errors = errors;
    }

    public /* synthetic */ ValidationResult(boolean z2, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(z2, (i2 & 2) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ValidationResult copy$default(ValidationResult validationResult, boolean z2, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = validationResult.valid;
        }
        if ((i2 & 2) != 0) {
            list = validationResult.errors;
        }
        return validationResult.copy(z2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getValid() {
        return this.valid;
    }

    public final List<String> component2() {
        return this.errors;
    }

    public final ValidationResult copy(boolean valid, List<String> errors) {
        Intrinsics.checkNotNullParameter(errors, "errors");
        return new ValidationResult(valid, errors);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ValidationResult)) {
            return false;
        }
        ValidationResult validationResult = (ValidationResult) other;
        return this.valid == validationResult.valid && Intrinsics.areEqual(this.errors, validationResult.errors);
    }

    public final List<String> getErrors() {
        return this.errors;
    }

    public final boolean getValid() {
        return this.valid;
    }

    public int hashCode() {
        return this.errors.hashCode() + (Boolean.hashCode(this.valid) * 31);
    }

    public String toString() {
        return "ValidationResult(valid=" + this.valid + ", errors=" + this.errors + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
