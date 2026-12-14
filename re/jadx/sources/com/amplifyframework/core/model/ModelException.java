package com.amplifyframework.core.model;

import androidx.room.RoomMasterTable$$ExternalSyntheticOutline0;
import com.amplifyframework.AmplifyException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ModelException.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\nB+\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u0007¢\u0006\u0004\b\b\u0010\t\u0082\u0001\u0001\u000b¨\u0006\f"}, d2 = {"Lcom/amplifyframework/core/model/ModelException;", "Lcom/amplifyframework/AmplifyException;", "message", "", "recoverySuggestion", "cause", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V", "PropertyPathNotFound", "Lcom/amplifyframework/core/model/ModelException$PropertyPathNotFound;", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class ModelException extends AmplifyException {

    /* JADX INFO: compiled from: ModelException.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/amplifyframework/core/model/ModelException$PropertyPathNotFound;", "Lcom/amplifyframework/core/model/ModelException;", "modelName", "", "cause", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "(Ljava/lang/String;Ljava/lang/Exception;)V", "getModelName", "()Ljava/lang/String;", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class PropertyPathNotFound extends ModelException {
        private final String modelName;

        public PropertyPathNotFound(String str, Exception exc) {
            super(RoomMasterTable$$ExternalSyntheticOutline0.m(str, "modelName", "The root property path for the model ", str, " could not be found"), "Check if the model types were generated with the latest Amplify CLI and try again", exc, null);
            this.modelName = str;
        }

        public /* synthetic */ PropertyPathNotFound(String str, Exception exc, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i2 & 2) != 0 ? null : exc);
        }

        public final String getModelName() {
            return this.modelName;
        }
    }

    private ModelException(String str, String str2, Exception exc) {
        super(str, exc, str2);
    }

    public /* synthetic */ ModelException(String str, String str2, Exception exc, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i2 & 4) != 0 ? null : exc, null);
    }

    public /* synthetic */ ModelException(String str, String str2, Exception exc, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, exc);
    }
}
