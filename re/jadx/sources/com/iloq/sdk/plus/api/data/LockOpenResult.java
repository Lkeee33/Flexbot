package com.iloq.sdk.plus.api.data;

import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes16.dex */
public abstract class LockOpenResult {

    public static final class Failed extends LockOpenResult {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final LockType f3366c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f3367d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final LockOpenFailureReason f3368e;

        public Failed(LockType lockType, String str, LockOpenFailureReason reason) {
            Intrinsics.checkNotNullParameter(lockType, "lockType");
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.f3366c = lockType;
            this.f3367d = str;
            this.f3368e = reason;
        }

        public static Failed copy$default(Failed failed, LockType lockType, String str, LockOpenFailureReason reason, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                lockType = failed.f3366c;
            }
            if ((i2 & 2) != 0) {
                str = failed.f3367d;
            }
            if ((i2 & 4) != 0) {
                reason = failed.f3368e;
            }
            failed.getClass();
            Intrinsics.checkNotNullParameter(lockType, "lockType");
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new Failed(lockType, str, reason);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Failed)) {
                return false;
            }
            Failed failed = (Failed) obj;
            return this.f3366c == failed.f3366c && Intrinsics.areEqual(this.f3367d, failed.f3367d) && this.f3368e == failed.f3368e;
        }

        public final int hashCode() {
            int iHashCode = this.f3366c.hashCode() * 31;
            String str = this.f3367d;
            return this.f3368e.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
        }

        public final String toString() {
            return "Failed(lockType=" + this.f3366c + ", keyId=" + this.f3367d + ", reason=" + this.f3368e + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    public static final class InProgress extends LockOpenResult {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final LockType f3369c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f3370d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f3371e;

        public InProgress(LockType lockType, String str, int i2) {
            Intrinsics.checkNotNullParameter(lockType, "lockType");
            this.f3369c = lockType;
            this.f3370d = str;
            this.f3371e = i2;
        }

        public static InProgress copy$default(InProgress inProgress, LockType lockType, String str, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                lockType = inProgress.f3369c;
            }
            if ((i3 & 2) != 0) {
                str = inProgress.f3370d;
            }
            if ((i3 & 4) != 0) {
                i2 = inProgress.f3371e;
            }
            inProgress.getClass();
            Intrinsics.checkNotNullParameter(lockType, "lockType");
            return new InProgress(lockType, str, i2);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof InProgress)) {
                return false;
            }
            InProgress inProgress = (InProgress) obj;
            return this.f3369c == inProgress.f3369c && Intrinsics.areEqual(this.f3370d, inProgress.f3370d) && this.f3371e == inProgress.f3371e;
        }

        public final int hashCode() {
            int iHashCode = this.f3369c.hashCode() * 31;
            String str = this.f3370d;
            return Integer.hashCode(this.f3371e) + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("InProgress(lockType=");
            sb.append(this.f3369c);
            sb.append(", keyId=");
            sb.append(this.f3370d);
            sb.append(", progress=");
            return ExifInterface$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, this.f3371e, sb);
        }
    }

    public static final class Successful extends LockOpenResult {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final LockType f3372c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f3373d;

        public Successful(LockType lockType, String str) {
            Intrinsics.checkNotNullParameter(lockType, "lockType");
            this.f3372c = lockType;
            this.f3373d = str;
        }

        public static Successful copy$default(Successful successful, LockType lockType, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                lockType = successful.f3372c;
            }
            if ((i2 & 2) != 0) {
                str = successful.f3373d;
            }
            successful.getClass();
            Intrinsics.checkNotNullParameter(lockType, "lockType");
            return new Successful(lockType, str);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Successful)) {
                return false;
            }
            Successful successful = (Successful) obj;
            return this.f3372c == successful.f3372c && Intrinsics.areEqual(this.f3373d, successful.f3373d);
        }

        public final int hashCode() {
            int iHashCode = this.f3372c.hashCode() * 31;
            String str = this.f3373d;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public final String toString() {
            return "Successful(lockType=" + this.f3372c + ", keyId=" + this.f3373d + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    public static final class SuccessfulRequiresConfirmation extends LockOpenResult {
    }
}
