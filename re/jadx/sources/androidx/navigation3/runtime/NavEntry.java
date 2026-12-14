package androidx.navigation3.runtime;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.Immutable;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.exifinterface.media.ExifInterface;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NavEntry.kt */
/* JADX INFO: loaded from: classes22.dex */
@Immutable
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0002BH\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00020\u0006\u0012\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0002\b\u000b¢\u0006\u0004\b\f\u0010\rB0\b\u0016\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000\u0012\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0002\b\u000b¢\u0006\u0004\b\f\u0010\u000fJ\r\u0010\u0016\u001a\u00020\nH\u0007¢\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0002H\u0096\u0002J\b\u0010\u001b\u001a\u00020\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u0007H\u0016R\u0010\u0010\u0003\u001a\u00028\u0000X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0002¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R!\u0010\b\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0002\b\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0015¨\u0006\u001e"}, d2 = {"Landroidx/navigation3/runtime/NavEntry;", ExifInterface.GPS_DIRECTION_TRUE, "", "key", "contentKey", "metadata", "", "", "content", "Lkotlin/Function1;", "", "Landroidx/compose/runtime/Composable;", "<init>", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/Map;Lkotlin/jvm/functions/Function3;)V", "navEntry", "(Landroidx/navigation3/runtime/NavEntry;Lkotlin/jvm/functions/Function3;)V", "Ljava/lang/Object;", "getContentKey", "()Ljava/lang/Object;", "getMetadata", "()Ljava/util/Map;", "Lkotlin/jvm/functions/Function3;", "Content", "(Landroidx/compose/runtime/Composer;I)V", "equals", "", "other", "hashCode", "", "toString", "navigation3-runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NavEntry<T> {
    public static final int $stable = 0;
    private final Function3<T, Composer, Integer, Unit> content;
    private final Object contentKey;
    private final T key;
    private final Map<String, Object> metadata;

    public NavEntry(NavEntry<T> navEntry, Function3<? super T, ? super Composer, ? super Integer, Unit> function3) {
        this(navEntry.key, navEntry.contentKey, navEntry.metadata, function3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NavEntry(T t2, Object obj, Map<String, ? extends Object> map, Function3<? super T, ? super Composer, ? super Integer, Unit> function3) {
        this.key = t2;
        this.contentKey = obj;
        this.metadata = map;
        this.content = function3;
    }

    public /* synthetic */ NavEntry(Object obj, Object obj2, Map map, Function3 function3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, (i2 & 2) != 0 ? NavEntryKt.defaultContentKey(obj) : obj2, (i2 & 4) != 0 ? MapsKt__MapsKt.emptyMap() : map, function3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$0(NavEntry navEntry, int i2, Composer composer, int i3) {
        navEntry.Content(composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    @Composable
    public final void Content(Composer composer, final int i2) {
        int i3;
        Composer composerStartRestartGroup = composer.startRestartGroup(295512821);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(this) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (composerStartRestartGroup.shouldExecute((i3 & 3) != 2, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(295512821, i3, -1, "androidx.navigation3.runtime.NavEntry.Content (NavEntry.kt:63)");
            }
            this.content.invoke(this.key, composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.navigation3.runtime.NavEntry$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return NavEntry.Content$lambda$0(this.f$0, i2, (Composer) obj, iIntValue);
                }
            });
        }
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other != null && NavEntry.class == other.getClass()) {
            NavEntry navEntry = (NavEntry) other;
            if (Intrinsics.areEqual(this.key, navEntry.key) && Intrinsics.areEqual(this.contentKey, navEntry.contentKey) && Intrinsics.areEqual(this.metadata, navEntry.metadata) && this.content == navEntry.content) {
                return true;
            }
        }
        return false;
    }

    public final Object getContentKey() {
        return this.contentKey;
    }

    public final Map<String, Object> getMetadata() {
        return this.metadata;
    }

    public int hashCode() {
        return (this.content.hashCode() * 31) + (this.metadata.hashCode() * 31) + (this.contentKey.hashCode() * 31) + (this.key.hashCode() * 31);
    }

    public String toString() {
        return "NavEntry(key=" + this.key + ", contentKey=" + this.contentKey + ", metadata=" + this.metadata + ", content=" + this.content + ')';
    }
}
