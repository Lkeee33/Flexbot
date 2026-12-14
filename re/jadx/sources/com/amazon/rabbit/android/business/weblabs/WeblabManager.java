package com.amazon.rabbit.android.business.weblabs;

import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WeblabManager.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0016J)\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0007\"\u00020\bH&¢\u0006\u0002\u0010\tJ)\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\n2\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0007\"\u00020\bH\u0016¢\u0006\u0002\u0010\u000bJ1\u0010\u0002\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0007\"\u00020\bH&¢\u0006\u0002\u0010\u000eJ1\u0010\u0002\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\n2\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0007\"\u00020\bH\u0016¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\nH\u0016J\u0018\u0010\u0010\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0010\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\nH\u0016J\u0010\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\nH\u0016J\b\u0010\u0012\u001a\u00020\u0013H&J\u000e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u0015H\u0016¨\u0006\u0017À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;", "", "isTreatment", "", "weblab", "Lcom/amazon/rabbit/android/business/weblabs/WeblabId;", "treatments", "", "", "(Lcom/amazon/rabbit/android/business/weblabs/WeblabId;[Ljava/lang/String;)Z", "Lcom/amazon/rabbit/android/business/weblabs/Weblab;", "(Lcom/amazon/rabbit/android/business/weblabs/Weblab;[Ljava/lang/String;)Z", "scope", "Lcom/amazon/rabbit/android/business/weblabs/WeblabManager$Scope;", "(Lcom/amazon/rabbit/android/business/weblabs/WeblabManager$Scope;Lcom/amazon/rabbit/android/business/weblabs/WeblabId;[Ljava/lang/String;)Z", "(Lcom/amazon/rabbit/android/business/weblabs/WeblabManager$Scope;Lcom/amazon/rabbit/android/business/weblabs/Weblab;[Ljava/lang/String;)Z", "getTreatment", "getTreatmentAndRecordTrigger", "emitWeblabTreatmentMetrics", "", "listWeblabs", "", "Scope", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface WeblabManager {

    /* JADX INFO: compiled from: WeblabManager.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static String getTreatment(WeblabManager weblabManager, Weblab weblab) {
            Intrinsics.checkNotNullParameter(weblab, "weblab");
            return WeblabManager.super.getTreatment(weblab);
        }

        @Deprecated
        public static String getTreatment(WeblabManager weblabManager, Scope scope, Weblab weblab) {
            Intrinsics.checkNotNullParameter(scope, "scope");
            Intrinsics.checkNotNullParameter(weblab, "weblab");
            return WeblabManager.super.getTreatment(scope, weblab);
        }

        @Deprecated
        public static String getTreatmentAndRecordTrigger(WeblabManager weblabManager, Weblab weblab) {
            Intrinsics.checkNotNullParameter(weblab, "weblab");
            return WeblabManager.super.getTreatmentAndRecordTrigger(weblab);
        }

        @Deprecated
        public static boolean isTreatment(WeblabManager weblabManager, Weblab weblab, String... treatments) {
            Intrinsics.checkNotNullParameter(weblab, "weblab");
            Intrinsics.checkNotNullParameter(treatments, "treatments");
            return WeblabManager.super.isTreatment(weblab, treatments);
        }

        @Deprecated
        public static boolean isTreatment(WeblabManager weblabManager, Scope scope, Weblab weblab, String... treatments) {
            Intrinsics.checkNotNullParameter(scope, "scope");
            Intrinsics.checkNotNullParameter(weblab, "weblab");
            Intrinsics.checkNotNullParameter(treatments, "treatments");
            return WeblabManager.super.isTreatment(scope, weblab, treatments);
        }

        @Deprecated
        public static List<WeblabId> listWeblabs(WeblabManager weblabManager) {
            return WeblabManager.super.listWeblabs();
        }
    }

    /* JADX INFO: compiled from: WeblabManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/business/weblabs/WeblabManager$Scope;", "", "<init>", "(Ljava/lang/String;I)V", "LOGIN", "SESSION", "CURRENT_STOP", "STOP", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Scope {
        LOGIN,
        SESSION,
        CURRENT_STOP,
        STOP;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Scope> getEntries() {
            return $ENTRIES;
        }
    }

    void emitWeblabTreatmentMetrics();

    default String getTreatment(Weblab weblab) {
        Intrinsics.checkNotNullParameter(weblab, "weblab");
        return getTreatment((WeblabId) weblab);
    }

    String getTreatment(WeblabId weblab);

    default String getTreatment(Scope scope, Weblab weblab) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(weblab, "weblab");
        return getTreatment(scope, (WeblabId) weblab);
    }

    String getTreatment(Scope scope, WeblabId weblab);

    default String getTreatmentAndRecordTrigger(Weblab weblab) {
        Intrinsics.checkNotNullParameter(weblab, "weblab");
        return getTreatmentAndRecordTrigger((WeblabId) weblab);
    }

    String getTreatmentAndRecordTrigger(WeblabId weblab);

    default boolean isTreatment(Weblab weblab, String... treatments) {
        Intrinsics.checkNotNullParameter(weblab, "weblab");
        Intrinsics.checkNotNullParameter(treatments, "treatments");
        return isTreatment((WeblabId) weblab, (String[]) Arrays.copyOf(treatments, treatments.length));
    }

    boolean isTreatment(WeblabId weblab, String... treatments);

    default boolean isTreatment(Scope scope, Weblab weblab, String... treatments) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(weblab, "weblab");
        Intrinsics.checkNotNullParameter(treatments, "treatments");
        return isTreatment(scope, (WeblabId) weblab, (String[]) Arrays.copyOf(treatments, treatments.length));
    }

    boolean isTreatment(Scope scope, WeblabId weblab, String... treatments);

    default List<WeblabId> listWeblabs() {
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
