package com.amplifyframework.predictions.models;

import androidx.camera.core.impl.utils.Exif$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amplifyframework.annotations.InternalAmplifyApi;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FaceLivenessSessionInformation.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u000b\fB\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\n\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b\u0082\u0001\u0002\r\u000e¨\u0006\u000f"}, d2 = {"Lcom/amplifyframework/predictions/models/Challenge;", "", "name", "", "version", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getVersion", "toQueryParamString", "FaceMovementChallenge", "FaceMovementAndLightChallenge", "Lcom/amplifyframework/predictions/models/Challenge$FaceMovementAndLightChallenge;", "Lcom/amplifyframework/predictions/models/Challenge$FaceMovementChallenge;", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@InternalAmplifyApi
public abstract class Challenge {
    private final String name;
    private final String version;

    /* JADX INFO: compiled from: FaceLivenessSessionInformation.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amplifyframework/predictions/models/Challenge$FaceMovementAndLightChallenge;", "Lcom/amplifyframework/predictions/models/Challenge;", "version", "", "<init>", "(Ljava/lang/String;)V", "getVersion", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @InternalAmplifyApi
    public static final /* data */ class FaceMovementAndLightChallenge extends Challenge {
        private final String version;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FaceMovementAndLightChallenge(String version) {
            super("FaceMovementAndLightChallenge", version, null);
            Intrinsics.checkNotNullParameter(version, "version");
            this.version = version;
        }

        public static /* synthetic */ FaceMovementAndLightChallenge copy$default(FaceMovementAndLightChallenge faceMovementAndLightChallenge, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = faceMovementAndLightChallenge.version;
            }
            return faceMovementAndLightChallenge.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getVersion() {
            return this.version;
        }

        public final FaceMovementAndLightChallenge copy(String version) {
            Intrinsics.checkNotNullParameter(version, "version");
            return new FaceMovementAndLightChallenge(version);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FaceMovementAndLightChallenge) && Intrinsics.areEqual(this.version, ((FaceMovementAndLightChallenge) other).version);
        }

        @Override // com.amplifyframework.predictions.models.Challenge
        public String getVersion() {
            return this.version;
        }

        public int hashCode() {
            return this.version.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("FaceMovementAndLightChallenge(version=", this.version, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: FaceLivenessSessionInformation.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amplifyframework/predictions/models/Challenge$FaceMovementChallenge;", "Lcom/amplifyframework/predictions/models/Challenge;", "version", "", "<init>", "(Ljava/lang/String;)V", "getVersion", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @InternalAmplifyApi
    public static final /* data */ class FaceMovementChallenge extends Challenge {
        private final String version;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FaceMovementChallenge(String version) {
            super("FaceMovementChallenge", version, null);
            Intrinsics.checkNotNullParameter(version, "version");
            this.version = version;
        }

        public static /* synthetic */ FaceMovementChallenge copy$default(FaceMovementChallenge faceMovementChallenge, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = faceMovementChallenge.version;
            }
            return faceMovementChallenge.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getVersion() {
            return this.version;
        }

        public final FaceMovementChallenge copy(String version) {
            Intrinsics.checkNotNullParameter(version, "version");
            return new FaceMovementChallenge(version);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FaceMovementChallenge) && Intrinsics.areEqual(this.version, ((FaceMovementChallenge) other).version);
        }

        @Override // com.amplifyframework.predictions.models.Challenge
        public String getVersion() {
            return this.version;
        }

        public int hashCode() {
            return this.version.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("FaceMovementChallenge(version=", this.version, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private Challenge(String str, String str2) {
        this.name = str;
        this.version = str2;
    }

    public /* synthetic */ Challenge(String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2);
    }

    public final String getName() {
        return this.name;
    }

    public String getVersion() {
        return this.version;
    }

    public final String toQueryParamString() {
        return Exif$$ExternalSyntheticOutline0.m(this.name, "_", getVersion());
    }
}
