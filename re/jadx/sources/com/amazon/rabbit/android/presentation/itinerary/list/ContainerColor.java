package com.amazon.rabbit.android.presentation.itinerary.list;

import com.eze.api.EzeAPIConstants;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt___StringsKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 com.amazon.rabbit.android.presentation.itinerary.list.ContainerColor, still in use, count: 1, list:
  (r0v0 com.amazon.rabbit.android.presentation.itinerary.list.ContainerColor) from 0x0092: INVOKE ("BLK"), (r0v0 com.amazon.rabbit.android.presentation.itinerary.list.ContainerColor) STATIC call: kotlin.TuplesKt.to(java.lang.Object, java.lang.Object):kotlin.Pair A[MD:<A, B>:(A, B):kotlin.Pair<A, B> (m), WRAPPED]
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: ContainerGroup.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0010B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/presentation/itinerary/list/ContainerColor;", "", "<init>", "(Ljava/lang/String;I)V", "BLACK", "RED", "NAVY", "YELLOW", "GRAY", "WHITE", "BROWN", "ORANGE", "PURPLE", EzeAPIConstants.KEY_APP_MODE_GREEN, "PINK", EzeAPIConstants.KEY_APP_MODE_BLUE, "Companion", "RabbitAndroidItinerary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ContainerColor {
    BLACK,
    RED,
    NAVY,
    YELLOW,
    GRAY,
    WHITE,
    BROWN,
    ORANGE,
    PURPLE,
    GREEN,
    PINK,
    BLUE;

    private static final /* synthetic */ EnumEntries $ENTRIES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final int LAST_THREE_CHAR = 3;
    private static final Map<String, ContainerColor> SUFFIX_TO_COLOR;

    /* JADX INFO: compiled from: ContainerGroup.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\bH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/presentation/itinerary/list/ContainerColor$Companion;", "", "<init>", "()V", "LAST_THREE_CHAR", "", "SUFFIX_TO_COLOR", "", "", "Lcom/amazon/rabbit/android/presentation/itinerary/list/ContainerColor;", "fromContainerName", "name", "RabbitAndroidItinerary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final ContainerColor fromContainerName(String name) {
            String strTakeLast;
            if (name == null || (strTakeLast = StringsKt___StringsKt.takeLast(name, 3)) == null) {
                return null;
            }
            String upperCase = strTakeLast.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            if (upperCase == null) {
                return null;
            }
            return (ContainerColor) ContainerColor.SUFFIX_TO_COLOR.get(upperCase);
        }
    }

    static {
        ContainerColor[] containerColorArrValues = values();
        $ENTRIES = EnumEntriesKt.enumEntries(containerColorArrValues);
        INSTANCE = new Companion(null);
        SUFFIX_TO_COLOR = MapsKt__MapsKt.mapOf(TuplesKt.to("BLK", containerColor), TuplesKt.to("RED", containerColor), TuplesKt.to("NVY", containerColor), TuplesKt.to("YLO", containerColor), TuplesKt.to("GRY", containerColor), TuplesKt.to("WHT", containerColor), TuplesKt.to("BRO", containerColor), TuplesKt.to("ORG", containerColor), TuplesKt.to("PRP", containerColor), TuplesKt.to("GRN", containerColor), TuplesKt.to("PNK", containerColor), TuplesKt.to("BUE", containerColor));
    }

    private ContainerColor() {
        super(str, i);
    }

    @JvmStatic
    public static final ContainerColor fromContainerName(String str) {
        return INSTANCE.fromContainerName(str);
    }

    public static EnumEntries<ContainerColor> getEntries() {
        return $ENTRIES;
    }

    public static ContainerColor valueOf(String str) {
        return (ContainerColor) Enum.valueOf(ContainerColor.class, str);
    }

    public static ContainerColor[] values() {
        return (ContainerColor[]) $VALUES.clone();
    }
}
