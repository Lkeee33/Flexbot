package com.amplifyframework.ui.liveness.model;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FaceLivenessDetectionException.kt */
/* JADX INFO: loaded from: classes25.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0011\b\u0017\u0018\u00002\u00020\u0001:\t\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/amplifyframework/ui/liveness/model/FaceLivenessDetectionException;", "", "message", "", "recoverySuggestion", "throwable", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "getMessage", "()Ljava/lang/String;", "getRecoverySuggestion", "getThrowable", "()Ljava/lang/Throwable;", "SessionNotFoundException", "AccessDeniedException", "CameraPermissionDeniedException", "SessionTimedOutException", "UnsupportedChallengeTypeException", "UserCancelledException", "VideoEncodingException", "VideoMuxingException", "FaceInOvalMatchExceededTimeLimitException", "liveness_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class FaceLivenessDetectionException {
    public static final int $stable = 8;
    private final String message;
    private final String recoverySuggestion;
    private final Throwable throwable;

    /* JADX INFO: compiled from: FaceLivenessDetectionException.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B'\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/amplifyframework/ui/liveness/model/FaceLivenessDetectionException$AccessDeniedException;", "Lcom/amplifyframework/ui/liveness/model/FaceLivenessDetectionException;", "message", "", "recoverySuggestion", "throwable", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "liveness_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AccessDeniedException extends FaceLivenessDetectionException {
        public static final int $stable = 8;

        public AccessDeniedException() {
            this(null, null, null, 7, null);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AccessDeniedException(String message, String recoverySuggestion, Throwable th) {
            super(message, recoverySuggestion, th);
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(recoverySuggestion, "recoverySuggestion");
        }

        public /* synthetic */ AccessDeniedException(String str, String str2, Throwable th, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "Not authorized to perform a face liveness check." : str, (i2 & 2) != 0 ? "Valid credentials are required for the face liveness check." : str2, (i2 & 4) != 0 ? null : th);
        }
    }

    /* JADX INFO: compiled from: FaceLivenessDetectionException.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B'\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/amplifyframework/ui/liveness/model/FaceLivenessDetectionException$CameraPermissionDeniedException;", "Lcom/amplifyframework/ui/liveness/model/FaceLivenessDetectionException;", "message", "", "recoverySuggestion", "throwable", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "liveness_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CameraPermissionDeniedException extends FaceLivenessDetectionException {
        public static final int $stable = 8;

        public CameraPermissionDeniedException() {
            this(null, null, null, 7, null);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CameraPermissionDeniedException(String message, String recoverySuggestion, Throwable th) {
            super(message, recoverySuggestion, th);
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(recoverySuggestion, "recoverySuggestion");
        }

        public /* synthetic */ CameraPermissionDeniedException(String str, String str2, Throwable th, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "Camera permissions have not been granted." : str, (i2 & 2) != 0 ? "Prompt the user to grant camera permission." : str2, (i2 & 4) != 0 ? null : th);
        }
    }

    /* JADX INFO: compiled from: FaceLivenessDetectionException.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amplifyframework/ui/liveness/model/FaceLivenessDetectionException$FaceInOvalMatchExceededTimeLimitException;", "Lcom/amplifyframework/ui/liveness/model/FaceLivenessDetectionException;", "<init>", "()V", "liveness_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class FaceInOvalMatchExceededTimeLimitException extends FaceLivenessDetectionException {
        public static final int $stable = 8;

        public FaceInOvalMatchExceededTimeLimitException() {
            super("Face did not match oval within time limit.", null, null, 6, null);
        }
    }

    /* JADX INFO: compiled from: FaceLivenessDetectionException.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B'\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/amplifyframework/ui/liveness/model/FaceLivenessDetectionException$SessionNotFoundException;", "Lcom/amplifyframework/ui/liveness/model/FaceLivenessDetectionException;", "message", "", "recoverySuggestion", "throwable", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "liveness_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SessionNotFoundException extends FaceLivenessDetectionException {
        public static final int $stable = 8;

        public SessionNotFoundException() {
            this(null, null, null, 7, null);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SessionNotFoundException(String message, String recoverySuggestion, Throwable th) {
            super(message, recoverySuggestion, th);
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(recoverySuggestion, "recoverySuggestion");
        }

        public /* synthetic */ SessionNotFoundException(String str, String str2, Throwable th, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "Session not found." : str, (i2 & 2) != 0 ? "Enter a valid session ID." : str2, (i2 & 4) != 0 ? null : th);
        }
    }

    /* JADX INFO: compiled from: FaceLivenessDetectionException.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B'\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/amplifyframework/ui/liveness/model/FaceLivenessDetectionException$SessionTimedOutException;", "Lcom/amplifyframework/ui/liveness/model/FaceLivenessDetectionException;", "message", "", "recoverySuggestion", "throwable", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "liveness_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SessionTimedOutException extends FaceLivenessDetectionException {
        public static final int $stable = 8;

        public SessionTimedOutException() {
            this(null, null, null, 7, null);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SessionTimedOutException(String message, String recoverySuggestion, Throwable th) {
            super(message, recoverySuggestion, th);
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(recoverySuggestion, "recoverySuggestion");
        }

        public /* synthetic */ SessionTimedOutException(String str, String str2, Throwable th, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "Session timed out." : str, (i2 & 2) != 0 ? "Retry the face liveness check and prompt the user to follow the on screen instructions." : str2, (i2 & 4) != 0 ? null : th);
        }
    }

    /* JADX INFO: compiled from: FaceLivenessDetectionException.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B'\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/amplifyframework/ui/liveness/model/FaceLivenessDetectionException$UnsupportedChallengeTypeException;", "Lcom/amplifyframework/ui/liveness/model/FaceLivenessDetectionException;", "message", "", "recoverySuggestion", "throwable", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "liveness_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class UnsupportedChallengeTypeException extends FaceLivenessDetectionException {
        public static final int $stable = 8;

        public UnsupportedChallengeTypeException() {
            this(null, null, null, 7, null);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UnsupportedChallengeTypeException(String message, String recoverySuggestion, Throwable th) {
            super(message, recoverySuggestion, th);
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(recoverySuggestion, "recoverySuggestion");
        }

        public /* synthetic */ UnsupportedChallengeTypeException(String str, String str2, Throwable th, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "Received an unsupported ChallengeType from the backend." : str, (i2 & 2) != 0 ? "Verify that the Challenges configured in your backend are supported by this library." : str2, (i2 & 4) != 0 ? null : th);
        }
    }

    /* JADX INFO: compiled from: FaceLivenessDetectionException.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B'\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/amplifyframework/ui/liveness/model/FaceLivenessDetectionException$UserCancelledException;", "Lcom/amplifyframework/ui/liveness/model/FaceLivenessDetectionException;", "message", "", "recoverySuggestion", "throwable", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "liveness_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class UserCancelledException extends FaceLivenessDetectionException {
        public static final int $stable = 8;

        public UserCancelledException() {
            this(null, null, null, 7, null);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UserCancelledException(String message, String recoverySuggestion, Throwable th) {
            super(message, recoverySuggestion, th);
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(recoverySuggestion, "recoverySuggestion");
        }

        public /* synthetic */ UserCancelledException(String str, String str2, Throwable th, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "User cancelled the face liveness check." : str, (i2 & 2) != 0 ? "Retry the face liveness check." : str2, (i2 & 4) != 0 ? null : th);
        }
    }

    /* JADX INFO: compiled from: FaceLivenessDetectionException.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B'\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/amplifyframework/ui/liveness/model/FaceLivenessDetectionException$VideoEncodingException;", "Lcom/amplifyframework/ui/liveness/model/FaceLivenessDetectionException;", "message", "", "recoverySuggestion", "throwable", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "liveness_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class VideoEncodingException extends FaceLivenessDetectionException {
        public static final int $stable = 8;

        public VideoEncodingException() {
            this(null, null, null, 7, null);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VideoEncodingException(String message, String recoverySuggestion, Throwable th) {
            super(message, recoverySuggestion, th);
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(recoverySuggestion, "recoverySuggestion");
        }

        public /* synthetic */ VideoEncodingException(String str, String str2, Throwable th, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "Video encoding failed." : str, (i2 & 2) != 0 ? "The device may not support video encoding. Please try again or use a different device." : str2, (i2 & 4) != 0 ? null : th);
        }
    }

    /* JADX INFO: compiled from: FaceLivenessDetectionException.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B'\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/amplifyframework/ui/liveness/model/FaceLivenessDetectionException$VideoMuxingException;", "Lcom/amplifyframework/ui/liveness/model/FaceLivenessDetectionException;", "message", "", "recoverySuggestion", "throwable", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "liveness_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class VideoMuxingException extends FaceLivenessDetectionException {
        public static final int $stable = 8;

        public VideoMuxingException() {
            this(null, null, null, 7, null);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VideoMuxingException(String message, String recoverySuggestion, Throwable th) {
            super(message, recoverySuggestion, th);
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(recoverySuggestion, "recoverySuggestion");
        }

        public /* synthetic */ VideoMuxingException(String str, String str2, Throwable th, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "Video muxer creation failed." : str, (i2 & 2) != 0 ? "Retry the face liveness check." : str2, (i2 & 4) != 0 ? null : th);
        }
    }

    public FaceLivenessDetectionException(String message, String recoverySuggestion, Throwable th) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(recoverySuggestion, "recoverySuggestion");
        this.message = message;
        this.recoverySuggestion = recoverySuggestion;
        this.throwable = th;
    }

    public /* synthetic */ FaceLivenessDetectionException(String str, String str2, Throwable th, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? "Retry the face liveness check." : str2, (i2 & 4) != 0 ? null : th);
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getRecoverySuggestion() {
        return this.recoverySuggestion;
    }

    public final Throwable getThrowable() {
        return this.throwable;
    }
}
