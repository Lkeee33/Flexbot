package com.amplifyframework;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.ObjectsCompat;
import com.amplifyframework.annotations.InternalAmplifyApi;
import java.util.Objects;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes18.dex */
public class AmplifyException extends Exception {

    @InternalAmplifyApi
    public static final String RECOVERY_SUGGESTION_WITH_THROWABLE = "See the attached exception for more details";
    public static final String REPORT_BUG_TO_AWS_SUGGESTION = "There is a possibility that there is a bug if this error persists. Please take a look at \nhttps://github.com/aws-amplify/amplify-android/issues to see if there are any existing issues that \nmatch your scenario, and file an issue with the details of the bug if there isn't.";
    public static final String TODO_RECOVERY_SUGGESTION = "Sorry, we don’t have a recovery suggestion for this error.";
    private static final long serialVersionUID = 1;
    private final String recoverySuggestion;

    public AmplifyException(@NonNull String str, @NonNull String str2) {
        super(str);
        Objects.requireNonNull(str2);
        this.recoverySuggestion = str2;
    }

    public AmplifyException(@NonNull String str, @Nullable Throwable th, @NonNull String str2) {
        super(str, th);
        Objects.requireNonNull(str2);
        this.recoverySuggestion = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof AmplifyException)) {
            AmplifyException amplifyException = (AmplifyException) obj;
            if (ObjectsCompat.equals(getRecoverySuggestion(), amplifyException.getRecoverySuggestion()) && ObjectsCompat.equals(getMessage(), amplifyException.getMessage()) && ObjectsCompat.equals(getCause(), amplifyException.getCause())) {
                return true;
            }
        }
        return false;
    }

    @NonNull
    public final String getRecoverySuggestion() {
        return this.recoverySuggestion;
    }

    public int hashCode() {
        return ObjectsCompat.hash(getRecoverySuggestion(), getMessage(), getCause());
    }

    @Override // java.lang.Throwable
    public String toString() {
        return getClass().getSimpleName() + "{message=" + getMessage() + ", cause=" + getCause() + ", recoverySuggestion=" + getRecoverySuggestion() + AbstractJsonLexerKt.END_OBJ;
    }
}
