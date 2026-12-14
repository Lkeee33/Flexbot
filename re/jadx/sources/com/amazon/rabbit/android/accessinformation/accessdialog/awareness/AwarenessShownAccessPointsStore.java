package com.amazon.rabbit.android.accessinformation.accessdialog.awareness;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.common.audio.DefaultGainProvider$$ExternalSyntheticLambda3;
import com.amazon.rabbit.android.accessinformation.api.repository.SecureAccessPreferences;
import com.amazon.rabbit.android.data.preferences.Scope;
import com.amazon.rabbit.android.shared.util.UUIDGenerator;
import com.amazon.rabbit.android.util.IterableExtensionsKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AwarenessShownAccessPointsStore.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\b\u0001\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B\u0019\b\u0017\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\nJ\u0014\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eJ\u0014\u0010\u0010\u001a\u00020\u00112\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eJ\u0014\u0010\u0012\u001a\u00020\u00112\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eJ\b\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\fH\u0016J\u0014\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u00170\u000eH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/accessdialog/awareness/AwarenessShownAccessPointsStore;", "Lcom/amazon/rabbit/android/accessinformation/api/repository/SecureAccessPreferences;", "sharedPreferences", "Landroid/content/SharedPreferences;", "uuidGenerator", "Lcom/amazon/rabbit/android/shared/util/UUIDGenerator;", "<init>", "(Landroid/content/SharedPreferences;Lcom/amazon/rabbit/android/shared/util/UUIDGenerator;)V", "context", "Landroid/content/Context;", "(Landroid/content/Context;Lcom/amazon/rabbit/android/shared/util/UUIDGenerator;)V", "recordShown", "", "accessPointIds", "", "", "wasShownAnyOf", "", "wasShownExactly", "getScope", "Lcom/amazon/rabbit/android/data/preferences/Scope;", "clear", "shownAccessPointIdSets", "", "Companion", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Singleton
public final class AwarenessShownAccessPointsStore implements SecureAccessPreferences {

    @Deprecated
    public static final String PREFERENCES_NAME = "AwarenessShownAccessPointsStore";
    private final SharedPreferences sharedPreferences;
    private final UUIDGenerator uuidGenerator;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: AwarenessShownAccessPointsStore.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/accessdialog/awareness/AwarenessShownAccessPointsStore$Companion;", "", "<init>", "()V", "PREFERENCES_NAME", "", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @Inject
    public AwarenessShownAccessPointsStore(Context context, UUIDGenerator uuidGenerator) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uuidGenerator, "uuidGenerator");
        SharedPreferences sharedPreferences = context.getSharedPreferences(PREFERENCES_NAME, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        this(sharedPreferences, uuidGenerator);
    }

    public AwarenessShownAccessPointsStore(SharedPreferences sharedPreferences, UUIDGenerator uuidGenerator) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(uuidGenerator, "uuidGenerator");
        this.sharedPreferences = sharedPreferences;
        this.uuidGenerator = uuidGenerator;
    }

    private final List<Set<String>> shownAccessPointIdSets() {
        Collection<?> collectionValues = this.sharedPreferences.getAll().values();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (obj instanceof Set) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public void clear() {
        DefaultGainProvider$$ExternalSyntheticLambda3.m(this.sharedPreferences);
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public Scope getScope() {
        return Scope.ON_DUTY_SESSION;
    }

    public final void recordShown(List<String> accessPointIds) {
        Intrinsics.checkNotNullParameter(accessPointIds, "accessPointIds");
        if (accessPointIds.isEmpty()) {
            return;
        }
        Set<String> set = CollectionsKt___CollectionsKt.toSet(accessPointIds);
        if (shownAccessPointIdSets().contains(set)) {
            return;
        }
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        editorEdit.putStringSet(this.uuidGenerator.getRandomUUIDString(), set);
        editorEdit.apply();
    }

    public final boolean wasShownAnyOf(List<String> accessPointIds) {
        Intrinsics.checkNotNullParameter(accessPointIds, "accessPointIds");
        if (accessPointIds.isEmpty()) {
            return false;
        }
        return IterableExtensionsKt.containsAny(CollectionsKt__IterablesKt.flatten(shownAccessPointIdSets()), accessPointIds);
    }

    public final boolean wasShownExactly(List<String> accessPointIds) {
        Intrinsics.checkNotNullParameter(accessPointIds, "accessPointIds");
        if (accessPointIds.isEmpty()) {
            return false;
        }
        return shownAccessPointIdSets().contains(CollectionsKt___CollectionsKt.toSet(accessPointIds));
    }
}
