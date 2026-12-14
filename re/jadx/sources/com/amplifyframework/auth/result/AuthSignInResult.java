package com.amplifyframework.auth.result;

import androidx.annotation.NonNull;
import androidx.core.util.ObjectsCompat;
import com.amplifyframework.auth.result.step.AuthNextSignInStep;
import java.util.Objects;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes18.dex */
public final class AuthSignInResult {
    private final boolean isSignedIn;
    private final AuthNextSignInStep nextStep;

    public AuthSignInResult(boolean z2, @NonNull AuthNextSignInStep authNextSignInStep) {
        this.isSignedIn = z2;
        Objects.requireNonNull(authNextSignInStep);
        this.nextStep = authNextSignInStep;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && AuthSignInResult.class == obj.getClass()) {
            AuthSignInResult authSignInResult = (AuthSignInResult) obj;
            if (ObjectsCompat.equals(Boolean.valueOf(isSignedIn()), Boolean.valueOf(authSignInResult.isSignedIn())) && ObjectsCompat.equals(getNextStep(), authSignInResult.getNextStep())) {
                return true;
            }
        }
        return false;
    }

    @NonNull
    public AuthNextSignInStep getNextStep() {
        return this.nextStep;
    }

    public int hashCode() {
        return ObjectsCompat.hash(Boolean.valueOf(isSignedIn()), getNextStep());
    }

    public boolean isSignedIn() {
        return this.isSignedIn;
    }

    public String toString() {
        return "AuthSignInResult{isSignedIn=" + isSignedIn() + ", nextStep=" + getNextStep() + AbstractJsonLexerKt.END_OBJ;
    }
}
