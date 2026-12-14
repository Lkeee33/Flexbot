package com.amazon.rabbit.android.shared;

import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import com.amazon.rabbit.android.shared.audio.BeepManager;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'SUCCESS' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: ValidationType.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B3\b\u0002\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/shared/ValidationType;", "", "drawableRes", "", "colorRes", "beepProfile", "Lcom/amazon/rabbit/android/shared/audio/BeepManager$BeepProfile;", "adjustedAlpha", "<init>", "(Ljava/lang/String;IIILcom/amazon/rabbit/android/shared/audio/BeepManager$BeepProfile;Ljava/lang/Integer;)V", "getDrawableRes", "()I", "getColorRes", "getBeepProfile", "()Lcom/amazon/rabbit/android/shared/audio/BeepManager$BeepProfile;", "getAdjustedAlpha", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "SUCCESS", "SUCCESS_WITH_CALLOUT", "WARNING", "FAILURE", "LOADING", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ValidationType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ValidationType[] $VALUES;
    public static final ValidationType FAILURE;
    public static final ValidationType LOADING;
    public static final ValidationType SUCCESS;
    public static final ValidationType SUCCESS_WITH_CALLOUT;
    public static final ValidationType WARNING;
    private final Integer adjustedAlpha;
    private final BeepManager.BeepProfile beepProfile;
    private final int colorRes;
    private final int drawableRes;

    private static final /* synthetic */ ValidationType[] $values() {
        return new ValidationType[]{SUCCESS, SUCCESS_WITH_CALLOUT, WARNING, FAILURE, LOADING};
    }

    static {
        int i2 = R.drawable.confirm;
        int i3 = R.color.meridianGreen500;
        BeepManager.BeepProfile beepProfile = BeepManager.BeepProfile.SUCCESS;
        SUCCESS = new ValidationType("SUCCESS", 0, i2, i3, beepProfile, 128);
        SUCCESS_WITH_CALLOUT = new ValidationType("SUCCESS_WITH_CALLOUT", 1, R.drawable.confirm, R.color.banner_affirmative_callout, beepProfile, null, 8, null);
        int i4 = R.drawable.error;
        int i5 = R.color.banner_neutral;
        BeepManager.BeepProfile beepProfile2 = BeepManager.BeepProfile.ERROR;
        WARNING = new ValidationType("WARNING", 2, i4, i5, beepProfile2, null, 8, null);
        FAILURE = new ValidationType("FAILURE", 3, R.drawable.error, R.color.meridianRed500, beepProfile2, 100);
        LOADING = new ValidationType("LOADING", 4, R.drawable.confirm, R.color.banner_neutral, null, null, 8, null);
        ValidationType[] validationTypeArr$values = $values();
        $VALUES = validationTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(validationTypeArr$values);
    }

    private ValidationType(@DrawableRes String str, @ColorRes int i2, int i3, int i4, BeepManager.BeepProfile beepProfile, Integer num) {
        super(str, i2);
        this.drawableRes = i3;
        this.colorRes = i4;
        this.beepProfile = beepProfile;
        this.adjustedAlpha = num;
    }

    public /* synthetic */ ValidationType(String str, int i2, int i3, int i4, BeepManager.BeepProfile beepProfile, Integer num, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i2, i3, i4, beepProfile, (i5 & 8) != 0 ? null : num);
    }

    public static EnumEntries<ValidationType> getEntries() {
        return $ENTRIES;
    }

    public static ValidationType valueOf(String str) {
        return (ValidationType) Enum.valueOf(ValidationType.class, str);
    }

    public static ValidationType[] values() {
        return (ValidationType[]) $VALUES.clone();
    }

    public final Integer getAdjustedAlpha() {
        return this.adjustedAlpha;
    }

    public final BeepManager.BeepProfile getBeepProfile() {
        return this.beepProfile;
    }

    public final int getColorRes() {
        return this.colorRes;
    }

    public final int getDrawableRes() {
        return this.drawableRes;
    }
}
