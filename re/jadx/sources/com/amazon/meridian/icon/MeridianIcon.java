package com.amazon.meridian.icon;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.ColorInt;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.databinding.BindingMethod;
import androidx.databinding.BindingMethods;
import com.amazon.geostudio.sdk.adapter.MetricsAdapter;
import com.amazon.meridian.R;
import com.amazon.meridian.badge.MeridianBadge;
import com.amazon.meridian.theme.MeridianThemeKt;
import com.amazon.rabbit.android.onroad.stops.notifications.ReattemptStopsDialogHelper;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import com.amazon.rabbitkirchhoff.locationcadence.LocationCadenceConstants;
import com.amazon.visualnav.internal.ui.tripsafety.TripSafetyMetricConstants;
import java.util.NoSuchElementException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.eac.EACTags;

/* JADX INFO: compiled from: MeridianIcon.kt */
/* JADX INFO: loaded from: classes26.dex */
@BindingMethods({@BindingMethod(attribute = "meridianIconTint", method = "setTint", type = MeridianIcon.class), @BindingMethod(attribute = "meridianIconTintStateList", method = "setTintStateList", type = MeridianIcon.class), @BindingMethod(attribute = "meridianIconInvert", method = "setInverted", type = MeridianIcon.class), @BindingMethod(attribute = "meridianIconIcon", method = "setIcon", type = MeridianIcon.class), @BindingMethod(attribute = "meridianIconCustomIcon", method = "setCustomIcon", type = MeridianIcon.class), @BindingMethod(attribute = "meridianBadgeValue", method = "setBadgeValue", type = MeridianIcon.class), @BindingMethod(attribute = "meridianBadgeMaxValue", method = "setBadgeMaxValue", type = MeridianIcon.class), @BindingMethod(attribute = "meridianBadgeType", method = "setBadgeType", type = MeridianIcon.class)})
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0010\u0015\n\u0002\b\n\b\u0017\u0018\u0000 G2\u00020\u0001:\u0002GHB\u001d\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u0015J\u0010\u0010/\u001a\u00020-2\b\u00100\u001a\u0004\u0018\u00010\u0018J\u0010\u00101\u001a\u00020-2\b\u00102\u001a\u0004\u0018\u00010$J\u0015\u00103\u001a\u00020-2\b\u00104\u001a\u0004\u0018\u00010\u001d¢\u0006\u0002\u00105J\u0015\u00106\u001a\u00020-2\b\u00107\u001a\u0004\u0018\u00010\u001d¢\u0006\u0002\u00105J\u000e\u00108\u001a\u00020-2\u0006\u00109\u001a\u00020\u001aJ\u0010\u0010:\u001a\u00020-2\b\b\u0001\u0010;\u001a\u00020\u001dJ\u0016\u0010<\u001a\u00020-2\u0006\u0010=\u001a\u00020+2\u0006\u0010>\u001a\u00020?J\b\u0010@\u001a\u00020-H\u0002J\b\u0010A\u001a\u00020-H\u0002J\b\u0010B\u001a\u00020-H\u0002J\b\u0010C\u001a\u00020-H\u0002J\b\u0010D\u001a\u00020-H\u0002J\b\u0010E\u001a\u00020-H\u0002J\b\u0010F\u001a\u00020\u001aH\u0002R#\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR#\u0010\u000f\u001a\n \n*\u0004\u0018\u00010\u00100\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082D¢\u0006\u0002\n\u0000R\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u001fR\u000e\u0010 \u001a\u00020\u001dX\u0082D¢\u0006\u0002\n\u0000R\u0012\u0010!\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u001fR\u000e\u0010\"\u001a\u00020\u001dX\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u001dX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010(\u001a\u0004\u0018\u00010)X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006I"}, d2 = {"Lcom/amazon/meridian/icon/MeridianIcon;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "mIconImage", "Landroidx/appcompat/widget/AppCompatImageView;", "kotlin.jvm.PlatformType", "getMIconImage", "()Landroidx/appcompat/widget/AppCompatImageView;", "mIconImage$delegate", "Lkotlin/Lazy;", "mBadge", "Lcom/amazon/meridian/badge/MeridianBadge;", "getMBadge", "()Lcom/amazon/meridian/badge/MeridianBadge;", "mBadge$delegate", "mDefaultIcon", "Lcom/amazon/meridian/icon/MeridianIcon$Icon;", "mIcon", "mCustomIcon", "Landroid/graphics/drawable/Drawable;", "mDefaultInvert", "", "mInvert", "mDefaultMaxBadgeValue", "", "mBadgeMaxValue", "Ljava/lang/Integer;", "mBadgeNoValue", "mBadgeValue", "mBadgeNoType", "mBadgeType", "Lcom/amazon/meridian/badge/MeridianBadge$Type;", "mNoTint", "mTint", "mAutoApplyTintForTheme", "mNoTintStateList", "", "mTintStateList", "Landroid/content/res/ColorStateList;", "setIcon", "", ExtendedNewsfeedRow.ICON, "setCustomIcon", "customIcon", "setBadgeType", "badgeType", "setBadgeValue", "badgeValue", "(Ljava/lang/Integer;)V", "setBadgeMaxValue", "badgeMaxValue", "setInverted", "inverted", "setTint", "tint", "setTintStateList", "tintStateList", "currentStateSet", "", "handleTint", "handleTintOrInversion", "handleInversion", "updateBadgeForIcon", "updateBadge", "updateLayoutForIcon", "anyBadgeAttributePresent", "Companion", "Icon", "RDSMeridianAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class MeridianIcon extends ConstraintLayout {
    private static final String TAG = "MeridianIcon";
    public static final int mNoIconIndex = -1;
    private boolean mAutoApplyTintForTheme;

    /* JADX INFO: renamed from: mBadge$delegate, reason: from kotlin metadata */
    private final Lazy mBadge;
    private Integer mBadgeMaxValue;
    private final int mBadgeNoType;
    private final int mBadgeNoValue;
    private MeridianBadge.Type mBadgeType;
    private Integer mBadgeValue;
    private Drawable mCustomIcon;
    private final Icon mDefaultIcon;
    private final boolean mDefaultInvert;
    private final int mDefaultMaxBadgeValue;
    private Icon mIcon;

    /* JADX INFO: renamed from: mIconImage$delegate, reason: from kotlin metadata */
    private final Lazy mIconImage;
    private boolean mInvert;
    private final int mNoTint;
    private final Void mNoTintStateList;
    private int mTint;
    private ColorStateList mTintStateList;

    /* JADX INFO: compiled from: MeridianIcon.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\bu\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=j\u0002\b>j\u0002\b?j\u0002\b@j\u0002\bAj\u0002\bBj\u0002\bCj\u0002\bDj\u0002\bEj\u0002\bFj\u0002\bGj\u0002\bHj\u0002\bIj\u0002\bJj\u0002\bKj\u0002\bLj\u0002\bMj\u0002\bNj\u0002\bOj\u0002\bPj\u0002\bQj\u0002\bRj\u0002\bSj\u0002\bTj\u0002\bUj\u0002\bVj\u0002\bWj\u0002\bXj\u0002\bYj\u0002\bZj\u0002\b[j\u0002\b\\j\u0002\b]j\u0002\b^j\u0002\b_j\u0002\b`j\u0002\baj\u0002\bbj\u0002\bcj\u0002\bdj\u0002\bej\u0002\bfj\u0002\bgj\u0002\bhj\u0002\bij\u0002\bjj\u0002\bkj\u0002\blj\u0002\bmj\u0002\bnj\u0002\boj\u0002\bpj\u0002\bqj\u0002\brj\u0002\bsj\u0002\btj\u0002\buj\u0002\bvj\u0002\bwj\u0002\bx¨\u0006y"}, d2 = {"Lcom/amazon/meridian/icon/MeridianIcon$Icon;", "Lcom/amazon/meridian/icon/IconInterface;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "ALERT_KNOCKOUT", "ALERT", "ARROW_DOWN_SMALL", "ARROW_DOWN_LARGE", "ARROW_LEFT_SMALL", "ARROW_LEFT_LARGE", "ARROW_RIGHT_SMALL", "ARROW_RIGHT_LARGE", "ARROW_UP_SMALL", "ARROW_UP_LARGE", "ASLEEP", "BELL", "BRIGHTNESS", "BULB", "CALENDAR", "CARET_DOWN", "CARET_LEFT", "CARET_RIGHT", "CARET_UP", "CHAT", "CHECK_CIRCLE", "CHECK_KNOCKOUT", "CHECK_SMALL", "CHECK_LARGE", "CHEVRON_DOUBLE_LEFT", "CHEVRON_DOUBLE_RIGHT", "CHEVRON_DOWN_SMALL", "CHEVRON_DOWN_LARGE", "CHEVRON_LEFT_SMALL", "CHEVRON_LEFT_LARGE", "CHEVRON_RIGHT_SMALL", "CHEVRON_RIGHT_LARGE", "CHEVRON_SELECT", "CHEVRON_UP_SMALL", "CHEVRON_UP_LARGE", "CLOCK", "CLOSE_CIRCLE", "CLOSE_KNOCKOUT", TripSafetyMetricConstants.DISMISS_SOURCE_CLOSE, "COG", "COLLAPSE", "CREDIT_CARD", "DASHBOARD", "DELETE", "DOCUMENT", "DOWNLOAD_SMALL", "DOWNLOAD_LARGE", "EDIT", "EXCLAMATION_POINT", "EXPAND", "EXPORT_SMALL", "EXPORT_LARGE", "FILTER", "FLASH", "GEO_PIN", "GRID", "HANDLE", "HEART", "HELP_KNOCKOUT", "HELP", "INFO_KNOCKOUT", "INFO", LocationCadenceConstants.STREAM_LOCATION, "MAIL", "MENU_MEATBALL", "MENU", MetricsAdapter.NAMESPACE, "MINUS_CIRCLE", "MINUS_KNOCKOUT", "MINUS", "PENCIL", "PLUS_CIRCLE", "PLUS_KNOCKOUT", "PLUS", "PRINT", "REDO", "REFRESH", "SEARCH", "SHARE", "SIGN_OUT", "SORT_ASCENDING", "SORT_DESCENDING", "STAR", "SYNC", "TRAINING", "TRASH", "UNDO", "UPLOAD_SMALL", "UPLOAD_LARGE", "USER", "VEHICLE", ReattemptStopsDialogHelper.TYPE_VIEW, "THUMBS_DOWN", "THUMBS_UP", "SIGNAL_0", "SIGNAL_100", "SIGNAL_25", "SIGNAL_50", "SIGNAL_75", "SOUND_OFF", "SOUND_ON", "LOCK", "BUILDING", "DIRECTIONS", "CAMERA", "CAMERA_ROLL", "CIRCLE", "CROSS", "SQUARE", "GEO_PIN_SMALL", "ARROW_MIDDLE", "TEXT", "RDSMeridianAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Icon implements IconInterface {
        ALERT_KNOCKOUT(0),
        ALERT(1),
        ARROW_DOWN_SMALL(2),
        ARROW_DOWN_LARGE(3),
        ARROW_LEFT_SMALL(4),
        ARROW_LEFT_LARGE(5),
        ARROW_RIGHT_SMALL(6),
        ARROW_RIGHT_LARGE(7),
        ARROW_UP_SMALL(8),
        ARROW_UP_LARGE(9),
        ASLEEP(10),
        BELL(11),
        BRIGHTNESS(12),
        BULB(13),
        CALENDAR(14),
        CARET_DOWN(15),
        CARET_LEFT(16),
        CARET_RIGHT(17),
        CARET_UP(18),
        CHAT(19),
        CHECK_CIRCLE(20),
        CHECK_KNOCKOUT(21),
        CHECK_SMALL(22),
        CHECK_LARGE(23),
        CHEVRON_DOUBLE_LEFT(24),
        CHEVRON_DOUBLE_RIGHT(25),
        CHEVRON_DOWN_SMALL(26),
        CHEVRON_DOWN_LARGE(27),
        CHEVRON_LEFT_SMALL(28),
        CHEVRON_LEFT_LARGE(29),
        CHEVRON_RIGHT_SMALL(30),
        CHEVRON_RIGHT_LARGE(31),
        CHEVRON_SELECT(32),
        CHEVRON_UP_SMALL(33),
        CHEVRON_UP_LARGE(34),
        CLOCK(35),
        CLOSE_CIRCLE(36),
        CLOSE_KNOCKOUT(37),
        CLOSE(38),
        COG(39),
        COLLAPSE(40),
        CREDIT_CARD(41),
        DASHBOARD(42),
        DELETE(43),
        DOCUMENT(44),
        DOWNLOAD_SMALL(45),
        DOWNLOAD_LARGE(46),
        EDIT(47),
        EXCLAMATION_POINT(48),
        EXPAND(49),
        EXPORT_SMALL(50),
        EXPORT_LARGE(51),
        FILTER(52),
        FLASH(53),
        GEO_PIN(54),
        GRID(55),
        HANDLE(56),
        HEART(57),
        HELP_KNOCKOUT(58),
        HELP(59),
        INFO_KNOCKOUT(60),
        INFO(61),
        LOCATION(62),
        MAIL(63),
        MENU_MEATBALL(64),
        MENU(65),
        METRICS(66),
        MINUS_CIRCLE(67),
        MINUS_KNOCKOUT(68),
        MINUS(69),
        PENCIL(70),
        PLUS_CIRCLE(71),
        PLUS_KNOCKOUT(72),
        PLUS(73),
        PRINT(74),
        REDO(75),
        REFRESH(76),
        SEARCH(77),
        SHARE(78),
        SIGN_OUT(79),
        SORT_ASCENDING(80),
        SORT_DESCENDING(81),
        STAR(82),
        SYNC(83),
        TRAINING(84),
        TRASH(85),
        UNDO(86),
        UPLOAD_SMALL(87),
        UPLOAD_LARGE(88),
        USER(89),
        VEHICLE(90),
        VIEW(91),
        THUMBS_DOWN(92),
        THUMBS_UP(93),
        SIGNAL_0(94),
        SIGNAL_100(95),
        SIGNAL_25(96),
        SIGNAL_50(97),
        SIGNAL_75(98),
        SOUND_OFF(99),
        SOUND_ON(100),
        LOCK(101),
        BUILDING(102),
        DIRECTIONS(103),
        CAMERA(104),
        CAMERA_ROLL(105),
        CIRCLE(106),
        CROSS(107),
        SQUARE(108),
        GEO_PIN_SMALL(109),
        ARROW_MIDDLE(110),
        TEXT(111);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final int value;

        Icon(int i2) {
            this.value = i2;
        }

        public static EnumEntries<Icon> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: MeridianIcon.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Icon.values().length];
            try {
                iArr[Icon.ALERT_KNOCKOUT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Icon.ALERT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Icon.ARROW_DOWN_SMALL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Icon.ARROW_DOWN_LARGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Icon.ARROW_LEFT_SMALL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Icon.ARROW_LEFT_LARGE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Icon.ARROW_RIGHT_SMALL.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[Icon.ARROW_MIDDLE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[Icon.ARROW_RIGHT_LARGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[Icon.ARROW_UP_SMALL.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[Icon.ARROW_UP_LARGE.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[Icon.ASLEEP.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[Icon.BELL.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[Icon.BRIGHTNESS.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[Icon.BUILDING.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[Icon.BULB.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[Icon.CALENDAR.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[Icon.CAMERA.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[Icon.CAMERA_ROLL.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[Icon.CARET_DOWN.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[Icon.CARET_LEFT.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[Icon.CARET_RIGHT.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[Icon.CARET_UP.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[Icon.CHAT.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[Icon.CHECK_CIRCLE.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[Icon.CHECK_KNOCKOUT.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr[Icon.CHECK_SMALL.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr[Icon.CHECK_LARGE.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr[Icon.CHEVRON_DOUBLE_LEFT.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr[Icon.CHEVRON_DOUBLE_RIGHT.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr[Icon.CHEVRON_DOWN_SMALL.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr[Icon.CHEVRON_DOWN_LARGE.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr[Icon.CHEVRON_LEFT_SMALL.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr[Icon.CHEVRON_LEFT_LARGE.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr[Icon.CHEVRON_RIGHT_SMALL.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr[Icon.CHEVRON_RIGHT_LARGE.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                iArr[Icon.CHEVRON_SELECT.ordinal()] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                iArr[Icon.CHEVRON_UP_SMALL.ordinal()] = 38;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                iArr[Icon.CHEVRON_UP_LARGE.ordinal()] = 39;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                iArr[Icon.CIRCLE.ordinal()] = 40;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                iArr[Icon.CLOCK.ordinal()] = 41;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                iArr[Icon.CLOSE_CIRCLE.ordinal()] = 42;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                iArr[Icon.CLOSE_KNOCKOUT.ordinal()] = 43;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                iArr[Icon.CLOSE.ordinal()] = 44;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                iArr[Icon.COG.ordinal()] = 45;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                iArr[Icon.COLLAPSE.ordinal()] = 46;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                iArr[Icon.CREDIT_CARD.ordinal()] = 47;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                iArr[Icon.CROSS.ordinal()] = 48;
            } catch (NoSuchFieldError unused48) {
            }
            try {
                iArr[Icon.DASHBOARD.ordinal()] = 49;
            } catch (NoSuchFieldError unused49) {
            }
            try {
                iArr[Icon.DELETE.ordinal()] = 50;
            } catch (NoSuchFieldError unused50) {
            }
            try {
                iArr[Icon.DIRECTIONS.ordinal()] = 51;
            } catch (NoSuchFieldError unused51) {
            }
            try {
                iArr[Icon.DOCUMENT.ordinal()] = 52;
            } catch (NoSuchFieldError unused52) {
            }
            try {
                iArr[Icon.DOWNLOAD_SMALL.ordinal()] = 53;
            } catch (NoSuchFieldError unused53) {
            }
            try {
                iArr[Icon.DOWNLOAD_LARGE.ordinal()] = 54;
            } catch (NoSuchFieldError unused54) {
            }
            try {
                iArr[Icon.EDIT.ordinal()] = 55;
            } catch (NoSuchFieldError unused55) {
            }
            try {
                iArr[Icon.EXCLAMATION_POINT.ordinal()] = 56;
            } catch (NoSuchFieldError unused56) {
            }
            try {
                iArr[Icon.EXPAND.ordinal()] = 57;
            } catch (NoSuchFieldError unused57) {
            }
            try {
                iArr[Icon.EXPORT_SMALL.ordinal()] = 58;
            } catch (NoSuchFieldError unused58) {
            }
            try {
                iArr[Icon.EXPORT_LARGE.ordinal()] = 59;
            } catch (NoSuchFieldError unused59) {
            }
            try {
                iArr[Icon.FILTER.ordinal()] = 60;
            } catch (NoSuchFieldError unused60) {
            }
            try {
                iArr[Icon.FLASH.ordinal()] = 61;
            } catch (NoSuchFieldError unused61) {
            }
            try {
                iArr[Icon.GEO_PIN.ordinal()] = 62;
            } catch (NoSuchFieldError unused62) {
            }
            try {
                iArr[Icon.GEO_PIN_SMALL.ordinal()] = 63;
            } catch (NoSuchFieldError unused63) {
            }
            try {
                iArr[Icon.GRID.ordinal()] = 64;
            } catch (NoSuchFieldError unused64) {
            }
            try {
                iArr[Icon.HANDLE.ordinal()] = 65;
            } catch (NoSuchFieldError unused65) {
            }
            try {
                iArr[Icon.HEART.ordinal()] = 66;
            } catch (NoSuchFieldError unused66) {
            }
            try {
                iArr[Icon.HELP_KNOCKOUT.ordinal()] = 67;
            } catch (NoSuchFieldError unused67) {
            }
            try {
                iArr[Icon.HELP.ordinal()] = 68;
            } catch (NoSuchFieldError unused68) {
            }
            try {
                iArr[Icon.INFO_KNOCKOUT.ordinal()] = 69;
            } catch (NoSuchFieldError unused69) {
            }
            try {
                iArr[Icon.INFO.ordinal()] = 70;
            } catch (NoSuchFieldError unused70) {
            }
            try {
                iArr[Icon.LOCATION.ordinal()] = 71;
            } catch (NoSuchFieldError unused71) {
            }
            try {
                iArr[Icon.LOCK.ordinal()] = 72;
            } catch (NoSuchFieldError unused72) {
            }
            try {
                iArr[Icon.MAIL.ordinal()] = 73;
            } catch (NoSuchFieldError unused73) {
            }
            try {
                iArr[Icon.MENU_MEATBALL.ordinal()] = 74;
            } catch (NoSuchFieldError unused74) {
            }
            try {
                iArr[Icon.MENU.ordinal()] = 75;
            } catch (NoSuchFieldError unused75) {
            }
            try {
                iArr[Icon.METRICS.ordinal()] = 76;
            } catch (NoSuchFieldError unused76) {
            }
            try {
                iArr[Icon.MINUS_CIRCLE.ordinal()] = 77;
            } catch (NoSuchFieldError unused77) {
            }
            try {
                iArr[Icon.MINUS_KNOCKOUT.ordinal()] = 78;
            } catch (NoSuchFieldError unused78) {
            }
            try {
                iArr[Icon.MINUS.ordinal()] = 79;
            } catch (NoSuchFieldError unused79) {
            }
            try {
                iArr[Icon.PENCIL.ordinal()] = 80;
            } catch (NoSuchFieldError unused80) {
            }
            try {
                iArr[Icon.PLUS_CIRCLE.ordinal()] = 81;
            } catch (NoSuchFieldError unused81) {
            }
            try {
                iArr[Icon.PLUS_KNOCKOUT.ordinal()] = 82;
            } catch (NoSuchFieldError unused82) {
            }
            try {
                iArr[Icon.PLUS.ordinal()] = 83;
            } catch (NoSuchFieldError unused83) {
            }
            try {
                iArr[Icon.PRINT.ordinal()] = 84;
            } catch (NoSuchFieldError unused84) {
            }
            try {
                iArr[Icon.REDO.ordinal()] = 85;
            } catch (NoSuchFieldError unused85) {
            }
            try {
                iArr[Icon.REFRESH.ordinal()] = 86;
            } catch (NoSuchFieldError unused86) {
            }
            try {
                iArr[Icon.SEARCH.ordinal()] = 87;
            } catch (NoSuchFieldError unused87) {
            }
            try {
                iArr[Icon.SHARE.ordinal()] = 88;
            } catch (NoSuchFieldError unused88) {
            }
            try {
                iArr[Icon.SIGN_OUT.ordinal()] = 89;
            } catch (NoSuchFieldError unused89) {
            }
            try {
                iArr[Icon.SORT_ASCENDING.ordinal()] = 90;
            } catch (NoSuchFieldError unused90) {
            }
            try {
                iArr[Icon.SORT_DESCENDING.ordinal()] = 91;
            } catch (NoSuchFieldError unused91) {
            }
            try {
                iArr[Icon.SQUARE.ordinal()] = 92;
            } catch (NoSuchFieldError unused92) {
            }
            try {
                iArr[Icon.STAR.ordinal()] = 93;
            } catch (NoSuchFieldError unused93) {
            }
            try {
                iArr[Icon.SYNC.ordinal()] = 94;
            } catch (NoSuchFieldError unused94) {
            }
            try {
                iArr[Icon.TRAINING.ordinal()] = 95;
            } catch (NoSuchFieldError unused95) {
            }
            try {
                iArr[Icon.TRASH.ordinal()] = 96;
            } catch (NoSuchFieldError unused96) {
            }
            try {
                iArr[Icon.TEXT.ordinal()] = 97;
            } catch (NoSuchFieldError unused97) {
            }
            try {
                iArr[Icon.UNDO.ordinal()] = 98;
            } catch (NoSuchFieldError unused98) {
            }
            try {
                iArr[Icon.UPLOAD_SMALL.ordinal()] = 99;
            } catch (NoSuchFieldError unused99) {
            }
            try {
                iArr[Icon.UPLOAD_LARGE.ordinal()] = 100;
            } catch (NoSuchFieldError unused100) {
            }
            try {
                iArr[Icon.USER.ordinal()] = 101;
            } catch (NoSuchFieldError unused101) {
            }
            try {
                iArr[Icon.VEHICLE.ordinal()] = 102;
            } catch (NoSuchFieldError unused102) {
            }
            try {
                iArr[Icon.VIEW.ordinal()] = 103;
            } catch (NoSuchFieldError unused103) {
            }
            try {
                iArr[Icon.THUMBS_DOWN.ordinal()] = 104;
            } catch (NoSuchFieldError unused104) {
            }
            try {
                iArr[Icon.THUMBS_UP.ordinal()] = 105;
            } catch (NoSuchFieldError unused105) {
            }
            try {
                iArr[Icon.SIGNAL_0.ordinal()] = 106;
            } catch (NoSuchFieldError unused106) {
            }
            try {
                iArr[Icon.SIGNAL_100.ordinal()] = 107;
            } catch (NoSuchFieldError unused107) {
            }
            try {
                iArr[Icon.SIGNAL_25.ordinal()] = 108;
            } catch (NoSuchFieldError unused108) {
            }
            try {
                iArr[Icon.SIGNAL_50.ordinal()] = 109;
            } catch (NoSuchFieldError unused109) {
            }
            try {
                iArr[Icon.SIGNAL_75.ordinal()] = 110;
            } catch (NoSuchFieldError unused110) {
            }
            try {
                iArr[Icon.SOUND_OFF.ordinal()] = 111;
            } catch (NoSuchFieldError unused111) {
            }
            try {
                iArr[Icon.SOUND_ON.ordinal()] = 112;
            } catch (NoSuchFieldError unused112) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MeridianIcon(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MeridianIcon(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.meridianIconStyle);
        Intrinsics.checkNotNullParameter(context, "context");
        int i2 = 0;
        this.mIconImage = LazyKt.lazy(new MeridianIcon$$ExternalSyntheticLambda0(this, i2));
        this.mBadge = LazyKt.lazy(new MeridianIcon$$ExternalSyntheticLambda1(this, i2));
        Icon icon = Icon.ALERT;
        this.mDefaultIcon = icon;
        this.mIcon = icon;
        this.mInvert = this.mDefaultInvert;
        this.mDefaultMaxBadgeValue = 999;
        this.mBadgeMaxValue = 999;
        this.mBadgeNoValue = -1;
        this.mBadgeValue = -1;
        this.mBadgeNoType = -1;
        this.mTint = this.mNoTint;
        this.mAutoApplyTintForTheme = true;
        this.mTintStateList = (ColorStateList) this.mNoTintStateList;
        LayoutInflater.from(context).inflate(R.layout.meridian_icon, (ViewGroup) this, true);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.MeridianIcon);
        for (Icon icon2 : Icon.values()) {
            if (icon2.getValue() == typedArrayObtainStyledAttributes.getInt(R.styleable.MeridianIcon_meridianIconIcon, this.mDefaultIcon.getValue())) {
                this.mIcon = icon2;
                this.mCustomIcon = typedArrayObtainStyledAttributes.getDrawable(R.styleable.MeridianIcon_meridianIconCustomIcon);
                this.mInvert = typedArrayObtainStyledAttributes.getBoolean(R.styleable.MeridianIcon_meridianIconInvert, this.mDefaultInvert);
                this.mAutoApplyTintForTheme = typedArrayObtainStyledAttributes.getBoolean(R.styleable.MeridianIcon_meridianIconAllowTintForTheme, true);
                this.mTint = typedArrayObtainStyledAttributes.getColor(R.styleable.MeridianIcon_meridianIconTint, this.mNoTint);
                for (MeridianBadge.Type type : MeridianBadge.Type.values()) {
                    if (type.getValue() == typedArrayObtainStyledAttributes.getInt(R.styleable.MeridianIcon_meridianBadgeType, this.mBadgeNoType)) {
                        this.mBadgeType = type;
                        this.mBadgeValue = Integer.valueOf(typedArrayObtainStyledAttributes.getInt(R.styleable.MeridianIcon_meridianBadgeValue, this.mBadgeNoValue));
                        this.mBadgeMaxValue = Integer.valueOf(typedArrayObtainStyledAttributes.getInt(R.styleable.MeridianIcon_meridianBadgeMaxValue, this.mDefaultMaxBadgeValue));
                        typedArrayObtainStyledAttributes.recycle();
                        updateBadgeForIcon();
                        updateLayoutForIcon();
                        updateBadge();
                        handleTintOrInversion();
                        return;
                    }
                }
                type = null;
                this.mBadgeType = type;
                this.mBadgeValue = Integer.valueOf(typedArrayObtainStyledAttributes.getInt(R.styleable.MeridianIcon_meridianBadgeValue, this.mBadgeNoValue));
                this.mBadgeMaxValue = Integer.valueOf(typedArrayObtainStyledAttributes.getInt(R.styleable.MeridianIcon_meridianBadgeMaxValue, this.mDefaultMaxBadgeValue));
                typedArrayObtainStyledAttributes.recycle();
                updateBadgeForIcon();
                updateLayoutForIcon();
                updateBadge();
                handleTintOrInversion();
                return;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public /* synthetic */ MeridianIcon(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }

    private final boolean anyBadgeAttributePresent() {
        Integer num = this.mBadgeValue;
        if (num != null) {
            int i2 = this.mBadgeNoValue;
            if (num == null || num.intValue() != i2) {
                return true;
            }
        }
        Integer num2 = this.mBadgeMaxValue;
        if (num2 != null) {
            int i3 = this.mDefaultMaxBadgeValue;
            if (num2 == null || num2.intValue() != i3) {
                return true;
            }
        }
        return this.mBadgeType != null;
    }

    private final MeridianBadge getMBadge() {
        return (MeridianBadge) this.mBadge.getValue();
    }

    private final AppCompatImageView getMIconImage() {
        return (AppCompatImageView) this.mIconImage.getValue();
    }

    private final void handleInversion() {
        if (this.mAutoApplyTintForTheme) {
            if (this.mInvert) {
                Drawable drawable = getMIconImage().getDrawable();
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                drawable.setTint(MeridianThemeKt.themeColor(context, R.attr.meridianThemeForegroundInvertedDefault));
                return;
            }
            Drawable drawable2 = getMIconImage().getDrawable();
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            drawable2.setTint(MeridianThemeKt.themeColor(context2, R.attr.meridianThemeForegroundPrimaryDefault));
        }
    }

    private final void handleTint() {
        getMIconImage().getDrawable().setTint(this.mTint);
    }

    private final void handleTintOrInversion() {
        if (this.mTint != this.mNoTint) {
            handleTint();
        } else {
            handleInversion();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MeridianBadge mBadge_delegate$lambda$0(MeridianIcon meridianIcon) {
        return (MeridianBadge) meridianIcon.findViewById(R.id.meridian_icon_badge);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AppCompatImageView mIconImage_delegate$lambda$0(MeridianIcon meridianIcon) {
        return (AppCompatImageView) meridianIcon.findViewById(R.id.meridian_icon_image);
    }

    private final void updateBadge() {
        if (!anyBadgeAttributePresent()) {
            getMBadge().setVisibility(8);
            return;
        }
        getMBadge().setBadgeIconType$RDSMeridianAndroid_release();
        getMBadge().setVisibility(0);
        if (this.mBadgeType != null) {
            MeridianBadge mBadge = getMBadge();
            MeridianBadge.Type type = this.mBadgeType;
            Intrinsics.checkNotNull(type);
            mBadge.setType(type);
        }
        getMBadge().setValue(this.mBadgeValue);
        getMBadge().setMaxValue(this.mBadgeMaxValue);
    }

    private final void updateBadgeForIcon() {
        getMBadge().setBadgeIconType$RDSMeridianAndroid_release();
    }

    private final void updateLayoutForIcon() {
        int i2;
        Drawable drawable = this.mCustomIcon;
        if (drawable == null) {
            Context context = getContext();
            switch (WhenMappings.$EnumSwitchMapping$0[this.mIcon.ordinal()]) {
                case 1:
                    i2 = R.drawable.meridian_alert_knockout;
                    break;
                case 2:
                    i2 = R.drawable.meridian_alert;
                    break;
                case 3:
                    i2 = R.drawable.meridian_arrow_down_small;
                    break;
                case 4:
                    i2 = R.drawable.meridian_arrow_down_large;
                    break;
                case 5:
                    i2 = R.drawable.meridian_arrow_left_small;
                    break;
                case 6:
                    i2 = R.drawable.meridian_arrow_left_large;
                    break;
                case 7:
                    i2 = R.drawable.meridian_arrow_right_small;
                    break;
                case 8:
                    i2 = R.drawable.meridian_arrow_middle;
                    break;
                case 9:
                    i2 = R.drawable.meridian_arrow_right_large;
                    break;
                case 10:
                    i2 = R.drawable.meridian_arrow_up_small;
                    break;
                case 11:
                    i2 = R.drawable.meridian_arrow_up_large;
                    break;
                case 12:
                    i2 = R.drawable.meridian_asleep;
                    break;
                case 13:
                    i2 = R.drawable.meridian_bell;
                    break;
                case 14:
                    i2 = R.drawable.meridian_brightness;
                    break;
                case 15:
                    i2 = R.drawable.meridian_building;
                    break;
                case 16:
                    i2 = R.drawable.meridian_bulb;
                    break;
                case 17:
                    i2 = R.drawable.meridian_calendar;
                    break;
                case 18:
                    i2 = R.drawable.meridian_camera;
                    break;
                case 19:
                    i2 = R.drawable.meridian_camera_roll;
                    break;
                case 20:
                    i2 = R.drawable.meridian_caret_down;
                    break;
                case 21:
                    i2 = R.drawable.meridian_caret_left;
                    break;
                case 22:
                    i2 = R.drawable.meridian_caret_right;
                    break;
                case 23:
                    i2 = R.drawable.meridian_caret_up;
                    break;
                case 24:
                    i2 = R.drawable.meridian_chat;
                    break;
                case 25:
                    i2 = R.drawable.meridian_check_circle;
                    break;
                case 26:
                    i2 = R.drawable.meridian_check_knockout;
                    break;
                case 27:
                    i2 = R.drawable.meridian_check_small;
                    break;
                case 28:
                    i2 = R.drawable.meridian_check_large;
                    break;
                case 29:
                    i2 = R.drawable.meridian_chevron_double_left;
                    break;
                case 30:
                    i2 = R.drawable.meridian_chevron_double_right;
                    break;
                case 31:
                    i2 = R.drawable.meridian_chevron_down_small;
                    break;
                case 32:
                    i2 = R.drawable.meridian_chevron_down_large;
                    break;
                case 33:
                    i2 = R.drawable.meridian_chevron_left_small;
                    break;
                case 34:
                    i2 = R.drawable.meridian_chevron_left_large;
                    break;
                case 35:
                    i2 = R.drawable.meridian_chevron_right_small;
                    break;
                case 36:
                    i2 = R.drawable.meridian_chevron_right_large;
                    break;
                case 37:
                    i2 = R.drawable.meridian_chevron_select;
                    break;
                case 38:
                    i2 = R.drawable.meridian_chevron_up_small;
                    break;
                case 39:
                    i2 = R.drawable.meridian_chevron_up_large;
                    break;
                case 40:
                    i2 = R.drawable.meridian_circle;
                    break;
                case 41:
                    i2 = R.drawable.meridian_clock;
                    break;
                case 42:
                    i2 = R.drawable.meridian_close_circle;
                    break;
                case 43:
                    i2 = R.drawable.meridian_close_knockout;
                    break;
                case 44:
                    i2 = R.drawable.meridian_close;
                    break;
                case 45:
                    i2 = R.drawable.meridian_cog;
                    break;
                case 46:
                    i2 = R.drawable.meridian_collapse;
                    break;
                case 47:
                    i2 = R.drawable.meridian_credit_card;
                    break;
                case 48:
                    i2 = R.drawable.meridian_cross;
                    break;
                case 49:
                    i2 = R.drawable.meridian_dashboard;
                    break;
                case 50:
                    i2 = R.drawable.meridian_delete;
                    break;
                case 51:
                    i2 = R.drawable.meridian_directions;
                    break;
                case 52:
                    i2 = R.drawable.meridian_document;
                    break;
                case 53:
                    i2 = R.drawable.meridian_download_small;
                    break;
                case 54:
                    i2 = R.drawable.meridian_download_large;
                    break;
                case 55:
                    i2 = R.drawable.meridian_edit;
                    break;
                case 56:
                    i2 = R.drawable.meridian_exclamation_point;
                    break;
                case 57:
                    i2 = R.drawable.meridian_expand;
                    break;
                case 58:
                    i2 = R.drawable.meridian_export_small;
                    break;
                case 59:
                    i2 = R.drawable.meridian_export_large;
                    break;
                case 60:
                    i2 = R.drawable.meridian_filter;
                    break;
                case 61:
                    i2 = R.drawable.meridian_flash;
                    break;
                case 62:
                    i2 = R.drawable.meridian_geopin;
                    break;
                case 63:
                    i2 = R.drawable.meridian_geopin_small;
                    break;
                case 64:
                    i2 = R.drawable.meridian_grid;
                    break;
                case 65:
                    i2 = R.drawable.meridian_handle;
                    break;
                case 66:
                    i2 = R.drawable.meridian_heart;
                    break;
                case 67:
                    i2 = R.drawable.meridian_help_knockout;
                    break;
                case 68:
                    i2 = R.drawable.meridian_help;
                    break;
                case 69:
                    i2 = R.drawable.meridian_info_knockout;
                    break;
                case 70:
                    i2 = R.drawable.meridian_info;
                    break;
                case 71:
                    i2 = R.drawable.meridian_location;
                    break;
                case 72:
                    i2 = R.drawable.meridian_lock;
                    break;
                case 73:
                    i2 = R.drawable.meridian_mail;
                    break;
                case 74:
                    i2 = R.drawable.meridian_menu_meatball;
                    break;
                case 75:
                    i2 = R.drawable.meridian_menu;
                    break;
                case 76:
                    i2 = R.drawable.meridian_metrics;
                    break;
                case EACTags.INTEGRATED_CIRCUIT_MANUFACTURER_ID /* 77 */:
                    i2 = R.drawable.meridian_minus_circle;
                    break;
                case 78:
                    i2 = R.drawable.meridian_minus_knockout;
                    break;
                case 79:
                    i2 = R.drawable.meridian_minus;
                    break;
                case 80:
                    i2 = R.drawable.meridian_pencil;
                    break;
                case 81:
                    i2 = R.drawable.meridian_plus_circle;
                    break;
                case 82:
                    i2 = R.drawable.meridian_plus_knockout;
                    break;
                case 83:
                    i2 = R.drawable.meridian_plus;
                    break;
                case 84:
                    i2 = R.drawable.meridian_print;
                    break;
                case 85:
                    i2 = R.drawable.meridian_redo;
                    break;
                case 86:
                    i2 = R.drawable.meridian_refresh;
                    break;
                case 87:
                    i2 = R.drawable.meridian_search;
                    break;
                case 88:
                    i2 = R.drawable.meridian_share;
                    break;
                case 89:
                    i2 = R.drawable.meridian_sign_out;
                    break;
                case 90:
                    i2 = R.drawable.meridian_sort_ascending;
                    break;
                case 91:
                    i2 = R.drawable.meridian_sort_descending;
                    break;
                case 92:
                    i2 = R.drawable.meridian_square;
                    break;
                case 93:
                    i2 = R.drawable.meridian_star;
                    break;
                case 94:
                    i2 = R.drawable.meridian_sync;
                    break;
                case 95:
                    i2 = R.drawable.meridian_training;
                    break;
                case 96:
                    i2 = R.drawable.meridian_trash;
                    break;
                case 97:
                    i2 = R.drawable.meridian_text;
                    break;
                case 98:
                    i2 = R.drawable.meridian_undo;
                    break;
                case 99:
                    i2 = R.drawable.meridian_upload_small;
                    break;
                case 100:
                    i2 = R.drawable.meridian_upload_large;
                    break;
                case 101:
                    i2 = R.drawable.meridian_user;
                    break;
                case 102:
                    i2 = R.drawable.meridian_vehicle;
                    break;
                case 103:
                    i2 = R.drawable.meridian_view;
                    break;
                case 104:
                    i2 = R.drawable.meridian_thumbs_down;
                    break;
                case 105:
                    i2 = R.drawable.meridian_thumbs_up;
                    break;
                case 106:
                    i2 = R.drawable.meridian_signal_0;
                    break;
                case 107:
                    i2 = R.drawable.meridian_signal_100;
                    break;
                case 108:
                    i2 = R.drawable.meridian_signal_25;
                    break;
                case 109:
                    i2 = R.drawable.meridian_signal_50;
                    break;
                case 110:
                    i2 = R.drawable.meridian_signal_75;
                    break;
                case 111:
                    i2 = R.drawable.meridian_sound_off;
                    break;
                case 112:
                    i2 = R.drawable.meridian_sound_on;
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            drawable = ContextCompat.getDrawable(context, i2);
        }
        if (drawable != null) {
            getMIconImage().setImageDrawable(drawable);
        }
    }

    public final void setBadgeMaxValue(Integer badgeMaxValue) {
        if (badgeMaxValue == null || badgeMaxValue.intValue() > 999) {
            badgeMaxValue = 999;
        }
        this.mBadgeMaxValue = badgeMaxValue;
        updateBadge();
        requestLayout();
        invalidate();
    }

    public final void setBadgeType(MeridianBadge.Type badgeType) {
        this.mBadgeType = badgeType;
        updateBadge();
        requestLayout();
        invalidate();
    }

    public final void setBadgeValue(Integer badgeValue) {
        if (badgeValue == null) {
            badgeValue = Integer.valueOf(this.mBadgeNoValue);
        }
        this.mBadgeValue = badgeValue;
        updateBadge();
        requestLayout();
        invalidate();
    }

    public final void setCustomIcon(Drawable customIcon) {
        this.mCustomIcon = customIcon;
        updateLayoutForIcon();
        updateBadge();
        handleTintOrInversion();
        requestLayout();
        invalidate();
    }

    public final void setIcon(Icon icon) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        this.mIcon = icon;
        this.mCustomIcon = null;
        updateLayoutForIcon();
        updateBadge();
        handleTintOrInversion();
        requestLayout();
        invalidate();
    }

    public final void setInverted(boolean inverted) {
        this.mInvert = inverted;
        handleInversion();
        requestLayout();
        invalidate();
    }

    public final void setTint(@ColorInt int tint) {
        this.mTint = tint;
        handleTint();
        requestLayout();
        invalidate();
    }

    public final void setTintStateList(ColorStateList tintStateList, int[] currentStateSet) {
        Intrinsics.checkNotNullParameter(tintStateList, "tintStateList");
        Intrinsics.checkNotNullParameter(currentStateSet, "currentStateSet");
        this.mTintStateList = tintStateList;
        getMIconImage().getDrawable().setTintList(this.mTintStateList);
        getMIconImage().getDrawable().setState(currentStateSet);
        invalidate();
    }
}
