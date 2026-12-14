package com.amplifyframework.auth.result;

import androidx.annotation.NonNull;
import androidx.core.util.ObjectsCompat;
import com.amplifyframework.auth.result.step.AuthNextUpdateAttributeStep;
import java.util.Objects;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes18.dex */
public final class AuthUpdateAttributeResult {
    private final boolean isUpdated;
    private final AuthNextUpdateAttributeStep nextStep;

    public AuthUpdateAttributeResult(boolean z2, @NonNull AuthNextUpdateAttributeStep authNextUpdateAttributeStep) {
        this.isUpdated = z2;
        Objects.requireNonNull(authNextUpdateAttributeStep);
        this.nextStep = authNextUpdateAttributeStep;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && AuthUpdateAttributeResult.class == obj.getClass()) {
            AuthUpdateAttributeResult authUpdateAttributeResult = (AuthUpdateAttributeResult) obj;
            if (ObjectsCompat.equals(Boolean.valueOf(isUpdated()), Boolean.valueOf(authUpdateAttributeResult.isUpdated())) && ObjectsCompat.equals(getNextStep(), authUpdateAttributeResult.getNextStep())) {
                return true;
            }
        }
        return false;
    }

    @NonNull
    public AuthNextUpdateAttributeStep getNextStep() {
        return this.nextStep;
    }

    public int hashCode() {
        return ObjectsCompat.hash(Boolean.valueOf(isUpdated()), getNextStep());
    }

    public boolean isUpdated() {
        return this.isUpdated;
    }

    public String toString() {
        return "AuthUpdateAttributeResult{isUpdated=" + isUpdated() + ", nextStep=" + getNextStep() + AbstractJsonLexerKt.END_OBJ;
    }
}
