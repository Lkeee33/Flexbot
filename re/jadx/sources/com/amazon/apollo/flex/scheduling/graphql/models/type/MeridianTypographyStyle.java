package com.amazon.apollo.flex.scheduling.graphql.models.type;

import com.apollographql.apollo3.api.EnumType;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MeridianTypographyStyle.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\b\u0086\u0081\u0002\u0018\u0000 \u00182\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0018B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017¨\u0006\u0019"}, d2 = {"Lcom/amazon/apollo/flex/scheduling/graphql/models/type/MeridianTypographyStyle;", "", "rawValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getRawValue", "()Ljava/lang/String;", "B100", "B200", "B300", "B400", "B500", "D100", "D200", "D300", "D50", "H100", "H200", "H300", "H400", "H500", "H600", "UNKNOWN__", "Companion", "FlexGraphQL-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum MeridianTypographyStyle {
    B100("B100"),
    B200("B200"),
    B300("B300"),
    B400("B400"),
    B500("B500"),
    D100("D100"),
    D200("D200"),
    D300("D300"),
    D50("D50"),
    H100("H100"),
    H200("H200"),
    H300("H300"),
    H400("H400"),
    H500("H500"),
    H600("H600"),
    UNKNOWN__("UNKNOWN__");

    private final String rawValue;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final EnumType type = new EnumType("MeridianTypographyStyle", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"B100", "B200", "B300", "B400", "B500", "D100", "D200", "D300", "D50", "H100", "H200", "H300", "H400", "H500", "H600"}));

    /* JADX INFO: compiled from: MeridianTypographyStyle.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0011\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\r¢\u0006\u0002\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000f"}, d2 = {"Lcom/amazon/apollo/flex/scheduling/graphql/models/type/MeridianTypographyStyle$Companion;", "", "<init>", "()V", "type", "Lcom/apollographql/apollo3/api/EnumType;", "getType", "()Lcom/apollographql/apollo3/api/EnumType;", "safeValueOf", "Lcom/amazon/apollo/flex/scheduling/graphql/models/type/MeridianTypographyStyle;", "rawValue", "", "knownValues", "", "()[Lcom/amazon/apollo/flex/scheduling/graphql/models/type/MeridianTypographyStyle;", "FlexGraphQL-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final EnumType getType() {
            return MeridianTypographyStyle.type;
        }

        public final MeridianTypographyStyle[] knownValues() {
            return new MeridianTypographyStyle[]{MeridianTypographyStyle.B100, MeridianTypographyStyle.B200, MeridianTypographyStyle.B300, MeridianTypographyStyle.B400, MeridianTypographyStyle.B500, MeridianTypographyStyle.D100, MeridianTypographyStyle.D200, MeridianTypographyStyle.D300, MeridianTypographyStyle.D50, MeridianTypographyStyle.H100, MeridianTypographyStyle.H200, MeridianTypographyStyle.H300, MeridianTypographyStyle.H400, MeridianTypographyStyle.H500, MeridianTypographyStyle.H600};
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0020  */
        /* JADX WARN: Code duplicated, block: B:12:0x0023 A[RETURN] */
        public final MeridianTypographyStyle safeValueOf(String rawValue) {
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            for (MeridianTypographyStyle meridianTypographyStyle : MeridianTypographyStyle.values()) {
                if (Intrinsics.areEqual(meridianTypographyStyle.getRawValue(), rawValue)) {
                    if (meridianTypographyStyle == null) {
                        return MeridianTypographyStyle.UNKNOWN__;
                    }
                    return meridianTypographyStyle;
                }
            }
            meridianTypographyStyle = null;
            if (meridianTypographyStyle == null) {
                return MeridianTypographyStyle.UNKNOWN__;
            }
            return meridianTypographyStyle;
        }
    }

    MeridianTypographyStyle(String str) {
        this.rawValue = str;
    }

    public static EnumEntries<MeridianTypographyStyle> getEntries() {
        return $ENTRIES;
    }

    public final String getRawValue() {
        return this.rawValue;
    }
}
