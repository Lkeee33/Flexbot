package com.amazon.rabbit.android.questionverification.weblab;

import com.amazon.rabbit.android.business.weblabs.WeblabClientType;
import com.amazon.rabbit.android.business.weblabs.WeblabId;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'OBD_METRICS_FIXES_PHOTO_CAPTURE_RATE' uses external variables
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
/* JADX INFO: compiled from: QuestionVerificationWeblab.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B%\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\f\u001a\u00020\u0004H\u0016J\b\u0010\r\u001a\u00020\u0007H\u0016J\b\u0010\u000e\u001a\u00020\u0004H\u0016J\b\u0010\u000f\u001a\u00020\u0004H\u0016J\n\u0010\u0010\u001a\u00020\u0004H\u0096\u0080\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\nj\u0002\b\u000b¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/questionverification/weblab/QuestionVerificationWeblab;", "Lcom/amazon/rabbit/android/business/weblabs/WeblabId;", "", "id", "", "defaultTreatment", "type", "Lcom/amazon/rabbit/android/business/weblabs/WeblabClientType;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/business/weblabs/WeblabClientType;)V", "PHOTO_VERIFICATION_SM_ML_PHOTO_FEEDBACK", "OBD_METRICS_FIXES_PHOTO_CAPTURE_RATE", "getDefaultTreatment", "getType", "getTag", "getName", "toString", "RabbitAndroidQuestionVerification_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class QuestionVerificationWeblab implements WeblabId {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ QuestionVerificationWeblab[] $VALUES;
    public static final QuestionVerificationWeblab OBD_METRICS_FIXES_PHOTO_CAPTURE_RATE;
    public static final QuestionVerificationWeblab PHOTO_VERIFICATION_SM_ML_PHOTO_FEEDBACK = new QuestionVerificationWeblab("PHOTO_VERIFICATION_SM_ML_PHOTO_FEEDBACK", 0, "RABBIT_ANDROID_PHOTO_VERIFICATION_SM_ML_PHOTO_FEEDBACK_1465851", null, null, 6, null);
    private final String defaultTreatment;
    private final String id;
    private final WeblabClientType type;

    private static final /* synthetic */ QuestionVerificationWeblab[] $values() {
        return new QuestionVerificationWeblab[]{PHOTO_VERIFICATION_SM_ML_PHOTO_FEEDBACK, OBD_METRICS_FIXES_PHOTO_CAPTURE_RATE};
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Object[] objArr = 0 == true ? 1 : 0;
        OBD_METRICS_FIXES_PHOTO_CAPTURE_RATE = new QuestionVerificationWeblab("OBD_METRICS_FIXES_PHOTO_CAPTURE_RATE", 1, "RABBIT_ANDROID_OBD_METRICS_FIXES_PHOTO_CAPTURE_RATE_1472887", objArr, null, 6, null);
        QuestionVerificationWeblab[] questionVerificationWeblabArr$values = $values();
        $VALUES = questionVerificationWeblabArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(questionVerificationWeblabArr$values);
    }

    private QuestionVerificationWeblab(String str, int i2, String str2, String str3, WeblabClientType weblabClientType) {
        super(str, i2);
        this.id = str2;
        this.defaultTreatment = str3;
        this.type = weblabClientType;
    }

    public /* synthetic */ QuestionVerificationWeblab(String str, int i2, String str2, String str3, WeblabClientType weblabClientType, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i2, str2, (i3 & 2) != 0 ? "C" : str3, (i3 & 4) != 0 ? WeblabClientType.LEGACY : weblabClientType);
    }

    public static EnumEntries<QuestionVerificationWeblab> getEntries() {
        return $ENTRIES;
    }

    public static QuestionVerificationWeblab valueOf(String str) {
        return (QuestionVerificationWeblab) Enum.valueOf(QuestionVerificationWeblab.class, str);
    }

    public static QuestionVerificationWeblab[] values() {
        return (QuestionVerificationWeblab[]) $VALUES.clone();
    }

    @Override // com.amazon.rabbit.android.business.weblabs.WeblabId
    public String getDefaultTreatment() {
        return this.defaultTreatment;
    }

    @Override // com.amazon.rabbit.android.business.weblabs.WeblabId
    /* JADX INFO: renamed from: getName, reason: from getter */
    public String getId() {
        return this.id;
    }

    @Override // com.amazon.rabbit.android.business.weblabs.WeblabId
    public String getTag() {
        return name();
    }

    @Override // com.amazon.rabbit.android.business.weblabs.WeblabId
    public WeblabClientType getType() {
        return this.type;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.id;
    }
}
