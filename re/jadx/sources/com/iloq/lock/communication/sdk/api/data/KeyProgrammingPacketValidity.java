package com.iloq.lock.communication.sdk.api.data;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes15.dex */
public interface KeyProgrammingPacketValidity {

    public static final class InvalidKeyPacket implements KeyProgrammingPacketValidity {
        public final String responseData;

        public InvalidKeyPacket(String str) {
            Intrinsics.checkNotNullParameter(str, "");
            this.responseData = str;
        }

        public static InvalidKeyPacket copy$default(InvalidKeyPacket invalidKeyPacket, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = invalidKeyPacket.responseData;
            }
            invalidKeyPacket.getClass();
            Intrinsics.checkNotNullParameter(str, "");
            return new InvalidKeyPacket(str);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof InvalidKeyPacket) && Intrinsics.areEqual(this.responseData, ((InvalidKeyPacket) obj).responseData);
        }

        public final int hashCode() {
            return this.responseData.hashCode();
        }

        public final String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("InvalidKeyPacket(responseData=", this.responseData, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/iloq/lock/communication/sdk/api/data/KeyProgrammingPacketValidity$InvalidOnlineCheckFailed;", "Lcom/iloq/lock/communication/sdk/api/data/KeyProgrammingPacketValidity;", "<init>", "()V"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class InvalidOnlineCheckFailed implements KeyProgrammingPacketValidity {
        public static final InvalidOnlineCheckFailed INSTANCE = new InvalidOnlineCheckFailed();

        private InvalidOnlineCheckFailed() {
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof InvalidOnlineCheckFailed);
        }

        public final int hashCode() {
            return -1302115976;
        }

        public final String toString() {
            return "InvalidOnlineCheckFailed";
        }
    }

    public static final class Valid implements KeyProgrammingPacketValidity {
        public final String responseData;

        public Valid(String str) {
            Intrinsics.checkNotNullParameter(str, "");
            this.responseData = str;
        }

        public static Valid copy$default(Valid valid, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = valid.responseData;
            }
            valid.getClass();
            Intrinsics.checkNotNullParameter(str, "");
            return new Valid(str);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Valid) && Intrinsics.areEqual(this.responseData, ((Valid) obj).responseData);
        }

        public final int hashCode() {
            return this.responseData.hashCode();
        }

        public final String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Valid(responseData=", this.responseData, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }
}
