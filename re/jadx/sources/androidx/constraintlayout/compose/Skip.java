package androidx.constraintlayout.compose;

import androidx.annotation.IntRange;
import com.amazon.accesspointdx.common.constants.MetricsConstants;
import com.amazon.client.metrics.thirdparty.configuration.MetricsConfigurationConstants;
import com.amazon.rabbit.android.minerva.MinervaWrapper$$ExternalSyntheticLambda3;
import com.facebook.react.uimanager.ViewProps;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: ConstraintLayoutBaseScope.kt */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087@\u0018\u00002\u00020\u0001B'\b\u0016\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007B\u001d\b\u0016\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\tB\u0011\b\u0002\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\u0006\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u0018\u0010\fR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u0088\u0001\n¨\u0006\u0019"}, d2 = {"Landroidx/constraintlayout/compose/Skip;", "", ViewProps.POSITION, "", "rows", "columns", "constructor-impl", "(III)Ljava/lang/String;", MetricsConfigurationConstants.SIZE_KEY, "(II)Ljava/lang/String;", MetricsConstants.DESCRIPTION, "", "(Ljava/lang/String;)Ljava/lang/String;", "getDescription", "()Ljava/lang/String;", "equals", "", "other", "equals-impl", "(Ljava/lang/String;Ljava/lang/Object;)Z", "hashCode", "hashCode-impl", "(Ljava/lang/String;)I", "toString", "toString-impl", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
public final class Skip {
    private final String description;

    private /* synthetic */ Skip(String str) {
        this.description = str;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ Skip m9951boximpl(String str) {
        return new Skip(str);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static String m9952constructorimpl(@IntRange(from = 0) int i2, @IntRange(from = 1) int i3) {
        StringBuilder sb = new StringBuilder();
        sb.append(i2);
        sb.append(AbstractJsonLexerKt.COLON);
        sb.append(i3);
        return m9954constructorimpl(sb.toString());
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static String m9953constructorimpl(@IntRange(from = 0) int i2, @IntRange(from = 1) int i3, @IntRange(from = 1) int i4) {
        StringBuilder sb = new StringBuilder();
        sb.append(i2);
        sb.append(AbstractJsonLexerKt.COLON);
        sb.append(i3);
        sb.append('x');
        sb.append(i4);
        return m9954constructorimpl(sb.toString());
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    private static String m9954constructorimpl(String str) {
        return str;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m9955equalsimpl(String str, Object obj) {
        return (obj instanceof Skip) && Intrinsics.areEqual(str, ((Skip) obj).m9959unboximpl());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m9956equalsimpl0(String str, String str2) {
        return Intrinsics.areEqual(str, str2);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m9957hashCodeimpl(String str) {
        return str.hashCode();
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m9958toStringimpl(String str) {
        return MinervaWrapper$$ExternalSyntheticLambda3.m("Skip(description=", str, ')');
    }

    public boolean equals(Object obj) {
        return m9955equalsimpl(this.description, obj);
    }

    public final String getDescription() {
        return this.description;
    }

    public int hashCode() {
        return m9957hashCodeimpl(this.description);
    }

    public String toString() {
        return m9958toStringimpl(this.description);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ String m9959unboximpl() {
        return this.description;
    }
}
