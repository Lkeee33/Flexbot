package com.amazon.rabbit.android.instacheck.datamodels;

import com.amazon.identity.auth.device.api.MultipleAccountManager;
import com.amazon.rabbit.android.adaptiveguardrails.context.PhotoFeedbackThresholdNames;
import com.amazon.rabbit.android.data.feedback.dao.FeedbackDaoConstants;
import com.amazon.rabbit.android.shared.data.busey.ScheduleExtensionsKt;
import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'ON_LAWN' uses external variables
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
/* JADX INFO: compiled from: BodhiLabel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b)\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001b\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-¨\u0006."}, d2 = {"Lcom/amazon/rabbit/android/instacheck/datamodels/BodhiLabel;", "", "label", "", FeedbackDaoConstants.COL_FEEDBACK_TYPE, "Lcom/amazon/rabbit/android/instacheck/datamodels/PhotoFeedback;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Lcom/amazon/rabbit/android/instacheck/datamodels/PhotoFeedback;)V", "getLabel", "()Ljava/lang/String;", "getFeedbackType", "()Lcom/amazon/rabbit/android/instacheck/datamodels/PhotoFeedback;", "BLURRY", "DARK", "TOO_CLOSE", "PACKAGE_VISIBLE", "NEAR_GARAGE", "ON_LAWN", "IN_OPEN_SPACE", "NEAR_FENCE", "LOCKER", "MAILROOM", ScheduleExtensionsKt.WAREHOUSE, "MAILBOX", "IN_VEHICLE", "NEAR_VEHICLE", "IN_TRANSPORTER_HAND", "IN_CUSTOMER_HAND", "FACE", "HUMAN", "DOOR", "DOORMAT", "BOX", "PAPER_BAG", "PLASTIC_BAG", "BLUE_PLASTIC_MAILER", "GROCERY_BAGS", "TOTE", "PACKAGES", "RECEPTION_DESK", "STAIRCASE", "ADDRESS_LABEL", "GARBAGE", "PORCH", "C_NO_PACKAGE_VISIBLE", "C_IN_MAILBOX", "RabbitAndroidInstaCheck_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BodhiLabel {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ BodhiLabel[] $VALUES;
    public static final BodhiLabel BOX;
    public static final BodhiLabel IN_CUSTOMER_HAND;
    public static final BodhiLabel MAILBOX;
    public static final BodhiLabel NEAR_VEHICLE;
    public static final BodhiLabel ON_LAWN;
    public static final BodhiLabel STAIRCASE;
    private final PhotoFeedback feedbackType;
    private final String label;
    public static final BodhiLabel BLURRY = new BodhiLabel("BLURRY", 0, "blurry", PhotoFeedback.BLURRY);
    public static final BodhiLabel DARK = new BodhiLabel("DARK", 1, "dark", PhotoFeedback.DARK);
    public static final BodhiLabel TOO_CLOSE = new BodhiLabel("TOO_CLOSE", 2, "too-close", PhotoFeedback.TOO_CLOSE);
    public static final BodhiLabel PACKAGE_VISIBLE = new BodhiLabel("PACKAGE_VISIBLE", 3, "package-visible", null, 2, null);
    public static final BodhiLabel NEAR_GARAGE = new BodhiLabel("NEAR_GARAGE", 4, "near-garage", null, 2, null);
    public static final BodhiLabel IN_OPEN_SPACE = new BodhiLabel("IN_OPEN_SPACE", 6, "in-open-space", null, 2, null);
    public static final BodhiLabel NEAR_FENCE = new BodhiLabel("NEAR_FENCE", 7, "near-fence", null, 2, null);
    public static final BodhiLabel LOCKER = new BodhiLabel("LOCKER", 8, "locker", null, 2, null);
    public static final BodhiLabel MAILROOM = new BodhiLabel("MAILROOM", 9, "mailroom", null, 2, null);
    public static final BodhiLabel WAREHOUSE = new BodhiLabel(ScheduleExtensionsKt.WAREHOUSE, 10, "warehouse", null, 2, null);
    public static final BodhiLabel IN_VEHICLE = new BodhiLabel("IN_VEHICLE", 12, "in-vehicle", PhotoFeedback.IN_VEHICLE);
    public static final BodhiLabel IN_TRANSPORTER_HAND = new BodhiLabel("IN_TRANSPORTER_HAND", 14, "in-transporter-hand", null, 2, null);
    public static final BodhiLabel FACE = new BodhiLabel("FACE", 16, OptionalModuleUtils.FACE, null, 2, null);
    public static final BodhiLabel HUMAN = new BodhiLabel("HUMAN", 17, "human", PhotoFeedback.HUMAN_IN_PHOTO);
    public static final BodhiLabel DOOR = new BodhiLabel("DOOR", 18, "door", null, 2, 0 == true ? 1 : 0);
    public static final BodhiLabel DOORMAT = new BodhiLabel("DOORMAT", 19, "doormat", null, 2, null);
    public static final BodhiLabel PAPER_BAG = new BodhiLabel("PAPER_BAG", 21, "bag-paper", null, 2, null);
    public static final BodhiLabel PLASTIC_BAG = new BodhiLabel("PLASTIC_BAG", 22, "bag-plastic", null, 2, null);
    public static final BodhiLabel BLUE_PLASTIC_MAILER = new BodhiLabel("BLUE_PLASTIC_MAILER", 23, "mailer-blue-plastic", null, 2, null);
    public static final BodhiLabel GROCERY_BAGS = new BodhiLabel("GROCERY_BAGS", 24, "grocery-bags", null, 2, null);
    public static final BodhiLabel TOTE = new BodhiLabel("TOTE", 25, PhotoFeedbackThresholdNames.TOTE, PhotoFeedback.TOTE);
    public static final BodhiLabel PACKAGES = new BodhiLabel("PACKAGES", 26, MultipleAccountManager.SessionPackageMappingType.JSON_KEY_SESSION_PACKAGE_MAPPING_PACKAGES, 0 == true ? 1 : 0, 2, 0 == true ? 1 : 0);
    public static final BodhiLabel RECEPTION_DESK = new BodhiLabel("RECEPTION_DESK", 27, "at-reception-desk", null, 2, null);
    public static final BodhiLabel ADDRESS_LABEL = new BodhiLabel("ADDRESS_LABEL", 29, "address-label", null, 2, null);
    public static final BodhiLabel GARBAGE = new BodhiLabel("GARBAGE", 30, "garbage", null, 2, null);
    public static final BodhiLabel PORCH = new BodhiLabel("PORCH", 31, "porch", null, 2, null);
    public static final BodhiLabel C_NO_PACKAGE_VISIBLE = new BodhiLabel("C_NO_PACKAGE_VISIBLE", 32, "c_no_package_visible", PhotoFeedback.NO_PACKAGE_VISIBLE);
    public static final BodhiLabel C_IN_MAILBOX = new BodhiLabel("C_IN_MAILBOX", 33, "c_in_mailbox", PhotoFeedback.IN_MAILBOX);

    private static final /* synthetic */ BodhiLabel[] $values() {
        return new BodhiLabel[]{BLURRY, DARK, TOO_CLOSE, PACKAGE_VISIBLE, NEAR_GARAGE, ON_LAWN, IN_OPEN_SPACE, NEAR_FENCE, LOCKER, MAILROOM, WAREHOUSE, MAILBOX, IN_VEHICLE, NEAR_VEHICLE, IN_TRANSPORTER_HAND, IN_CUSTOMER_HAND, FACE, HUMAN, DOOR, DOORMAT, BOX, PAPER_BAG, PLASTIC_BAG, BLUE_PLASTIC_MAILER, GROCERY_BAGS, TOTE, PACKAGES, RECEPTION_DESK, STAIRCASE, ADDRESS_LABEL, GARBAGE, PORCH, C_NO_PACKAGE_VISIBLE, C_IN_MAILBOX};
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        ON_LAWN = new BodhiLabel("ON_LAWN", 5, "on-lawn-yard", null, 2, defaultConstructorMarker);
        int i2 = 2;
        PhotoFeedback photoFeedback = null;
        MAILBOX = new BodhiLabel("MAILBOX", 11, "in-mailbox", photoFeedback, i2, 0 == true ? 1 : 0);
        NEAR_VEHICLE = new BodhiLabel("NEAR_VEHICLE", 13, "near-vehicle", photoFeedback, i2, 0 == true ? 1 : 0);
        IN_CUSTOMER_HAND = new BodhiLabel("IN_CUSTOMER_HAND", 15, "in-customer-hand", null, 2, defaultConstructorMarker);
        BOX = new BodhiLabel("BOX", 20, "box", null, 2, defaultConstructorMarker);
        STAIRCASE = new BodhiLabel("STAIRCASE", 28, "staircase", null, 2, defaultConstructorMarker);
        BodhiLabel[] bodhiLabelArr$values = $values();
        $VALUES = bodhiLabelArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(bodhiLabelArr$values);
    }

    private BodhiLabel(String str, int i2, String str2, PhotoFeedback photoFeedback) {
        super(str, i2);
        this.label = str2;
        this.feedbackType = photoFeedback;
    }

    public /* synthetic */ BodhiLabel(String str, int i2, String str2, PhotoFeedback photoFeedback, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i2, str2, (i3 & 2) != 0 ? PhotoFeedback.EGREGIOUS : photoFeedback);
    }

    public static EnumEntries<BodhiLabel> getEntries() {
        return $ENTRIES;
    }

    public static BodhiLabel valueOf(String str) {
        return (BodhiLabel) Enum.valueOf(BodhiLabel.class, str);
    }

    public static BodhiLabel[] values() {
        return (BodhiLabel[]) $VALUES.clone();
    }

    public final PhotoFeedback getFeedbackType() {
        return this.feedbackType;
    }

    public final String getLabel() {
        return this.label;
    }
}
