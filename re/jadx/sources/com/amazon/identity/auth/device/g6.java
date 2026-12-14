package com.amazon.identity.auth.device;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.VisibleForTesting;
import com.amazon.identity.auth.device.api.MAPAgeClassificationManager;
import com.amazon.identity.auth.device.api.MAPRegulationConfig;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class g6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h6 f1805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MAPAgeClassificationManager f1806b;

    public g6(Context context) {
        this(new MAPAgeClassificationManager(context), new h6(context));
    }

    @VisibleForTesting
    public g6(MAPAgeClassificationManager mAPAgeClassificationManager, h6 h6Var) {
        this.f1806b = mAPAgeClassificationManager;
        this.f1805a = h6Var;
    }

    public final String a(String str) {
        MAPAgeClassificationManager.AgeClassification age = null;
        try {
            Bundle bundleA = this.f1805a.a();
            if (bundleA != null && bundleA.getBoolean(MAPRegulationConfig.KEY_IS_AGE_VERIFICATION_REQUIRED)) {
                age = this.f1806b.getAge(null);
            }
        } catch (UnsupportedOperationException unused) {
            o7.b("InternalMAPAgeClassificationManager", "Age verification is not supported on this platform.");
        }
        if (age == null) {
            return str;
        }
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        builderBuildUpon.appendQueryParameter("age", age.toString());
        return builderBuildUpon.build().toString();
    }

    public final void a(Bundle bundle) {
        MAPAgeClassificationManager.AgeClassification age = null;
        try {
            Bundle bundleA = this.f1805a.a();
            if (bundleA != null && bundleA.getBoolean(MAPRegulationConfig.KEY_IS_AGE_VERIFICATION_REQUIRED)) {
                age = this.f1806b.getAge(null);
            }
        } catch (UnsupportedOperationException unused) {
            o7.b("InternalMAPAgeClassificationManager", "Age verification is not supported on this platform.");
        }
        if (age != null) {
            bundle.putString("age", age.toString());
        }
    }
}
