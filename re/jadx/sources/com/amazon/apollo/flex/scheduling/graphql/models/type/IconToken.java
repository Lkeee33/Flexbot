package com.amazon.apollo.flex.scheduling.graphql.models.type;

import com.amazon.geostudio.sdk.adapter.MetricsAdapter;
import com.amazon.rabbit.android.onroad.stops.notifications.ReattemptStopsDialogHelper;
import com.amazon.rabbitkirchhoff.locationcadence.LocationCadenceConstants;
import com.apollographql.apollo3.api.EnumType;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IconToken.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0013\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0003\b\u0083\u0001\b\u0086\u0081\u0002\u0018\u0000 \u0085\u00012\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0002\u0085\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=j\u0002\b>j\u0002\b?j\u0002\b@j\u0002\bAj\u0002\bBj\u0002\bCj\u0002\bDj\u0002\bEj\u0002\bFj\u0002\bGj\u0002\bHj\u0002\bIj\u0002\bJj\u0002\bKj\u0002\bLj\u0002\bMj\u0002\bNj\u0002\bOj\u0002\bPj\u0002\bQj\u0002\bRj\u0002\bSj\u0002\bTj\u0002\bUj\u0002\bVj\u0002\bWj\u0002\bXj\u0002\bYj\u0002\bZj\u0002\b[j\u0002\b\\j\u0002\b]j\u0002\b^j\u0002\b_j\u0002\b`j\u0002\baj\u0002\bbj\u0002\bcj\u0002\bdj\u0002\bej\u0002\bfj\u0002\bgj\u0002\bhj\u0002\bij\u0002\bjj\u0002\bkj\u0002\blj\u0002\bmj\u0002\bnj\u0002\boj\u0002\bpj\u0002\bqj\u0002\brj\u0002\bsj\u0002\btj\u0002\buj\u0002\bvj\u0002\bwj\u0002\bxj\u0002\byj\u0002\bzj\u0002\b{j\u0002\b|j\u0002\b}j\u0002\b~j\u0002\b\u007fj\u0003\b\u0080\u0001j\u0003\b\u0081\u0001j\u0003\b\u0082\u0001j\u0003\b\u0083\u0001j\u0003\b\u0084\u0001¨\u0006\u0086\u0001"}, d2 = {"Lcom/amazon/apollo/flex/scheduling/graphql/models/type/IconToken;", "", "rawValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getRawValue", "()Ljava/lang/String;", "ALERT", "ALERTKNOCKOUT", "ARROWDOWNLARGE", "ARROWDOWNSMALL", "ARROWLEFTLARGE", "ARROWLEFTSMALL", "ARROWRIGHTLARGE", "ARROWRIGHTSMALL", "ARROWUPLARGE", "ARROWUPSMALL", "ASLEEP", "BATTERY0", "BATTERY100", "BATTERY25", "BATTERY50", "BATTERY75", "BELL", "BOOK", "BRIGHTNESS", "BULB", "CALENDAR", "CAMERA", "CAMERAROLL", "CARETDOWN", "CARETLEFT", "CARETRIGHT", "CARETUP", "CHALLENGE", "CHAT", "CHECKCIRCLE", "CHECKKNOCKOUT", "CHECKLARGE", "CHECKSMALL", "CHEVRONDOUBLELEFT", "CHEVRONDOUBLERIGHT", "CHEVRONDOWNLARGE", "CHEVRONDOWNSMALL", "CHEVRONLEFTLARGE", "CHEVRONLEFTSMALL", "CHEVRONRIGHTLARGE", "CHEVRONRIGHTSMALL", "CHEVRONSELECT", "CHEVRONUPLARGE", "CHEVRONUPSMALL", "CLOCK", "CLOSECIRCLE", "CLOSEKNOCKOUT", "CLOSELARGE", "CLOSEMEDIUM", "CLOSESMALL", "COG", "COLLAPSE", "CREDITCARD", "CURRENTBALANCE", "DASHBOARD", "DELETE", "DOCUMENT", "DOWNLOADLARGE", "DOWNLOADSMALL", "DRIVERSUPPORT", "EDIT", "EMERGENCYHELP", "ERROR", "ERRORFILLED", "EXPAND", "EXPORTLARGE", "EXPORTSMALL", "FAQ", "FEEDBACK", "FILTER", "FLASH", "GEOPIN", "GRID", "HANDLE", "HEART", "HELP", "HELPKNOCKOUT", "INFO", "INFOKNOCKOUT", LocationCadenceConstants.STREAM_LOCATION, "LOCK", "MAIL", "MENU", "MENUMEATBALL", MetricsAdapter.NAMESPACE, "MICROPHONE", "MINUS", "MINUSCIRCLE", "MINUSKNOCKOUT", "PENCIL", "PLUS", "PLUSCIRCLE", "PLUSKNOCKOUT", "PRINT", "REDO", "REFRESH", "REWARDS", "SCHEDULE", "SEARCH", "SETTINGS", "SHARE", "SIGNAL0", "SIGNAL100", "SIGNAL25", "SIGNAL50", "SIGNAL75", "SIGNOUT", "SORTASCENDING", "SORTDESCENDING", "SOUNDOFF", "SOUNDON", "STAR", "SYNC", "THUMBSDOWN", "THUMBSUP", "TRAINING", "TRASH", "UNDO", "UPLOADLARGE", "UPLOADSMALL", "USER", "VEHICLE", ReattemptStopsDialogHelper.TYPE_VIEW, "VIEWSLASH", "UNKNOWN__", "Companion", "FlexGraphQL-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum IconToken {
    ALERT("ALERT"),
    ALERTKNOCKOUT("ALERTKNOCKOUT"),
    ARROWDOWNLARGE("ARROWDOWNLARGE"),
    ARROWDOWNSMALL("ARROWDOWNSMALL"),
    ARROWLEFTLARGE("ARROWLEFTLARGE"),
    ARROWLEFTSMALL("ARROWLEFTSMALL"),
    ARROWRIGHTLARGE("ARROWRIGHTLARGE"),
    ARROWRIGHTSMALL("ARROWRIGHTSMALL"),
    ARROWUPLARGE("ARROWUPLARGE"),
    ARROWUPSMALL("ARROWUPSMALL"),
    ASLEEP("ASLEEP"),
    BATTERY0("BATTERY0"),
    BATTERY100("BATTERY100"),
    BATTERY25("BATTERY25"),
    BATTERY50("BATTERY50"),
    BATTERY75("BATTERY75"),
    BELL("BELL"),
    BOOK("BOOK"),
    BRIGHTNESS("BRIGHTNESS"),
    BULB("BULB"),
    CALENDAR("CALENDAR"),
    CAMERA("CAMERA"),
    CAMERAROLL("CAMERAROLL"),
    CARETDOWN("CARETDOWN"),
    CARETLEFT("CARETLEFT"),
    CARETRIGHT("CARETRIGHT"),
    CARETUP("CARETUP"),
    CHALLENGE("CHALLENGE"),
    CHAT("CHAT"),
    CHECKCIRCLE("CHECKCIRCLE"),
    CHECKKNOCKOUT("CHECKKNOCKOUT"),
    CHECKLARGE("CHECKLARGE"),
    CHECKSMALL("CHECKSMALL"),
    CHEVRONDOUBLELEFT("CHEVRONDOUBLELEFT"),
    CHEVRONDOUBLERIGHT("CHEVRONDOUBLERIGHT"),
    CHEVRONDOWNLARGE("CHEVRONDOWNLARGE"),
    CHEVRONDOWNSMALL("CHEVRONDOWNSMALL"),
    CHEVRONLEFTLARGE("CHEVRONLEFTLARGE"),
    CHEVRONLEFTSMALL("CHEVRONLEFTSMALL"),
    CHEVRONRIGHTLARGE("CHEVRONRIGHTLARGE"),
    CHEVRONRIGHTSMALL("CHEVRONRIGHTSMALL"),
    CHEVRONSELECT("CHEVRONSELECT"),
    CHEVRONUPLARGE("CHEVRONUPLARGE"),
    CHEVRONUPSMALL("CHEVRONUPSMALL"),
    CLOCK("CLOCK"),
    CLOSECIRCLE("CLOSECIRCLE"),
    CLOSEKNOCKOUT("CLOSEKNOCKOUT"),
    CLOSELARGE("CLOSELARGE"),
    CLOSEMEDIUM("CLOSEMEDIUM"),
    CLOSESMALL("CLOSESMALL"),
    COG("COG"),
    COLLAPSE("COLLAPSE"),
    CREDITCARD("CREDITCARD"),
    CURRENTBALANCE("CURRENTBALANCE"),
    DASHBOARD("DASHBOARD"),
    DELETE("DELETE"),
    DOCUMENT("DOCUMENT"),
    DOWNLOADLARGE("DOWNLOADLARGE"),
    DOWNLOADSMALL("DOWNLOADSMALL"),
    DRIVERSUPPORT("DRIVERSUPPORT"),
    EDIT("EDIT"),
    EMERGENCYHELP("EMERGENCYHELP"),
    ERROR("ERROR"),
    ERRORFILLED("ERRORFILLED"),
    EXPAND("EXPAND"),
    EXPORTLARGE("EXPORTLARGE"),
    EXPORTSMALL("EXPORTSMALL"),
    FAQ("FAQ"),
    FEEDBACK("FEEDBACK"),
    FILTER("FILTER"),
    FLASH("FLASH"),
    GEOPIN("GEOPIN"),
    GRID("GRID"),
    HANDLE("HANDLE"),
    HEART("HEART"),
    HELP("HELP"),
    HELPKNOCKOUT("HELPKNOCKOUT"),
    INFO("INFO"),
    INFOKNOCKOUT("INFOKNOCKOUT"),
    LOCATION(LocationCadenceConstants.STREAM_LOCATION),
    LOCK("LOCK"),
    MAIL("MAIL"),
    MENU("MENU"),
    MENUMEATBALL("MENUMEATBALL"),
    METRICS(MetricsAdapter.NAMESPACE),
    MICROPHONE("MICROPHONE"),
    MINUS("MINUS"),
    MINUSCIRCLE("MINUSCIRCLE"),
    MINUSKNOCKOUT("MINUSKNOCKOUT"),
    PENCIL("PENCIL"),
    PLUS("PLUS"),
    PLUSCIRCLE("PLUSCIRCLE"),
    PLUSKNOCKOUT("PLUSKNOCKOUT"),
    PRINT("PRINT"),
    REDO("REDO"),
    REFRESH("REFRESH"),
    REWARDS("REWARDS"),
    SCHEDULE("SCHEDULE"),
    SEARCH("SEARCH"),
    SETTINGS("SETTINGS"),
    SHARE("SHARE"),
    SIGNAL0("SIGNAL0"),
    SIGNAL100("SIGNAL100"),
    SIGNAL25("SIGNAL25"),
    SIGNAL50("SIGNAL50"),
    SIGNAL75("SIGNAL75"),
    SIGNOUT("SIGNOUT"),
    SORTASCENDING("SORTASCENDING"),
    SORTDESCENDING("SORTDESCENDING"),
    SOUNDOFF("SOUNDOFF"),
    SOUNDON("SOUNDON"),
    STAR("STAR"),
    SYNC("SYNC"),
    THUMBSDOWN("THUMBSDOWN"),
    THUMBSUP("THUMBSUP"),
    TRAINING("TRAINING"),
    TRASH("TRASH"),
    UNDO("UNDO"),
    UPLOADLARGE("UPLOADLARGE"),
    UPLOADSMALL("UPLOADSMALL"),
    USER("USER"),
    VEHICLE("VEHICLE"),
    VIEW(ReattemptStopsDialogHelper.TYPE_VIEW),
    VIEWSLASH("VIEWSLASH"),
    UNKNOWN__("UNKNOWN__");

    private final String rawValue;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final EnumType type = new EnumType("IconToken", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"ALERT", "ALERTKNOCKOUT", "ARROWDOWNLARGE", "ARROWDOWNSMALL", "ARROWLEFTLARGE", "ARROWLEFTSMALL", "ARROWRIGHTLARGE", "ARROWRIGHTSMALL", "ARROWUPLARGE", "ARROWUPSMALL", "ASLEEP", "BATTERY0", "BATTERY100", "BATTERY25", "BATTERY50", "BATTERY75", "BELL", "BOOK", "BRIGHTNESS", "BULB", "CALENDAR", "CAMERA", "CAMERAROLL", "CARETDOWN", "CARETLEFT", "CARETRIGHT", "CARETUP", "CHALLENGE", "CHAT", "CHECKCIRCLE", "CHECKKNOCKOUT", "CHECKLARGE", "CHECKSMALL", "CHEVRONDOUBLELEFT", "CHEVRONDOUBLERIGHT", "CHEVRONDOWNLARGE", "CHEVRONDOWNSMALL", "CHEVRONLEFTLARGE", "CHEVRONLEFTSMALL", "CHEVRONRIGHTLARGE", "CHEVRONRIGHTSMALL", "CHEVRONSELECT", "CHEVRONUPLARGE", "CHEVRONUPSMALL", "CLOCK", "CLOSECIRCLE", "CLOSEKNOCKOUT", "CLOSELARGE", "CLOSEMEDIUM", "CLOSESMALL", "COG", "COLLAPSE", "CREDITCARD", "CURRENTBALANCE", "DASHBOARD", "DELETE", "DOCUMENT", "DOWNLOADLARGE", "DOWNLOADSMALL", "DRIVERSUPPORT", "EDIT", "EMERGENCYHELP", "ERROR", "ERRORFILLED", "EXPAND", "EXPORTLARGE", "EXPORTSMALL", "FAQ", "FEEDBACK", "FILTER", "FLASH", "GEOPIN", "GRID", "HANDLE", "HEART", "HELP", "HELPKNOCKOUT", "INFO", "INFOKNOCKOUT", LocationCadenceConstants.STREAM_LOCATION, "LOCK", "MAIL", "MENU", "MENUMEATBALL", MetricsAdapter.NAMESPACE, "MICROPHONE", "MINUS", "MINUSCIRCLE", "MINUSKNOCKOUT", "PENCIL", "PLUS", "PLUSCIRCLE", "PLUSKNOCKOUT", "PRINT", "REDO", "REFRESH", "REWARDS", "SCHEDULE", "SEARCH", "SETTINGS", "SHARE", "SIGNAL0", "SIGNAL100", "SIGNAL25", "SIGNAL50", "SIGNAL75", "SIGNOUT", "SORTASCENDING", "SORTDESCENDING", "SOUNDOFF", "SOUNDON", "STAR", "SYNC", "THUMBSDOWN", "THUMBSUP", "TRAINING", "TRASH", "UNDO", "UPLOADLARGE", "UPLOADSMALL", "USER", "VEHICLE", ReattemptStopsDialogHelper.TYPE_VIEW, "VIEWSLASH"}));

    /* JADX INFO: compiled from: IconToken.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0011\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\r¢\u0006\u0002\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000f"}, d2 = {"Lcom/amazon/apollo/flex/scheduling/graphql/models/type/IconToken$Companion;", "", "<init>", "()V", "type", "Lcom/apollographql/apollo3/api/EnumType;", "getType", "()Lcom/apollographql/apollo3/api/EnumType;", "safeValueOf", "Lcom/amazon/apollo/flex/scheduling/graphql/models/type/IconToken;", "rawValue", "", "knownValues", "", "()[Lcom/amazon/apollo/flex/scheduling/graphql/models/type/IconToken;", "FlexGraphQL-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final EnumType getType() {
            return IconToken.type;
        }

        public final IconToken[] knownValues() {
            return new IconToken[]{IconToken.ALERT, IconToken.ALERTKNOCKOUT, IconToken.ARROWDOWNLARGE, IconToken.ARROWDOWNSMALL, IconToken.ARROWLEFTLARGE, IconToken.ARROWLEFTSMALL, IconToken.ARROWRIGHTLARGE, IconToken.ARROWRIGHTSMALL, IconToken.ARROWUPLARGE, IconToken.ARROWUPSMALL, IconToken.ASLEEP, IconToken.BATTERY0, IconToken.BATTERY100, IconToken.BATTERY25, IconToken.BATTERY50, IconToken.BATTERY75, IconToken.BELL, IconToken.BOOK, IconToken.BRIGHTNESS, IconToken.BULB, IconToken.CALENDAR, IconToken.CAMERA, IconToken.CAMERAROLL, IconToken.CARETDOWN, IconToken.CARETLEFT, IconToken.CARETRIGHT, IconToken.CARETUP, IconToken.CHALLENGE, IconToken.CHAT, IconToken.CHECKCIRCLE, IconToken.CHECKKNOCKOUT, IconToken.CHECKLARGE, IconToken.CHECKSMALL, IconToken.CHEVRONDOUBLELEFT, IconToken.CHEVRONDOUBLERIGHT, IconToken.CHEVRONDOWNLARGE, IconToken.CHEVRONDOWNSMALL, IconToken.CHEVRONLEFTLARGE, IconToken.CHEVRONLEFTSMALL, IconToken.CHEVRONRIGHTLARGE, IconToken.CHEVRONRIGHTSMALL, IconToken.CHEVRONSELECT, IconToken.CHEVRONUPLARGE, IconToken.CHEVRONUPSMALL, IconToken.CLOCK, IconToken.CLOSECIRCLE, IconToken.CLOSEKNOCKOUT, IconToken.CLOSELARGE, IconToken.CLOSEMEDIUM, IconToken.CLOSESMALL, IconToken.COG, IconToken.COLLAPSE, IconToken.CREDITCARD, IconToken.CURRENTBALANCE, IconToken.DASHBOARD, IconToken.DELETE, IconToken.DOCUMENT, IconToken.DOWNLOADLARGE, IconToken.DOWNLOADSMALL, IconToken.DRIVERSUPPORT, IconToken.EDIT, IconToken.EMERGENCYHELP, IconToken.ERROR, IconToken.ERRORFILLED, IconToken.EXPAND, IconToken.EXPORTLARGE, IconToken.EXPORTSMALL, IconToken.FAQ, IconToken.FEEDBACK, IconToken.FILTER, IconToken.FLASH, IconToken.GEOPIN, IconToken.GRID, IconToken.HANDLE, IconToken.HEART, IconToken.HELP, IconToken.HELPKNOCKOUT, IconToken.INFO, IconToken.INFOKNOCKOUT, IconToken.LOCATION, IconToken.LOCK, IconToken.MAIL, IconToken.MENU, IconToken.MENUMEATBALL, IconToken.METRICS, IconToken.MICROPHONE, IconToken.MINUS, IconToken.MINUSCIRCLE, IconToken.MINUSKNOCKOUT, IconToken.PENCIL, IconToken.PLUS, IconToken.PLUSCIRCLE, IconToken.PLUSKNOCKOUT, IconToken.PRINT, IconToken.REDO, IconToken.REFRESH, IconToken.REWARDS, IconToken.SCHEDULE, IconToken.SEARCH, IconToken.SETTINGS, IconToken.SHARE, IconToken.SIGNAL0, IconToken.SIGNAL100, IconToken.SIGNAL25, IconToken.SIGNAL50, IconToken.SIGNAL75, IconToken.SIGNOUT, IconToken.SORTASCENDING, IconToken.SORTDESCENDING, IconToken.SOUNDOFF, IconToken.SOUNDON, IconToken.STAR, IconToken.SYNC, IconToken.THUMBSDOWN, IconToken.THUMBSUP, IconToken.TRAINING, IconToken.TRASH, IconToken.UNDO, IconToken.UPLOADLARGE, IconToken.UPLOADSMALL, IconToken.USER, IconToken.VEHICLE, IconToken.VIEW, IconToken.VIEWSLASH};
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0020  */
        /* JADX WARN: Code duplicated, block: B:12:0x0023 A[RETURN] */
        public final IconToken safeValueOf(String rawValue) {
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            for (IconToken iconToken : IconToken.values()) {
                if (Intrinsics.areEqual(iconToken.getRawValue(), rawValue)) {
                    if (iconToken == null) {
                        return IconToken.UNKNOWN__;
                    }
                    return iconToken;
                }
            }
            iconToken = null;
            if (iconToken == null) {
                return IconToken.UNKNOWN__;
            }
            return iconToken;
        }
    }

    IconToken(String str) {
        this.rawValue = str;
    }

    public static EnumEntries<IconToken> getEntries() {
        return $ENTRIES;
    }

    public final String getRawValue() {
        return this.rawValue;
    }
}
