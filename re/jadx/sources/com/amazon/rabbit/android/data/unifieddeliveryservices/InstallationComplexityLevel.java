package com.amazon.rabbit.android.data.unifieddeliveryservices;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: UnifiedDeliveryServices.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001d\b\u0086\u0081\u0002\u0018\u0000 \u001f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u001fB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001e¨\u0006 "}, d2 = {"Lcom/amazon/rabbit/android/data/unifieddeliveryservices/InstallationComplexityLevel;", "", "complexityLevel", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getComplexityLevel", "()Ljava/lang/String;", "BuiltinBasic", "BuiltinComplex", "BuiltinElectronics", "BuiltinModerate", "StandaloneBasic", "StandaloneElectronics", "Unrecognized", "Minutes15", "Minutes30", "Minutes45", "Minutes60", "Minutes75", "Minutes90", "Minutes120", "Minutes150", "Minutes180", "Minutes210", "Minutes240", "Minutes300", "Minutes360", "Minutes420", "Minutes480", "Minutes520", "Companion", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum InstallationComplexityLevel {
    BuiltinBasic("BuiltinBasic"),
    BuiltinComplex("BuiltinComplex"),
    BuiltinElectronics("BuiltinElectronics"),
    BuiltinModerate("BuiltinModerate"),
    StandaloneBasic("StandaloneBasic"),
    StandaloneElectronics("StandaloneElectronics"),
    Unrecognized("Unrecognized"),
    Minutes15("Minutes15"),
    Minutes30("Minutes30"),
    Minutes45("Minutes45"),
    Minutes60("Minutes60"),
    Minutes75("Minutes75"),
    Minutes90("Minutes90"),
    Minutes120("Minutes120"),
    Minutes150("Minutes150"),
    Minutes180("Minutes180"),
    Minutes210("Minutes210"),
    Minutes240("Minutes240"),
    Minutes300("Minutes300"),
    Minutes360("Minutes360"),
    Minutes420("Minutes420"),
    Minutes480("Minutes480"),
    Minutes520("Minutes520");

    private final String complexityLevel;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: UnifiedDeliveryServices.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/android/data/unifieddeliveryservices/InstallationComplexityLevel$Companion;", "", "<init>", "()V", "getLegacyComplexities", "", "", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final List<String> getLegacyComplexities() {
            return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{InstallationComplexityLevel.StandaloneElectronics.getComplexityLevel(), InstallationComplexityLevel.BuiltinComplex.getComplexityLevel(), InstallationComplexityLevel.BuiltinModerate.getComplexityLevel(), InstallationComplexityLevel.BuiltinElectronics.getComplexityLevel(), InstallationComplexityLevel.BuiltinBasic.getComplexityLevel(), InstallationComplexityLevel.StandaloneBasic.getComplexityLevel()});
        }
    }

    InstallationComplexityLevel(String str) {
        this.complexityLevel = str;
    }

    public static EnumEntries<InstallationComplexityLevel> getEntries() {
        return $ENTRIES;
    }

    public final String getComplexityLevel() {
        return this.complexityLevel;
    }
}
