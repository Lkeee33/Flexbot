package com.amazon.identity.auth.device.api;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.amazon.identity.auth.device.age.AgeClassificationLogic;
import com.amazon.identity.auth.device.ca;
import com.amazon.identity.auth.device.t0;
import com.amazon.identity.auth.device.t7;
import com.amazon.identity.auth.device.u0;
import com.amazon.identity.auth.device.ub;
import com.amazon.identity.auth.device.wc;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class MAPAgeClassificationManager {
    public static final String KEY_ACTOR_MAPPING = "actor_mapping_key";
    public static final String KEY_ACTOR_PROGRAM_ID = "key_program_id";
    public static final String KEY_IS_PCA_AWARE = "key_is_pca_aware";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f1213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private u0 f1214b;

    /* JADX INFO: compiled from: DCP */
    public enum AgeClassification {
        ADULT,
        TEEN,
        CHILD
    }

    /* JADX INFO: compiled from: DCP */
    public interface AgeClassificationListener {
        void onAgeClassificationChanged(AgeClassification ageClassification, AgeClassification ageClassification2);
    }

    /* JADX INFO: compiled from: DCP */
    public enum AgeSignalCategory {
        ADULT,
        TEEN,
        CHILD,
        NO_SIGNAL
    }

    public MAPAgeClassificationManager(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f1213a = applicationContext;
        initializeMAP(applicationContext);
    }

    @Deprecated
    public static MAPAgeClassificationManager getInstance(Context context) {
        return new MAPAgeClassificationManager(context);
    }

    public final synchronized u0 a() {
        try {
            if (this.f1214b == null) {
                Context context = this.f1213a;
                this.f1214b = !ca.n(context) ? AgeClassificationLogic.b(context) : new t0();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f1214b;
    }

    public AgeClassification getAge(@Nullable Bundle bundle) {
        wc wcVarA = wc.a("MAPAgeClassificationManager:getAge");
        try {
            AgeClassification ageClassificationA = a().a(bundle);
            if (ageClassificationA == null) {
                wcVarA.d("NoAge");
            } else {
                wcVarA.d("WithAge");
            }
            return ageClassificationA;
        } finally {
            wcVarA.a();
        }
    }

    public AgeSignalCategory getAgeSignalCategory() {
        wc wcVarA = wc.a("MAPAgeClassificationManager:getAgeSignalCategory");
        try {
            AgeSignalCategory ageSignalCategoryB = a().b();
            if (ageSignalCategoryB == AgeSignalCategory.NO_SIGNAL) {
                wcVarA.d("NoAgeSignal");
            } else {
                wcVarA.d("WithAgeSignal");
            }
            return ageSignalCategoryB;
        } finally {
            wcVarA.a();
        }
    }

    @VisibleForTesting
    public void initializeMAP(Context context) {
        MAPInit mAPInit = MAPInit.getInstance(context);
        if (mAPInit != null) {
            mAPInit.initialize();
        }
    }

    public void registerAgeClassificationListener(@NonNull AgeClassificationListener ageClassificationListener) {
        wc wcVarA = wc.a("MAPAgeClassificationManager:registerAgeClassificationListener");
        try {
            a().a(ageClassificationListener);
        } finally {
            wcVarA.a();
        }
    }

    public void unregisterAgeClassificationListener() {
        wc wcVarA = wc.a("MAPAgeClassificationManager:unregisterAgeClassificationListener");
        try {
            a().a();
        } finally {
            wcVarA.a();
        }
    }

    public MAPFuture<Bundle> updateAge(@Nullable Integer num, @Nullable Integer num2, @Nullable Bundle bundle, @Nullable Callback callback) {
        return a().a(num, num2, bundle, t7.a(wc.a("MAPAgeClassificationManager:updateAge"), callback, ub.a(this.f1213a), true));
    }
}
