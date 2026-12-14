package com.amazon.simplex;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SimplexResult.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u0019*\u0006\b\u0000\u0010\u0001 \u0001*\u0006\b\u0001\u0010\u0002 \u00012\u00020\u0003:\u0001\u0019B!\b\u0000\u0012\b\u0010\u0004\u001a\u0004\u0018\u00018\u0000\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000e\u001a\u0004\u0018\u00018\u0000HÆ\u0003¢\u0006\u0002\u0010\nJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006HÆ\u0003J6\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00018\u00002\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004R\u0015\u0010\u0004\u001a\u0004\u0018\u00018\u0000¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/amazon/simplex/SimplexResult;", "VS", "C", "", "viewState", "commands", "", "<init>", "(Ljava/lang/Object;Ljava/util/List;)V", "getViewState", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getCommands", "()Ljava/util/List;", "component1", "component2", "copy", "(Ljava/lang/Object;Ljava/util/List;)Lcom/amazon/simplex/SimplexResult;", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "Simplex_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SimplexResult<VS, C> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final List<C> commands;
    private final VS viewState;

    /* JADX INFO: compiled from: SimplexResult.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u0002H\u0006\u0012\u0004\u0012\u0002H\u00070\u0005\"\u0004\b\u0002\u0010\u0006\"\u0004\b\u0003\u0010\u00072\u0006\u0010\b\u001a\u0002H\u00062\u0012\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\u00070\n\"\u0002H\u0007¢\u0006\u0002\u0010\u000bJ7\u0010\f\u001a\u000e\u0012\u0004\u0012\u0002H\u0006\u0012\u0004\u0012\u0002H\u00070\u0005\"\u0004\b\u0002\u0010\u0006\"\u0004\b\u0003\u0010\u00072\u0012\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\u00070\n\"\u0002H\u0007¢\u0006\u0002\u0010\rJ\u001e\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u0002H\u0006\u0012\u0004\u0012\u0002H\u00070\u0005\"\u0004\b\u0002\u0010\u0006\"\u0004\b\u0003\u0010\u0007¨\u0006\u000f"}, d2 = {"Lcom/amazon/simplex/SimplexResult$Companion;", "", "<init>", "()V", "update", "Lcom/amazon/simplex/SimplexResult;", "VS", "C", "viewState", "commands", "", "(Ljava/lang/Object;[Ljava/lang/Object;)Lcom/amazon/simplex/SimplexResult;", "dispatch", "([Ljava/lang/Object;)Lcom/amazon/simplex/SimplexResult;", "ignore", "Simplex_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final <VS, C> SimplexResult<VS, C> dispatch(C... commands) {
            Intrinsics.checkNotNullParameter(commands, "commands");
            return new SimplexResult<>(null, ArraysKt___ArraysKt.toList(commands));
        }

        public final <VS, C> SimplexResult<VS, C> ignore() {
            return new SimplexResult<>(null, CollectionsKt__CollectionsKt.emptyList());
        }

        public final <VS, C> SimplexResult<VS, C> update(VS viewState, C... commands) {
            Intrinsics.checkNotNullParameter(commands, "commands");
            return new SimplexResult<>(viewState, ArraysKt___ArraysKt.toList(commands));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SimplexResult(VS vs, List<? extends C> commands) {
        Intrinsics.checkNotNullParameter(commands, "commands");
        this.viewState = vs;
        this.commands = commands;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SimplexResult copy$default(SimplexResult simplexResult, Object obj, List list, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            obj = simplexResult.viewState;
        }
        if ((i2 & 2) != 0) {
            list = simplexResult.commands;
        }
        return simplexResult.copy(obj, list);
    }

    public final VS component1() {
        return this.viewState;
    }

    public final List<C> component2() {
        return this.commands;
    }

    public final SimplexResult<VS, C> copy(VS viewState, List<? extends C> commands) {
        Intrinsics.checkNotNullParameter(commands, "commands");
        return new SimplexResult<>(viewState, commands);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SimplexResult)) {
            return false;
        }
        SimplexResult simplexResult = (SimplexResult) other;
        return Intrinsics.areEqual(this.viewState, simplexResult.viewState) && Intrinsics.areEqual(this.commands, simplexResult.commands);
    }

    public final List<C> getCommands() {
        return this.commands;
    }

    public final VS getViewState() {
        return this.viewState;
    }

    public int hashCode() {
        VS vs = this.viewState;
        return this.commands.hashCode() + ((vs == null ? 0 : vs.hashCode()) * 31);
    }

    public String toString() {
        return "SimplexResult(viewState=" + this.viewState + ", commands=" + this.commands + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
