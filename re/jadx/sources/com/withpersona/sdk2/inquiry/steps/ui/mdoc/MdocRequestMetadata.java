package com.withpersona.sdk2.inquiry.steps.ui.mdoc;

import a.G$$ExternalSyntheticOutline0;
import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.ASN1Encoding;

/* JADX INFO: compiled from: MdocRequestMetadata.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0001\u0004¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/withpersona/sdk2/inquiry/steps/ui/mdoc/MdocRequestMetadata;", "Landroid/os/Parcelable;", "GoogleWalletRequestMetadata", "IdType", "Lcom/withpersona/sdk2/inquiry/steps/ui/mdoc/MdocRequestMetadata$GoogleWalletRequestMetadata;", "ui-step-renderer_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MdocRequestMetadata extends Parcelable {

    /* JADX INFO: compiled from: MdocRequestMetadata.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/steps/ui/mdoc/MdocRequestMetadata$GoogleWalletRequestMetadata;", "Lcom/withpersona/sdk2/inquiry/steps/ui/mdoc/MdocRequestMetadata;", "ui-step-renderer_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class GoogleWalletRequestMetadata implements MdocRequestMetadata {
        public static final Parcelable.Creator<GoogleWalletRequestMetadata> CREATOR = new Creator();
        public final IdType idType;
        public final String nonce;
        public final String requestJson;

        /* JADX INFO: compiled from: MdocRequestMetadata.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<GoogleWalletRequestMetadata> {
            @Override // android.os.Parcelable.Creator
            public final GoogleWalletRequestMetadata createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new GoogleWalletRequestMetadata(parcel.readString(), IdType.valueOf(parcel.readString()), parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            public final GoogleWalletRequestMetadata[] newArray(int i2) {
                return new GoogleWalletRequestMetadata[i2];
            }
        }

        public GoogleWalletRequestMetadata(String nonce, IdType idType, String requestJson) {
            Intrinsics.checkNotNullParameter(nonce, "nonce");
            Intrinsics.checkNotNullParameter(idType, "idType");
            Intrinsics.checkNotNullParameter(requestJson, "requestJson");
            this.nonce = nonce;
            this.idType = idType;
            this.requestJson = requestJson;
        }

        public static GoogleWalletRequestMetadata copy$default(GoogleWalletRequestMetadata googleWalletRequestMetadata, String nonce, IdType idType, String requestJson, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                nonce = googleWalletRequestMetadata.nonce;
            }
            if ((i2 & 2) != 0) {
                idType = googleWalletRequestMetadata.idType;
            }
            if ((i2 & 4) != 0) {
                requestJson = googleWalletRequestMetadata.requestJson;
            }
            googleWalletRequestMetadata.getClass();
            Intrinsics.checkNotNullParameter(nonce, "nonce");
            Intrinsics.checkNotNullParameter(idType, "idType");
            Intrinsics.checkNotNullParameter(requestJson, "requestJson");
            return new GoogleWalletRequestMetadata(nonce, idType, requestJson);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof GoogleWalletRequestMetadata)) {
                return false;
            }
            GoogleWalletRequestMetadata googleWalletRequestMetadata = (GoogleWalletRequestMetadata) obj;
            return Intrinsics.areEqual(this.nonce, googleWalletRequestMetadata.nonce) && this.idType == googleWalletRequestMetadata.idType && Intrinsics.areEqual(this.requestJson, googleWalletRequestMetadata.requestJson);
        }

        public final int hashCode() {
            return this.requestJson.hashCode() + ((this.idType.hashCode() + (this.nonce.hashCode() * 31)) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("GoogleWalletRequestMetadata(nonce=");
            sb.append(this.nonce);
            sb.append(", idType=");
            sb.append(this.idType);
            sb.append(", requestJson=");
            return G$$ExternalSyntheticOutline0.m(sb, this.requestJson, CrashDetailKeys.CLOSED_PARENTHESIS);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i2) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.nonce);
            dest.writeString(this.idType.name());
            dest.writeString(this.requestJson);
        }
    }

    /* JADX INFO: compiled from: MdocRequestMetadata.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/withpersona/sdk2/inquiry/steps/ui/mdoc/MdocRequestMetadata$IdType;", "", "<init>", "(Ljava/lang/String;I)V", ASN1Encoding.DL, "PP", "ui-step-renderer_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum IdType {
        DL,
        PP;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<IdType> getEntries() {
            return $ENTRIES;
        }
    }
}
