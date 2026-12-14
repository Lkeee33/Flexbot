package androidx.compose.ui.input.nestedscroll;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.unit.Velocity;
import com.amazon.rabbit.android.polaroid.metrics.MetricKeys;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: NestedScrollModifier.kt */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010J \u0010\u0011\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\u0012\u0010\u0013ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0014À\u0006\u0003"}, d2 = {"Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "", "onPreScroll", "Landroidx/compose/ui/geometry/Offset;", MetricKeys.STAGE_AVAILABLE, "source", "Landroidx/compose/ui/input/nestedscroll/NestedScrollSource;", "onPreScroll-OzD1aCk", "(JI)J", "onPostScroll", "consumed", "onPostScroll-DzOQY0M", "(JJI)J", "onPreFling", "Landroidx/compose/ui/unit/Velocity;", "onPreFling-QWom1Mo", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onPostFling", "onPostFling-RZ2iAVY", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface NestedScrollConnection {

    /* JADX INFO: compiled from: NestedScrollModifier.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        /* JADX INFO: renamed from: onPostFling-RZ2iAVY, reason: not valid java name */
        public static Object m7794onPostFlingRZ2iAVY(NestedScrollConnection nestedScrollConnection, long j2, long j3, Continuation<? super Velocity> continuation) {
            return NestedScrollConnection.super.mo851onPostFlingRZ2iAVY(j2, j3, continuation);
        }

        @Deprecated
        /* JADX INFO: renamed from: onPostScroll-DzOQY0M, reason: not valid java name */
        public static long m7795onPostScrollDzOQY0M(NestedScrollConnection nestedScrollConnection, long j2, long j3, int i2) {
            return NestedScrollConnection.super.mo852onPostScrollDzOQY0M(j2, j3, i2);
        }

        @Deprecated
        /* JADX INFO: renamed from: onPreFling-QWom1Mo, reason: not valid java name */
        public static Object m7796onPreFlingQWom1Mo(NestedScrollConnection nestedScrollConnection, long j2, Continuation<? super Velocity> continuation) {
            return NestedScrollConnection.super.mo1429onPreFlingQWom1Mo(j2, continuation);
        }

        @Deprecated
        /* JADX INFO: renamed from: onPreScroll-OzD1aCk, reason: not valid java name */
        public static long m7797onPreScrollOzD1aCk(NestedScrollConnection nestedScrollConnection, long j2, int i2) {
            return NestedScrollConnection.super.mo1430onPreScrollOzD1aCk(j2, i2);
        }
    }

    /* JADX INFO: renamed from: onPostFling-RZ2iAVY$suspendImpl, reason: not valid java name */
    static /* synthetic */ Object m7792onPostFlingRZ2iAVY$suspendImpl(NestedScrollConnection nestedScrollConnection, long j2, long j3, Continuation<? super Velocity> continuation) {
        return Velocity.m9734boximpl(Velocity.INSTANCE.m9754getZero9UxMQ8M());
    }

    /* JADX INFO: renamed from: onPreFling-QWom1Mo$suspendImpl, reason: not valid java name */
    static /* synthetic */ Object m7793onPreFlingQWom1Mo$suspendImpl(NestedScrollConnection nestedScrollConnection, long j2, Continuation<? super Velocity> continuation) {
        return Velocity.m9734boximpl(Velocity.INSTANCE.m9754getZero9UxMQ8M());
    }

    /* JADX INFO: renamed from: onPostFling-RZ2iAVY */
    default Object mo851onPostFlingRZ2iAVY(long j2, long j3, Continuation<? super Velocity> continuation) {
        return m7792onPostFlingRZ2iAVY$suspendImpl(this, j2, j3, continuation);
    }

    /* JADX INFO: renamed from: onPostScroll-DzOQY0M */
    default long mo852onPostScrollDzOQY0M(long consumed, long available, int source) {
        return Offset.INSTANCE.m6375getZeroF1C5BW0();
    }

    /* JADX INFO: renamed from: onPreFling-QWom1Mo */
    default Object mo1429onPreFlingQWom1Mo(long j2, Continuation<? super Velocity> continuation) {
        return m7793onPreFlingQWom1Mo$suspendImpl(this, j2, continuation);
    }

    /* JADX INFO: renamed from: onPreScroll-OzD1aCk */
    default long mo1430onPreScrollOzD1aCk(long available, int source) {
        return Offset.INSTANCE.m6375getZeroF1C5BW0();
    }
}
