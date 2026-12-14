package com.amazon.apollo.flex.scheduling.graphql.models.type;

import com.apollographql.apollo3.api.EnumType;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RDSAlertType.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u000e"}, d2 = {"Lcom/amazon/apollo/flex/scheduling/graphql/models/type/RDSAlertType;", "", "rawValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getRawValue", "()Ljava/lang/String;", "ERROR", "WARNING", "SUCCESS", "INFORMATIONAL", "UNKNOWN__", "Companion", "FlexGraphQL-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum RDSAlertType {
    ERROR("ERROR"),
    WARNING("WARNING"),
    SUCCESS("SUCCESS"),
    INFORMATIONAL("INFORMATIONAL"),
    UNKNOWN__("UNKNOWN__");

    private final String rawValue;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final EnumType type = new EnumType("RDSAlertType", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"ERROR", "WARNING", "SUCCESS", "INFORMATIONAL"}));

    /* JADX INFO: compiled from: RDSAlertType.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0011\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\r¢\u0006\u0002\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000f"}, d2 = {"Lcom/amazon/apollo/flex/scheduling/graphql/models/type/RDSAlertType$Companion;", "", "<init>", "()V", "type", "Lcom/apollographql/apollo3/api/EnumType;", "getType", "()Lcom/apollographql/apollo3/api/EnumType;", "safeValueOf", "Lcom/amazon/apollo/flex/scheduling/graphql/models/type/RDSAlertType;", "rawValue", "", "knownValues", "", "()[Lcom/amazon/apollo/flex/scheduling/graphql/models/type/RDSAlertType;", "FlexGraphQL-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final EnumType getType() {
            return RDSAlertType.type;
        }

        public final RDSAlertType[] knownValues() {
            return new RDSAlertType[]{RDSAlertType.ERROR, RDSAlertType.WARNING, RDSAlertType.SUCCESS, RDSAlertType.INFORMATIONAL};
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0020  */
        /* JADX WARN: Code duplicated, block: B:12:0x0023 A[RETURN] */
        public final RDSAlertType safeValueOf(String rawValue) {
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            for (RDSAlertType rDSAlertType : RDSAlertType.values()) {
                if (Intrinsics.areEqual(rDSAlertType.getRawValue(), rawValue)) {
                    if (rDSAlertType == null) {
                        return RDSAlertType.UNKNOWN__;
                    }
                    return rDSAlertType;
                }
            }
            rDSAlertType = null;
            if (rDSAlertType == null) {
                return RDSAlertType.UNKNOWN__;
            }
            return rDSAlertType;
        }
    }

    RDSAlertType(String str) {
        this.rawValue = str;
    }

    public static EnumEntries<RDSAlertType> getEntries() {
        return $ENTRIES;
    }

    public final String getRawValue() {
        return this.rawValue;
    }
}
