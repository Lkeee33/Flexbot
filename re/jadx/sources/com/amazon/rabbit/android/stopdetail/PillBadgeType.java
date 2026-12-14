package com.amazon.rabbit.android.stopdetail;

import com.amazon.meridian.icon.MeridianIcon;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'VerifyAge' uses external variables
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
/* JADX INFO: compiled from: PresentStopDetailViewState.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/stopdetail/PillBadgeType;", "", "textResId", "", ExtendedNewsfeedRow.ICON, "Lcom/amazon/meridian/icon/MeridianIcon$Icon;", "<init>", "(Ljava/lang/String;IILcom/amazon/meridian/icon/MeridianIcon$Icon;)V", "getTextResId", "()I", "getIcon", "()Lcom/amazon/meridian/icon/MeridianIcon$Icon;", "VerifyAge", "CollectCash", "GetSignature", "VerifyOTP", "RequireAttendant", "PhotoRequired", "LastHundredYardsStopDetailAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PillBadgeType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PillBadgeType[] $VALUES;
    public static final PillBadgeType CollectCash;
    public static final PillBadgeType GetSignature;
    public static final PillBadgeType PhotoRequired;
    public static final PillBadgeType RequireAttendant;
    public static final PillBadgeType VerifyAge;
    public static final PillBadgeType VerifyOTP;
    private final MeridianIcon.Icon icon;
    private final int textResId;

    private static final /* synthetic */ PillBadgeType[] $values() {
        return new PillBadgeType[]{VerifyAge, CollectCash, GetSignature, VerifyOTP, RequireAttendant, PhotoRequired};
    }

    static {
        int i2 = R.string.substop_requirement_verify_age;
        MeridianIcon.Icon icon = MeridianIcon.Icon.USER;
        VerifyAge = new PillBadgeType("VerifyAge", 0, i2, icon);
        CollectCash = new PillBadgeType("CollectCash", 1, R.string.substop_requirement_collect_cash, MeridianIcon.Icon.CREDIT_CARD);
        GetSignature = new PillBadgeType("GetSignature", 2, R.string.substop_requirement_get_signature, MeridianIcon.Icon.PENCIL);
        VerifyOTP = new PillBadgeType("VerifyOTP", 3, R.string.substop_requirement_verify_otp, MeridianIcon.Icon.LOCK);
        RequireAttendant = new PillBadgeType("RequireAttendant", 4, R.string.substop_requirement_recipient_required, icon);
        PhotoRequired = new PillBadgeType("PhotoRequired", 5, R.string.delivery_proof_photo_required, MeridianIcon.Icon.CAMERA);
        PillBadgeType[] pillBadgeTypeArr$values = $values();
        $VALUES = pillBadgeTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(pillBadgeTypeArr$values);
    }

    private PillBadgeType(String str, int i2, int i3, MeridianIcon.Icon icon) {
        super(str, i2);
        this.textResId = i3;
        this.icon = icon;
    }

    public static EnumEntries<PillBadgeType> getEntries() {
        return $ENTRIES;
    }

    public static PillBadgeType valueOf(String str) {
        return (PillBadgeType) Enum.valueOf(PillBadgeType.class, str);
    }

    public static PillBadgeType[] values() {
        return (PillBadgeType[]) $VALUES.clone();
    }

    public final MeridianIcon.Icon getIcon() {
        return this.icon;
    }

    public final int getTextResId() {
        return this.textResId;
    }
}
