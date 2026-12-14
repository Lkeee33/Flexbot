package com.amazon.identity.auth.device.api;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.amazon.identity.auth.device.ab;
import com.amazon.identity.auth.device.bb;
import com.amazon.identity.auth.device.ca;
import com.amazon.identity.auth.device.t7;
import com.amazon.identity.auth.device.ub;
import com.amazon.identity.auth.device.wc;
import com.amazon.identity.auth.device.ya;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public class MAPRegulationConfig {
    public static final String KEY_AGE_CLASSIFICATIONS = "key_age_classifications";
    public static final String KEY_AGE_GATES = "key_age_gates";
    public static final String KEY_IS_AGE_VERIFICATION_REQUIRED = "key_is_age_verification_required";
    public static final String KEY_OBLIGATIONS = "key_obligations";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f1271a;
    protected bb mRegulationLogicDefinition;

    /* JADX INFO: compiled from: DCP */
    public static final class PrivacyObligation implements Parcelable {
        public static final Parcelable.Creator<PrivacyObligation> CREATOR = new Parcelable.Creator<PrivacyObligation>() { // from class: com.amazon.identity.auth.device.api.MAPRegulationConfig.PrivacyObligation.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public PrivacyObligation createFromParcel(Parcel parcel) {
                return new PrivacyObligation(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public PrivacyObligation[] newArray(int i2) {
                return new PrivacyObligation[i2];
            }
        };
        private final boolean mApplicable;
        private final String mPrivacyScope;

        private PrivacyObligation(Parcel parcel) {
            this.mApplicable = parcel.readInt() == 1;
            this.mPrivacyScope = parcel.readString();
        }

        public PrivacyObligation(boolean z2, String str) {
            this.mApplicable = z2;
            this.mPrivacyScope = str;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String getPrivacyScope() {
            return this.mPrivacyScope;
        }

        public boolean isApplicable() {
            return this.mApplicable;
        }

        @NonNull
        public String toString() {
            return "PrivacyObligation{applicable=" + this.mApplicable + ", privacyScope=" + this.mPrivacyScope + VectorFormat.DEFAULT_SUFFIX;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i2) {
            parcel.writeInt(this.mApplicable ? 1 : 0);
            parcel.writeString(this.mPrivacyScope);
        }
    }

    public MAPRegulationConfig(Context context) {
        this.f1271a = context;
    }

    public MAPFuture<Bundle> getPrivacyRegulations(@Nullable Callback callback) {
        return getRegulationLogicDefinition().a(t7.a(wc.a("MAPRegulationConfig:getPrivacyRegulations"), callback, ub.a(this.f1271a), true));
    }

    public synchronized bb getRegulationLogicDefinition() {
        try {
            if (this.mRegulationLogicDefinition == null) {
                Context context = this.f1271a;
                this.mRegulationLogicDefinition = !ca.n(context) ? ab.b(context) : new ya();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.mRegulationLogicDefinition;
    }
}
