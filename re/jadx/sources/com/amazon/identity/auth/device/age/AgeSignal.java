package com.amazon.identity.auth.device.age;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.amazon.identity.auth.device.api.MAPAgeClassificationManager;
import com.amazon.identity.auth.device.o7;
import org.json.JSONObject;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'ADULT' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class AgeSignal {
    private static final /* synthetic */ AgeSignal[] $VALUES;
    public static final AgeSignal ADULT;
    private static final String KEY_THIRD_PARTY_AGE_CATEGORY = "third_party_age_category";
    public static final AgeSignal NO_SIGNAL;
    private static final String TAG = "AgeSignal";
    private final MAPAgeClassificationManager.AgeSignalCategory mCategory;
    private final MAPAgeClassificationManager.AgeClassification mClassification;
    public static final AgeSignal CHILD = new AgeSignal("CHILD", 0, MAPAgeClassificationManager.AgeClassification.CHILD, MAPAgeClassificationManager.AgeSignalCategory.CHILD);
    public static final AgeSignal TEEN = new AgeSignal("TEEN", 1, MAPAgeClassificationManager.AgeClassification.TEEN, MAPAgeClassificationManager.AgeSignalCategory.TEEN);

    private static /* synthetic */ AgeSignal[] $values() {
        return new AgeSignal[]{CHILD, TEEN, ADULT, NO_SIGNAL};
    }

    static {
        MAPAgeClassificationManager.AgeClassification ageClassification = MAPAgeClassificationManager.AgeClassification.ADULT;
        ADULT = new AgeSignal("ADULT", 2, ageClassification, MAPAgeClassificationManager.AgeSignalCategory.ADULT);
        NO_SIGNAL = new AgeSignal("NO_SIGNAL", 3, ageClassification, MAPAgeClassificationManager.AgeSignalCategory.NO_SIGNAL);
        $VALUES = $values();
    }

    private AgeSignal(String str, int i2, MAPAgeClassificationManager.AgeClassification ageClassification, MAPAgeClassificationManager.AgeSignalCategory ageSignalCategory) {
        super(str, i2);
        this.mClassification = ageClassification;
        this.mCategory = ageSignalCategory;
    }

    @VisibleForTesting
    public static AgeSignal fromAgeClassification(@NonNull MAPAgeClassificationManager.AgeClassification ageClassification) {
        for (AgeSignal ageSignal : values()) {
            if (ageSignal.mClassification == ageClassification && ageSignal != NO_SIGNAL) {
                return ageSignal;
            }
        }
        o7.d(TAG, "Unknown age classification");
        return NO_SIGNAL;
    }

    public static AgeSignal fromString(String str) {
        try {
            return valueOf(str);
        } catch (Exception e2) {
            o7.a(TAG, "Unable to parse age signal from string", e2);
            return NO_SIGNAL;
        }
    }

    public static AgeSignal getAgeSignalForBoundary(@Nullable Integer num, @Nullable Integer num2, @NonNull a aVar) {
        if (num != null || num2 != null) {
            return fromAgeClassification(aVar.a(num, num2));
        }
        o7.d(TAG, "Both lower and upper bounds are null, returning NO_SIGNAL");
        return NO_SIGNAL;
    }

    public static AgeSignal valueOf(String str) {
        return (AgeSignal) Enum.valueOf(AgeSignal.class, str);
    }

    public static AgeSignal[] values() {
        return (AgeSignal[]) $VALUES.clone();
    }

    public MAPAgeClassificationManager.AgeClassification getAgeClassification() {
        return this.mClassification;
    }

    public MAPAgeClassificationManager.AgeSignalCategory getAgeSignalCategory() {
        return this.mCategory;
    }

    public JSONObject getAgeSignalJson() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt(KEY_THIRD_PARTY_AGE_CATEGORY, toString());
            return jSONObject;
        } catch (Exception unused) {
            o7.a(TAG, "Unable to construct ageInfo Json, just returning null");
            return new JSONObject();
        }
    }
}
