package com.amazon.maps.visual.style.expression;

import a.D$$ExternalSyntheticOutline0;
import androidx.annotation.Size;
import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import androidx.fragment.app.BackStackRecord$$ExternalSyntheticOutline0;
import androidx.media3.muxer.ByteBufferAllocator$$ExternalSyntheticLambda0;
import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline0;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.data.stops.MagicStopsDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.platform.tasks.HistoryManagerImpl;
import com.amazonaws.auth.policy.internal.JsonDocumentFields;
import com.amazonaws.cognito.clientcontext.datacollection.DataRecordKey;
import com.facebook.hermes.intl.Constants;
import com.google.android.gms.internal.clearcut.zzbe$$ExternalSyntheticOutline0;
import com.google.firebase.FirebaseCommonRegistrar$$ExternalSyntheticLambda0;
import com.withpersona.sdk2.inquiry.network.dto.InquiryField;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StyleExpression.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b1\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:/\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'()*+,-./012B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001.3456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`¨\u0006a"}, d2 = {"Lcom/amazon/maps/visual/style/expression/StyleExpression;", "", "<init>", "()V", "LiteralNumber", "LiteralString", "LiteralBoolean", "LiteralArray", "LiteralColor", "Get", "Has", "ExpEq", "ExpNeq", "ExpGt", "ExpGte", "ExpLt", "ExpLte", "ExpAll", "ExpAny", "ExpNot", "SwitchCase", "Match", "Interpolate", "Step", "At", "InArray", "Concat", "Downcase", "Upcase", "Length", "Sum", "Subtract", DataRecordKey.PRODUCT, "Division", "Mod", "Zoom", "HeatmapDensity", "LineProgress", "GeometryType", JsonDocumentFields.POLICY_ID, "Var", "Let", "NumberFormat", "Format", "Rgb", "Rgba", "ToString", "ToNumber", "ToBoolean", "ToColor", "InterpolationType", "Lcom/amazon/maps/visual/style/expression/StyleExpression$At;", "Lcom/amazon/maps/visual/style/expression/StyleExpression$Concat;", "Lcom/amazon/maps/visual/style/expression/StyleExpression$Division;", "Lcom/amazon/maps/visual/style/expression/StyleExpression$Downcase;", "Lcom/amazon/maps/visual/style/expression/StyleExpression$ExpAll;", "Lcom/amazon/maps/visual/style/expression/StyleExpression$ExpAny;", "Lcom/amazon/maps/visual/style/expression/StyleExpression$ExpEq;", "Lcom/amazon/maps/visual/style/expression/StyleExpression$ExpGt;", "Lcom/amazon/maps/visual/style/expression/StyleExpression$ExpGte;", "Lcom/amazon/maps/visual/style/expression/StyleExpression$ExpLt;", "Lcom/amazon/maps/visual/style/expression/StyleExpression$ExpLte;", "Lcom/amazon/maps/visual/style/expression/StyleExpression$ExpNeq;", "Lcom/amazon/maps/visual/style/expression/StyleExpression$ExpNot;", "Lcom/amazon/maps/visual/style/expression/StyleExpression$Format;", "Lcom/amazon/maps/visual/style/expression/StyleExpression$GeometryType;", "Lcom/amazon/maps/visual/style/expression/StyleExpression$Get;", "Lcom/amazon/maps/visual/style/expression/StyleExpression$Has;", "Lcom/amazon/maps/visual/style/expression/StyleExpression$HeatmapDensity;", "Lcom/amazon/maps/visual/style/expression/StyleExpression$Id;", "Lcom/amazon/maps/visual/style/expression/StyleExpression$InArray;", "Lcom/amazon/maps/visual/style/expression/StyleExpression$Interpolate;", "Lcom/amazon/maps/visual/style/expression/StyleExpression$Length;", "Lcom/amazon/maps/visual/style/expression/StyleExpression$Let;", "Lcom/amazon/maps/visual/style/expression/StyleExpression$LineProgress;", "Lcom/amazon/maps/visual/style/expression/StyleExpression$LiteralArray;", "Lcom/amazon/maps/visual/style/expression/StyleExpression$LiteralBoolean;", "Lcom/amazon/maps/visual/style/expression/StyleExpression$LiteralColor;", "Lcom/amazon/maps/visual/style/expression/StyleExpression$LiteralNumber;", "Lcom/amazon/maps/visual/style/expression/StyleExpression$LiteralString;", "Lcom/amazon/maps/visual/style/expression/StyleExpression$Match;", "Lcom/amazon/maps/visual/style/expression/StyleExpression$Mod;", "Lcom/amazon/maps/visual/style/expression/StyleExpression$NumberFormat;", "Lcom/amazon/maps/visual/style/expression/StyleExpression$Product;", "Lcom/amazon/maps/visual/style/expression/StyleExpression$Rgb;", "Lcom/amazon/maps/visual/style/expression/StyleExpression$Rgba;", "Lcom/amazon/maps/visual/style/expression/StyleExpression$Step;", "Lcom/amazon/maps/visual/style/expression/StyleExpression$Subtract;", "Lcom/amazon/maps/visual/style/expression/StyleExpression$Sum;", "Lcom/amazon/maps/visual/style/expression/StyleExpression$SwitchCase;", "Lcom/amazon/maps/visual/style/expression/StyleExpression$ToBoolean;", "Lcom/amazon/maps/visual/style/expression/StyleExpression$ToColor;", "Lcom/amazon/maps/visual/style/expression/StyleExpression$ToNumber;", "Lcom/amazon/maps/visual/style/expression/StyleExpression$ToString;", "Lcom/amazon/maps/visual/style/expression/StyleExpression$Upcase;", "Lcom/amazon/maps/visual/style/expression/StyleExpression$Var;", "Lcom/amazon/maps/visual/style/expression/StyleExpression$Zoom;", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class StyleExpression {

    /* JADX INFO: compiled from: StyleExpression.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\t\u001a\u00020\u0001HÆ\u0003J\t\u0010\n\u001a\u00020\u0001HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0001HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0003\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/amazon/maps/visual/style/expression/StyleExpression$At;", "Lcom/amazon/maps/visual/style/expression/StyleExpression;", "index", "array", "<init>", "(Lcom/amazon/maps/visual/style/expression/StyleExpression;Lcom/amazon/maps/visual/style/expression/StyleExpression;)V", "getIndex", "()Lcom/amazon/maps/visual/style/expression/StyleExpression;", "getArray", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class At extends StyleExpression {
        private final StyleExpression array;
        private final StyleExpression index;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public At(StyleExpression index, StyleExpression array) {
            super(null);
            Intrinsics.checkNotNullParameter(index, "index");
            Intrinsics.checkNotNullParameter(array, "array");
            this.index = index;
            this.array = array;
        }

        public static /* synthetic */ At copy$default(At at, StyleExpression styleExpression, StyleExpression styleExpression2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                styleExpression = at.index;
            }
            if ((i2 & 2) != 0) {
                styleExpression2 = at.array;
            }
            return at.copy(styleExpression, styleExpression2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final StyleExpression getIndex() {
            return this.index;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final StyleExpression getArray() {
            return this.array;
        }

        public final At copy(StyleExpression index, StyleExpression array) {
            Intrinsics.checkNotNullParameter(index, "index");
            Intrinsics.checkNotNullParameter(array, "array");
            return new At(index, array);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof At)) {
                return false;
            }
            At at = (At) other;
            return Intrinsics.areEqual(this.index, at.index) && Intrinsics.areEqual(this.array, at.array);
        }

        public final StyleExpression getArray() {
            return this.array;
        }

        public final StyleExpression getIndex() {
            return this.index;
        }

        public int hashCode() {
            return this.array.hashCode() + (this.index.hashCode() * 31);
        }

        public String toString() {
            return "At(index=" + this.index + ", array=" + this.array + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: StyleExpression.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003HÆ\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/maps/visual/style/expression/StyleExpression$Concat;", "Lcom/amazon/maps/visual/style/expression/StyleExpression;", "expressions", "", "<init>", "(Ljava/util/List;)V", "getExpressions", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Concat extends StyleExpression {
        private final List<StyleExpression> expressions;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Concat(List<? extends StyleExpression> expressions) {
            super(null);
            Intrinsics.checkNotNullParameter(expressions, "expressions");
            this.expressions = expressions;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Concat copy$default(Concat concat, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = concat.expressions;
            }
            return concat.copy(list);
        }

        public final List<StyleExpression> component1() {
            return this.expressions;
        }

        public final Concat copy(List<? extends StyleExpression> expressions) {
            Intrinsics.checkNotNullParameter(expressions, "expressions");
            return new Concat(expressions);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Concat) && Intrinsics.areEqual(this.expressions, ((Concat) other).expressions);
        }

        public final List<StyleExpression> getExpressions() {
            return this.expressions;
        }

        public int hashCode() {
            return this.expressions.hashCode();
        }

        public String toString() {
            return j$a$$ExternalSyntheticOutline1.m("Concat(expressions=", CrashDetailKeys.CLOSED_PARENTHESIS, this.expressions);
        }
    }

    /* JADX INFO: compiled from: StyleExpression.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\t\u001a\u00020\u0001HÆ\u0003J\t\u0010\n\u001a\u00020\u0001HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0001HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0003\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/amazon/maps/visual/style/expression/StyleExpression$Division;", "Lcom/amazon/maps/visual/style/expression/StyleExpression;", "arg1", "arg2", "<init>", "(Lcom/amazon/maps/visual/style/expression/StyleExpression;Lcom/amazon/maps/visual/style/expression/StyleExpression;)V", "getArg1", "()Lcom/amazon/maps/visual/style/expression/StyleExpression;", "getArg2", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Division extends StyleExpression {
        private final StyleExpression arg1;
        private final StyleExpression arg2;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Division(StyleExpression arg1, StyleExpression arg2) {
            super(null);
            Intrinsics.checkNotNullParameter(arg1, "arg1");
            Intrinsics.checkNotNullParameter(arg2, "arg2");
            this.arg1 = arg1;
            this.arg2 = arg2;
        }

        public static /* synthetic */ Division copy$default(Division division, StyleExpression styleExpression, StyleExpression styleExpression2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                styleExpression = division.arg1;
            }
            if ((i2 & 2) != 0) {
                styleExpression2 = division.arg2;
            }
            return division.copy(styleExpression, styleExpression2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final StyleExpression getArg1() {
            return this.arg1;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final StyleExpression getArg2() {
            return this.arg2;
        }

        public final Division copy(StyleExpression arg1, StyleExpression arg2) {
            Intrinsics.checkNotNullParameter(arg1, "arg1");
            Intrinsics.checkNotNullParameter(arg2, "arg2");
            return new Division(arg1, arg2);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Division)) {
                return false;
            }
            Division division = (Division) other;
            return Intrinsics.areEqual(this.arg1, division.arg1) && Intrinsics.areEqual(this.arg2, division.arg2);
        }

        public final StyleExpression getArg1() {
            return this.arg1;
        }

        public final StyleExpression getArg2() {
            return this.arg2;
        }

        public int hashCode() {
            return this.arg2.hashCode() + (this.arg1.hashCode() * 31);
        }

        public String toString() {
            return "Division(arg1=" + this.arg1 + ", arg2=" + this.arg2 + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: StyleExpression.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0001HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001HÆ\u0001J\u0014\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/amazon/maps/visual/style/expression/StyleExpression$Downcase;", "Lcom/amazon/maps/visual/style/expression/StyleExpression;", "expression", "<init>", "(Lcom/amazon/maps/visual/style/expression/StyleExpression;)V", "getExpression", "()Lcom/amazon/maps/visual/style/expression/StyleExpression;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Downcase extends StyleExpression {
        private final StyleExpression expression;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Downcase(StyleExpression expression) {
            super(null);
            Intrinsics.checkNotNullParameter(expression, "expression");
            this.expression = expression;
        }

        public static /* synthetic */ Downcase copy$default(Downcase downcase, StyleExpression styleExpression, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                styleExpression = downcase.expression;
            }
            return downcase.copy(styleExpression);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final StyleExpression getExpression() {
            return this.expression;
        }

        public final Downcase copy(StyleExpression expression) {
            Intrinsics.checkNotNullParameter(expression, "expression");
            return new Downcase(expression);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Downcase) && Intrinsics.areEqual(this.expression, ((Downcase) other).expression);
        }

        public final StyleExpression getExpression() {
            return this.expression;
        }

        public int hashCode() {
            return this.expression.hashCode();
        }

        public String toString() {
            return "Downcase(expression=" + this.expression + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: StyleExpression.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003HÆ\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/maps/visual/style/expression/StyleExpression$ExpAll;", "Lcom/amazon/maps/visual/style/expression/StyleExpression;", "expressions", "", "<init>", "(Ljava/util/List;)V", "getExpressions", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ExpAll extends StyleExpression {
        private final List<StyleExpression> expressions;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public ExpAll(List<? extends StyleExpression> expressions) {
            super(null);
            Intrinsics.checkNotNullParameter(expressions, "expressions");
            this.expressions = expressions;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ExpAll copy$default(ExpAll expAll, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = expAll.expressions;
            }
            return expAll.copy(list);
        }

        public final List<StyleExpression> component1() {
            return this.expressions;
        }

        public final ExpAll copy(List<? extends StyleExpression> expressions) {
            Intrinsics.checkNotNullParameter(expressions, "expressions");
            return new ExpAll(expressions);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ExpAll) && Intrinsics.areEqual(this.expressions, ((ExpAll) other).expressions);
        }

        public final List<StyleExpression> getExpressions() {
            return this.expressions;
        }

        public int hashCode() {
            return this.expressions.hashCode();
        }

        public String toString() {
            return j$a$$ExternalSyntheticOutline1.m("ExpAll(expressions=", CrashDetailKeys.CLOSED_PARENTHESIS, this.expressions);
        }
    }

    /* JADX INFO: compiled from: StyleExpression.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003HÆ\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/maps/visual/style/expression/StyleExpression$ExpAny;", "Lcom/amazon/maps/visual/style/expression/StyleExpression;", "expressions", "", "<init>", "(Ljava/util/List;)V", "getExpressions", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ExpAny extends StyleExpression {
        private final List<StyleExpression> expressions;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public ExpAny(List<? extends StyleExpression> expressions) {
            super(null);
            Intrinsics.checkNotNullParameter(expressions, "expressions");
            this.expressions = expressions;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ExpAny copy$default(ExpAny expAny, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = expAny.expressions;
            }
            return expAny.copy(list);
        }

        public final List<StyleExpression> component1() {
            return this.expressions;
        }

        public final ExpAny copy(List<? extends StyleExpression> expressions) {
            Intrinsics.checkNotNullParameter(expressions, "expressions");
            return new ExpAny(expressions);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ExpAny) && Intrinsics.areEqual(this.expressions, ((ExpAny) other).expressions);
        }

        public final List<StyleExpression> getExpressions() {
            return this.expressions;
        }

        public int hashCode() {
            return this.expressions.hashCode();
        }

        public String toString() {
            return j$a$$ExternalSyntheticOutline1.m("ExpAny(expressions=", CrashDetailKeys.CLOSED_PARENTHESIS, this.expressions);
        }
    }

    /* JADX INFO: compiled from: StyleExpression.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\t\u001a\u00020\u0001HÆ\u0003J\t\u0010\n\u001a\u00020\u0001HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0001HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0003\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/amazon/maps/visual/style/expression/StyleExpression$ExpEq;", "Lcom/amazon/maps/visual/style/expression/StyleExpression;", "arg1", "arg2", "<init>", "(Lcom/amazon/maps/visual/style/expression/StyleExpression;Lcom/amazon/maps/visual/style/expression/StyleExpression;)V", "getArg1", "()Lcom/amazon/maps/visual/style/expression/StyleExpression;", "getArg2", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ExpEq extends StyleExpression {
        private final StyleExpression arg1;
        private final StyleExpression arg2;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ExpEq(StyleExpression arg1, StyleExpression arg2) {
            super(null);
            Intrinsics.checkNotNullParameter(arg1, "arg1");
            Intrinsics.checkNotNullParameter(arg2, "arg2");
            this.arg1 = arg1;
            this.arg2 = arg2;
        }

        public static /* synthetic */ ExpEq copy$default(ExpEq expEq, StyleExpression styleExpression, StyleExpression styleExpression2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                styleExpression = expEq.arg1;
            }
            if ((i2 & 2) != 0) {
                styleExpression2 = expEq.arg2;
            }
            return expEq.copy(styleExpression, styleExpression2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final StyleExpression getArg1() {
            return this.arg1;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final StyleExpression getArg2() {
            return this.arg2;
        }

        public final ExpEq copy(StyleExpression arg1, StyleExpression arg2) {
            Intrinsics.checkNotNullParameter(arg1, "arg1");
            Intrinsics.checkNotNullParameter(arg2, "arg2");
            return new ExpEq(arg1, arg2);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ExpEq)) {
                return false;
            }
            ExpEq expEq = (ExpEq) other;
            return Intrinsics.areEqual(this.arg1, expEq.arg1) && Intrinsics.areEqual(this.arg2, expEq.arg2);
        }

        public final StyleExpression getArg1() {
            return this.arg1;
        }

        public final StyleExpression getArg2() {
            return this.arg2;
        }

        public int hashCode() {
            return this.arg2.hashCode() + (this.arg1.hashCode() * 31);
        }

        public String toString() {
            return "ExpEq(arg1=" + this.arg1 + ", arg2=" + this.arg2 + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: StyleExpression.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\t\u001a\u00020\u0001HÆ\u0003J\t\u0010\n\u001a\u00020\u0001HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0001HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0003\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/amazon/maps/visual/style/expression/StyleExpression$ExpGt;", "Lcom/amazon/maps/visual/style/expression/StyleExpression;", "arg1", "arg2", "<init>", "(Lcom/amazon/maps/visual/style/expression/StyleExpression;Lcom/amazon/maps/visual/style/expression/StyleExpression;)V", "getArg1", "()Lcom/amazon/maps/visual/style/expression/StyleExpression;", "getArg2", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ExpGt extends StyleExpression {
        private final StyleExpression arg1;
        private final StyleExpression arg2;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ExpGt(StyleExpression arg1, StyleExpression arg2) {
            super(null);
            Intrinsics.checkNotNullParameter(arg1, "arg1");
            Intrinsics.checkNotNullParameter(arg2, "arg2");
            this.arg1 = arg1;
            this.arg2 = arg2;
        }

        public static /* synthetic */ ExpGt copy$default(ExpGt expGt, StyleExpression styleExpression, StyleExpression styleExpression2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                styleExpression = expGt.arg1;
            }
            if ((i2 & 2) != 0) {
                styleExpression2 = expGt.arg2;
            }
            return expGt.copy(styleExpression, styleExpression2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final StyleExpression getArg1() {
            return this.arg1;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final StyleExpression getArg2() {
            return this.arg2;
        }

        public final ExpGt copy(StyleExpression arg1, StyleExpression arg2) {
            Intrinsics.checkNotNullParameter(arg1, "arg1");
            Intrinsics.checkNotNullParameter(arg2, "arg2");
            return new ExpGt(arg1, arg2);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ExpGt)) {
                return false;
            }
            ExpGt expGt = (ExpGt) other;
            return Intrinsics.areEqual(this.arg1, expGt.arg1) && Intrinsics.areEqual(this.arg2, expGt.arg2);
        }

        public final StyleExpression getArg1() {
            return this.arg1;
        }

        public final StyleExpression getArg2() {
            return this.arg2;
        }

        public int hashCode() {
            return this.arg2.hashCode() + (this.arg1.hashCode() * 31);
        }

        public String toString() {
            return "ExpGt(arg1=" + this.arg1 + ", arg2=" + this.arg2 + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: StyleExpression.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\t\u001a\u00020\u0001HÆ\u0003J\t\u0010\n\u001a\u00020\u0001HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0001HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0003\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/amazon/maps/visual/style/expression/StyleExpression$ExpGte;", "Lcom/amazon/maps/visual/style/expression/StyleExpression;", "arg1", "arg2", "<init>", "(Lcom/amazon/maps/visual/style/expression/StyleExpression;Lcom/amazon/maps/visual/style/expression/StyleExpression;)V", "getArg1", "()Lcom/amazon/maps/visual/style/expression/StyleExpression;", "getArg2", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ExpGte extends StyleExpression {
        private final StyleExpression arg1;
        private final StyleExpression arg2;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ExpGte(StyleExpression arg1, StyleExpression arg2) {
            super(null);
            Intrinsics.checkNotNullParameter(arg1, "arg1");
            Intrinsics.checkNotNullParameter(arg2, "arg2");
            this.arg1 = arg1;
            this.arg2 = arg2;
        }

        public static /* synthetic */ ExpGte copy$default(ExpGte expGte, StyleExpression styleExpression, StyleExpression styleExpression2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                styleExpression = expGte.arg1;
            }
            if ((i2 & 2) != 0) {
                styleExpression2 = expGte.arg2;
            }
            return expGte.copy(styleExpression, styleExpression2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final StyleExpression getArg1() {
            return this.arg1;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final StyleExpression getArg2() {
            return this.arg2;
        }

        public final ExpGte copy(StyleExpression arg1, StyleExpression arg2) {
            Intrinsics.checkNotNullParameter(arg1, "arg1");
            Intrinsics.checkNotNullParameter(arg2, "arg2");
            return new ExpGte(arg1, arg2);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ExpGte)) {
                return false;
            }
            ExpGte expGte = (ExpGte) other;
            return Intrinsics.areEqual(this.arg1, expGte.arg1) && Intrinsics.areEqual(this.arg2, expGte.arg2);
        }

        public final StyleExpression getArg1() {
            return this.arg1;
        }

        public final StyleExpression getArg2() {
            return this.arg2;
        }

        public int hashCode() {
            return this.arg2.hashCode() + (this.arg1.hashCode() * 31);
        }

        public String toString() {
            return "ExpGte(arg1=" + this.arg1 + ", arg2=" + this.arg2 + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: StyleExpression.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\t\u001a\u00020\u0001HÆ\u0003J\t\u0010\n\u001a\u00020\u0001HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0001HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0003\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/amazon/maps/visual/style/expression/StyleExpression$ExpLt;", "Lcom/amazon/maps/visual/style/expression/StyleExpression;", "arg1", "arg2", "<init>", "(Lcom/amazon/maps/visual/style/expression/StyleExpression;Lcom/amazon/maps/visual/style/expression/StyleExpression;)V", "getArg1", "()Lcom/amazon/maps/visual/style/expression/StyleExpression;", "getArg2", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ExpLt extends StyleExpression {
        private final StyleExpression arg1;
        private final StyleExpression arg2;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ExpLt(StyleExpression arg1, StyleExpression arg2) {
            super(null);
            Intrinsics.checkNotNullParameter(arg1, "arg1");
            Intrinsics.checkNotNullParameter(arg2, "arg2");
            this.arg1 = arg1;
            this.arg2 = arg2;
        }

        public static /* synthetic */ ExpLt copy$default(ExpLt expLt, StyleExpression styleExpression, StyleExpression styleExpression2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                styleExpression = expLt.arg1;
            }
            if ((i2 & 2) != 0) {
                styleExpression2 = expLt.arg2;
            }
            return expLt.copy(styleExpression, styleExpression2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final StyleExpression getArg1() {
            return this.arg1;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final StyleExpression getArg2() {
            return this.arg2;
        }

        public final ExpLt copy(StyleExpression arg1, StyleExpression arg2) {
            Intrinsics.checkNotNullParameter(arg1, "arg1");
            Intrinsics.checkNotNullParameter(arg2, "arg2");
            return new ExpLt(arg1, arg2);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ExpLt)) {
                return false;
            }
            ExpLt expLt = (ExpLt) other;
            return Intrinsics.areEqual(this.arg1, expLt.arg1) && Intrinsics.areEqual(this.arg2, expLt.arg2);
        }

        public final StyleExpression getArg1() {
            return this.arg1;
        }

        public final StyleExpression getArg2() {
            return this.arg2;
        }

        public int hashCode() {
            return this.arg2.hashCode() + (this.arg1.hashCode() * 31);
        }

        public String toString() {
            return "ExpLt(arg1=" + this.arg1 + ", arg2=" + this.arg2 + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: StyleExpression.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\t\u001a\u00020\u0001HÆ\u0003J\t\u0010\n\u001a\u00020\u0001HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0001HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0003\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/amazon/maps/visual/style/expression/StyleExpression$ExpLte;", "Lcom/amazon/maps/visual/style/expression/StyleExpression;", "arg1", "arg2", "<init>", "(Lcom/amazon/maps/visual/style/expression/StyleExpression;Lcom/amazon/maps/visual/style/expression/StyleExpression;)V", "getArg1", "()Lcom/amazon/maps/visual/style/expression/StyleExpression;", "getArg2", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ExpLte extends StyleExpression {
        private final StyleExpression arg1;
        private final StyleExpression arg2;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ExpLte(StyleExpression arg1, StyleExpression arg2) {
            super(null);
            Intrinsics.checkNotNullParameter(arg1, "arg1");
            Intrinsics.checkNotNullParameter(arg2, "arg2");
            this.arg1 = arg1;
            this.arg2 = arg2;
        }

        public static /* synthetic */ ExpLte copy$default(ExpLte expLte, StyleExpression styleExpression, StyleExpression styleExpression2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                styleExpression = expLte.arg1;
            }
            if ((i2 & 2) != 0) {
                styleExpression2 = expLte.arg2;
            }
            return expLte.copy(styleExpression, styleExpression2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final StyleExpression getArg1() {
            return this.arg1;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final StyleExpression getArg2() {
            return this.arg2;
        }

        public final ExpLte copy(StyleExpression arg1, StyleExpression arg2) {
            Intrinsics.checkNotNullParameter(arg1, "arg1");
            Intrinsics.checkNotNullParameter(arg2, "arg2");
            return new ExpLte(arg1, arg2);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ExpLte)) {
                return false;
            }
            ExpLte expLte = (ExpLte) other;
            return Intrinsics.areEqual(this.arg1, expLte.arg1) && Intrinsics.areEqual(this.arg2, expLte.arg2);
        }

        public final StyleExpression getArg1() {
            return this.arg1;
        }

        public final StyleExpression getArg2() {
            return this.arg2;
        }

        public int hashCode() {
            return this.arg2.hashCode() + (this.arg1.hashCode() * 31);
        }

        public String toString() {
            return "ExpLte(arg1=" + this.arg1 + ", arg2=" + this.arg2 + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: StyleExpression.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\t\u001a\u00020\u0001HÆ\u0003J\t\u0010\n\u001a\u00020\u0001HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0001HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0003\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/amazon/maps/visual/style/expression/StyleExpression$ExpNeq;", "Lcom/amazon/maps/visual/style/expression/StyleExpression;", "arg1", "arg2", "<init>", "(Lcom/amazon/maps/visual/style/expression/StyleExpression;Lcom/amazon/maps/visual/style/expression/StyleExpression;)V", "getArg1", "()Lcom/amazon/maps/visual/style/expression/StyleExpression;", "getArg2", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ExpNeq extends StyleExpression {
        private final StyleExpression arg1;
        private final StyleExpression arg2;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ExpNeq(StyleExpression arg1, StyleExpression arg2) {
            super(null);
            Intrinsics.checkNotNullParameter(arg1, "arg1");
            Intrinsics.checkNotNullParameter(arg2, "arg2");
            this.arg1 = arg1;
            this.arg2 = arg2;
        }

        public static /* synthetic */ ExpNeq copy$default(ExpNeq expNeq, StyleExpression styleExpression, StyleExpression styleExpression2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                styleExpression = expNeq.arg1;
            }
            if ((i2 & 2) != 0) {
                styleExpression2 = expNeq.arg2;
            }
            return expNeq.copy(styleExpression, styleExpression2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final StyleExpression getArg1() {
            return this.arg1;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final StyleExpression getArg2() {
            return this.arg2;
        }

        public final ExpNeq copy(StyleExpression arg1, StyleExpression arg2) {
            Intrinsics.checkNotNullParameter(arg1, "arg1");
            Intrinsics.checkNotNullParameter(arg2, "arg2");
            return new ExpNeq(arg1, arg2);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ExpNeq)) {
                return false;
            }
            ExpNeq expNeq = (ExpNeq) other;
            return Intrinsics.areEqual(this.arg1, expNeq.arg1) && Intrinsics.areEqual(this.arg2, expNeq.arg2);
        }

        public final StyleExpression getArg1() {
            return this.arg1;
        }

        public final StyleExpression getArg2() {
            return this.arg2;
        }

        public int hashCode() {
            return this.arg2.hashCode() + (this.arg1.hashCode() * 31);
        }

        public String toString() {
            return "ExpNeq(arg1=" + this.arg1 + ", arg2=" + this.arg2 + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: StyleExpression.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0001HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001HÆ\u0001J\u0014\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/amazon/maps/visual/style/expression/StyleExpression$ExpNot;", "Lcom/amazon/maps/visual/style/expression/StyleExpression;", "expression", "<init>", "(Lcom/amazon/maps/visual/style/expression/StyleExpression;)V", "getExpression", "()Lcom/amazon/maps/visual/style/expression/StyleExpression;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ExpNot extends StyleExpression {
        private final StyleExpression expression;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ExpNot(StyleExpression expression) {
            super(null);
            Intrinsics.checkNotNullParameter(expression, "expression");
            this.expression = expression;
        }

        public static /* synthetic */ ExpNot copy$default(ExpNot expNot, StyleExpression styleExpression, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                styleExpression = expNot.expression;
            }
            return expNot.copy(styleExpression);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final StyleExpression getExpression() {
            return this.expression;
        }

        public final ExpNot copy(StyleExpression expression) {
            Intrinsics.checkNotNullParameter(expression, "expression");
            return new ExpNot(expression);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ExpNot) && Intrinsics.areEqual(this.expression, ((ExpNot) other).expression);
        }

        public final StyleExpression getExpression() {
            return this.expression;
        }

        public int hashCode() {
            return this.expression.hashCode();
        }

        public String toString() {
            return "ExpNot(expression=" + this.expression + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: StyleExpression.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/maps/visual/style/expression/StyleExpression$Format;", "Lcom/amazon/maps/visual/style/expression/StyleExpression;", "entries", "", "Lcom/amazon/maps/visual/style/expression/StyleExpressionFormatEntry;", "<init>", "(Ljava/util/List;)V", "getEntries", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Format extends StyleExpression {
        private final List<StyleExpressionFormatEntry> entries;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Format(List<StyleExpressionFormatEntry> entries) {
            super(null);
            Intrinsics.checkNotNullParameter(entries, "entries");
            this.entries = entries;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Format copy$default(Format format, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = format.entries;
            }
            return format.copy(list);
        }

        public final List<StyleExpressionFormatEntry> component1() {
            return this.entries;
        }

        public final Format copy(List<StyleExpressionFormatEntry> entries) {
            Intrinsics.checkNotNullParameter(entries, "entries");
            return new Format(entries);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Format) && Intrinsics.areEqual(this.entries, ((Format) other).entries);
        }

        public final List<StyleExpressionFormatEntry> getEntries() {
            return this.entries;
        }

        public int hashCode() {
            return this.entries.hashCode();
        }

        public String toString() {
            return j$a$$ExternalSyntheticOutline1.m("Format(entries=", CrashDetailKeys.CLOSED_PARENTHESIS, this.entries);
        }
    }

    /* JADX INFO: compiled from: StyleExpression.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/maps/visual/style/expression/StyleExpression$GeometryType;", "Lcom/amazon/maps/visual/style/expression/StyleExpression;", "<init>", "()V", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class GeometryType extends StyleExpression {
        public static final GeometryType INSTANCE = new GeometryType();

        private GeometryType() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: StyleExpression.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/maps/visual/style/expression/StyleExpression$Get;", "Lcom/amazon/maps/visual/style/expression/StyleExpression;", "field", "", "<init>", "(Ljava/lang/String;)V", "getField", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Get extends StyleExpression {
        private final String field;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Get(String field) {
            super(null);
            Intrinsics.checkNotNullParameter(field, "field");
            this.field = field;
        }

        public static /* synthetic */ Get copy$default(Get get, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = get.field;
            }
            return get.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getField() {
            return this.field;
        }

        public final Get copy(String field) {
            Intrinsics.checkNotNullParameter(field, "field");
            return new Get(field);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Get) && Intrinsics.areEqual(this.field, ((Get) other).field);
        }

        public final String getField() {
            return this.field;
        }

        public int hashCode() {
            return this.field.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Get(field=", this.field, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: StyleExpression.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/maps/visual/style/expression/StyleExpression$Has;", "Lcom/amazon/maps/visual/style/expression/StyleExpression;", "field", "", "<init>", "(Ljava/lang/String;)V", "getField", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Has extends StyleExpression {
        private final String field;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Has(String field) {
            super(null);
            Intrinsics.checkNotNullParameter(field, "field");
            this.field = field;
        }

        public static /* synthetic */ Has copy$default(Has has, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = has.field;
            }
            return has.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getField() {
            return this.field;
        }

        public final Has copy(String field) {
            Intrinsics.checkNotNullParameter(field, "field");
            return new Has(field);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Has) && Intrinsics.areEqual(this.field, ((Has) other).field);
        }

        public final String getField() {
            return this.field;
        }

        public int hashCode() {
            return this.field.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Has(field=", this.field, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: StyleExpression.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/maps/visual/style/expression/StyleExpression$HeatmapDensity;", "Lcom/amazon/maps/visual/style/expression/StyleExpression;", "<init>", "()V", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class HeatmapDensity extends StyleExpression {
        public static final HeatmapDensity INSTANCE = new HeatmapDensity();

        private HeatmapDensity() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: StyleExpression.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/maps/visual/style/expression/StyleExpression$Id;", "Lcom/amazon/maps/visual/style/expression/StyleExpression;", "<init>", "()V", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Id extends StyleExpression {
        public static final Id INSTANCE = new Id();

        private Id() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: StyleExpression.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\t\u001a\u00020\u0001HÆ\u0003J\t\u0010\n\u001a\u00020\u0001HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0001HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0003\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/amazon/maps/visual/style/expression/StyleExpression$InArray;", "Lcom/amazon/maps/visual/style/expression/StyleExpression;", "key", "array", "<init>", "(Lcom/amazon/maps/visual/style/expression/StyleExpression;Lcom/amazon/maps/visual/style/expression/StyleExpression;)V", "getKey", "()Lcom/amazon/maps/visual/style/expression/StyleExpression;", "getArray", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class InArray extends StyleExpression {
        private final StyleExpression array;
        private final StyleExpression key;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InArray(StyleExpression key, StyleExpression array) {
            super(null);
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(array, "array");
            this.key = key;
            this.array = array;
        }

        public static /* synthetic */ InArray copy$default(InArray inArray, StyleExpression styleExpression, StyleExpression styleExpression2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                styleExpression = inArray.key;
            }
            if ((i2 & 2) != 0) {
                styleExpression2 = inArray.array;
            }
            return inArray.copy(styleExpression, styleExpression2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final StyleExpression getKey() {
            return this.key;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final StyleExpression getArray() {
            return this.array;
        }

        public final InArray copy(StyleExpression key, StyleExpression array) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(array, "array");
            return new InArray(key, array);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InArray)) {
                return false;
            }
            InArray inArray = (InArray) other;
            return Intrinsics.areEqual(this.key, inArray.key) && Intrinsics.areEqual(this.array, inArray.array);
        }

        public final StyleExpression getArray() {
            return this.array;
        }

        public final StyleExpression getKey() {
            return this.key;
        }

        public int hashCode() {
            return this.array.hashCode() + (this.key.hashCode() * 31);
        }

        public String toString() {
            return "InArray(key=" + this.key + ", array=" + this.array + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: StyleExpression.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0001\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0001\u0012\u000e\b\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0001HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J9\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00012\u000e\b\u0003\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001f"}, d2 = {"Lcom/amazon/maps/visual/style/expression/StyleExpression$Interpolate;", "Lcom/amazon/maps/visual/style/expression/StyleExpression;", "interpolation", "Lcom/amazon/maps/visual/style/expression/StyleExpression$InterpolationType;", HistoryManagerImpl.INPUT_KEY, "default", MagicStopsDaoConstants.TABLE_STOPS, "", "Lcom/amazon/maps/visual/style/expression/StyleExpressionStop;", "<init>", "(Lcom/amazon/maps/visual/style/expression/StyleExpression$InterpolationType;Lcom/amazon/maps/visual/style/expression/StyleExpression;Lcom/amazon/maps/visual/style/expression/StyleExpression;Ljava/util/List;)V", "getInterpolation", "()Lcom/amazon/maps/visual/style/expression/StyleExpression$InterpolationType;", "getInput", "()Lcom/amazon/maps/visual/style/expression/StyleExpression;", "getDefault", "getStops", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Interpolate extends StyleExpression {
        private final StyleExpression default;
        private final StyleExpression input;
        private final InterpolationType interpolation;
        private final List<StyleExpressionStop> stops;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Interpolate(InterpolationType interpolation, StyleExpression input, StyleExpression styleExpression, @Size(min = 1) List<StyleExpressionStop> stops) {
            super(null);
            Intrinsics.checkNotNullParameter(interpolation, "interpolation");
            Intrinsics.checkNotNullParameter(input, "input");
            Intrinsics.checkNotNullParameter(stops, "stops");
            this.interpolation = interpolation;
            this.input = input;
            this.default = styleExpression;
            this.stops = stops;
        }

        public /* synthetic */ Interpolate(InterpolationType interpolationType, StyleExpression styleExpression, StyleExpression styleExpression2, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(interpolationType, styleExpression, (i2 & 4) != 0 ? null : styleExpression2, list);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Interpolate copy$default(Interpolate interpolate, InterpolationType interpolationType, StyleExpression styleExpression, StyleExpression styleExpression2, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                interpolationType = interpolate.interpolation;
            }
            if ((i2 & 2) != 0) {
                styleExpression = interpolate.input;
            }
            if ((i2 & 4) != 0) {
                styleExpression2 = interpolate.default;
            }
            if ((i2 & 8) != 0) {
                list = interpolate.stops;
            }
            return interpolate.copy(interpolationType, styleExpression, styleExpression2, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final InterpolationType getInterpolation() {
            return this.interpolation;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final StyleExpression getInput() {
            return this.input;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final StyleExpression getDefault() {
            return this.default;
        }

        public final List<StyleExpressionStop> component4() {
            return this.stops;
        }

        public final Interpolate copy(InterpolationType interpolation, StyleExpression input, StyleExpression styleExpression, @Size(min = 1) List<StyleExpressionStop> stops) {
            Intrinsics.checkNotNullParameter(interpolation, "interpolation");
            Intrinsics.checkNotNullParameter(input, "input");
            Intrinsics.checkNotNullParameter(stops, "stops");
            return new Interpolate(interpolation, input, styleExpression, stops);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Interpolate)) {
                return false;
            }
            Interpolate interpolate = (Interpolate) other;
            return Intrinsics.areEqual(this.interpolation, interpolate.interpolation) && Intrinsics.areEqual(this.input, interpolate.input) && Intrinsics.areEqual(this.default, interpolate.default) && Intrinsics.areEqual(this.stops, interpolate.stops);
        }

        public final StyleExpression getDefault() {
            return this.default;
        }

        public final StyleExpression getInput() {
            return this.input;
        }

        public final InterpolationType getInterpolation() {
            return this.interpolation;
        }

        public final List<StyleExpressionStop> getStops() {
            return this.stops;
        }

        public int hashCode() {
            int iHashCode = (this.input.hashCode() + (this.interpolation.hashCode() * 31)) * 31;
            StyleExpression styleExpression = this.default;
            return this.stops.hashCode() + ((iHashCode + (styleExpression == null ? 0 : styleExpression.hashCode())) * 31);
        }

        public String toString() {
            return "Interpolate(interpolation=" + this.interpolation + ", input=" + this.input + ", default=" + this.default + ", stops=" + this.stops + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: StyleExpression.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/maps/visual/style/expression/StyleExpression$InterpolationType;", "", "<init>", "()V", "Linear", "Exponential", "CubicBezier", "Lcom/amazon/maps/visual/style/expression/StyleExpression$InterpolationType$CubicBezier;", "Lcom/amazon/maps/visual/style/expression/StyleExpression$InterpolationType$Exponential;", "Lcom/amazon/maps/visual/style/expression/StyleExpression$InterpolationType$Linear;", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static abstract class InterpolationType {

        /* JADX INFO: compiled from: StyleExpression.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001b"}, d2 = {"Lcom/amazon/maps/visual/style/expression/StyleExpression$InterpolationType$CubicBezier;", "Lcom/amazon/maps/visual/style/expression/StyleExpression$InterpolationType;", "x1", "", "y1", "x2", "y2", "<init>", "(DDDD)V", "getX1", "()D", "getY1", "getX2", "getY2", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class CubicBezier extends InterpolationType {
            private final double x1;
            private final double x2;
            private final double y1;
            private final double y2;

            public CubicBezier(double d2, double d3, double d4, double d5) {
                super(null);
                this.x1 = d2;
                this.y1 = d3;
                this.x2 = d4;
                this.y2 = d5;
            }

            public static /* synthetic */ CubicBezier copy$default(CubicBezier cubicBezier, double d2, double d3, double d4, double d5, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    d2 = cubicBezier.x1;
                }
                double d6 = d2;
                if ((i2 & 2) != 0) {
                    d3 = cubicBezier.y1;
                }
                double d7 = d3;
                if ((i2 & 4) != 0) {
                    d4 = cubicBezier.x2;
                }
                return cubicBezier.copy(d6, d7, d4, (i2 & 8) != 0 ? cubicBezier.y2 : d5);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final double getX1() {
                return this.x1;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final double getY1() {
                return this.y1;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final double getX2() {
                return this.x2;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final double getY2() {
                return this.y2;
            }

            public final CubicBezier copy(double x1, double y1, double x2, double y2) {
                return new CubicBezier(x1, y1, x2, y2);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof CubicBezier)) {
                    return false;
                }
                CubicBezier cubicBezier = (CubicBezier) other;
                return Double.compare(this.x1, cubicBezier.x1) == 0 && Double.compare(this.y1, cubicBezier.y1) == 0 && Double.compare(this.x2, cubicBezier.x2) == 0 && Double.compare(this.y2, cubicBezier.y2) == 0;
            }

            public final double getX1() {
                return this.x1;
            }

            public final double getX2() {
                return this.x2;
            }

            public final double getY1() {
                return this.y1;
            }

            public final double getY2() {
                return this.y2;
            }

            public int hashCode() {
                return Double.hashCode(this.y2) + ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.x2, ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.y1, Double.hashCode(this.x1) * 31, 31), 31);
            }

            public String toString() {
                double d2 = this.x1;
                double d3 = this.y1;
                double d4 = this.x2;
                double d5 = this.y2;
                StringBuilder sbM = BackStackRecord$$ExternalSyntheticOutline0.m(d2, "CubicBezier(x1=", ", y1=");
                sbM.append(d3);
                FtsTableInfo$$ExternalSyntheticOutline0.m(d4, ", x2=", ", y2=", sbM);
                return zzbe$$ExternalSyntheticOutline0.m(sbM, d5, CrashDetailKeys.CLOSED_PARENTHESIS);
            }
        }

        /* JADX INFO: compiled from: StyleExpression.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/maps/visual/style/expression/StyleExpression$InterpolationType$Exponential;", "Lcom/amazon/maps/visual/style/expression/StyleExpression$InterpolationType;", Constants.SENSITIVITY_BASE, "", "<init>", "(D)V", "getBase", "()D", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class Exponential extends InterpolationType {
            private final double base;

            public Exponential(double d2) {
                super(null);
                this.base = d2;
            }

            public static /* synthetic */ Exponential copy$default(Exponential exponential, double d2, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    d2 = exponential.base;
                }
                return exponential.copy(d2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final double getBase() {
                return this.base;
            }

            public final Exponential copy(double base) {
                return new Exponential(base);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Exponential) && Double.compare(this.base, ((Exponential) other).base) == 0;
            }

            public final double getBase() {
                return this.base;
            }

            public int hashCode() {
                return Double.hashCode(this.base);
            }

            public String toString() {
                return "Exponential(base=" + this.base + CrashDetailKeys.CLOSED_PARENTHESIS;
            }
        }

        /* JADX INFO: compiled from: StyleExpression.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/maps/visual/style/expression/StyleExpression$InterpolationType$Linear;", "Lcom/amazon/maps/visual/style/expression/StyleExpression$InterpolationType;", "<init>", "()V", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Linear extends InterpolationType {
            public static final Linear INSTANCE = new Linear();

            private Linear() {
                super(null);
            }
        }

        private InterpolationType() {
        }

        public /* synthetic */ InterpolationType(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: StyleExpression.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0001HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001HÆ\u0001J\u0014\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/amazon/maps/visual/style/expression/StyleExpression$Length;", "Lcom/amazon/maps/visual/style/expression/StyleExpression;", HistoryManagerImpl.INPUT_KEY, "<init>", "(Lcom/amazon/maps/visual/style/expression/StyleExpression;)V", "getInput", "()Lcom/amazon/maps/visual/style/expression/StyleExpression;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Length extends StyleExpression {
        private final StyleExpression input;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Length(StyleExpression input) {
            super(null);
            Intrinsics.checkNotNullParameter(input, "input");
            this.input = input;
        }

        public static /* synthetic */ Length copy$default(Length length, StyleExpression styleExpression, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                styleExpression = length.input;
            }
            return length.copy(styleExpression);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final StyleExpression getInput() {
            return this.input;
        }

        public final Length copy(StyleExpression input) {
            Intrinsics.checkNotNullParameter(input, "input");
            return new Length(input);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Length) && Intrinsics.areEqual(this.input, ((Length) other).input);
        }

        public final StyleExpression getInput() {
            return this.input;
        }

        public int hashCode() {
            return this.input.hashCode();
        }

        public String toString() {
            return "Length(input=" + this.input + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: StyleExpression.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0001HÆ\u0003J#\u0010\r\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0001HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/amazon/maps/visual/style/expression/StyleExpression$Let;", "Lcom/amazon/maps/visual/style/expression/StyleExpression;", "bindings", "", "expression", "<init>", "(Ljava/util/List;Lcom/amazon/maps/visual/style/expression/StyleExpression;)V", "getBindings", "()Ljava/util/List;", "getExpression", "()Lcom/amazon/maps/visual/style/expression/StyleExpression;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Let extends StyleExpression {
        private final List<StyleExpression> bindings;
        private final StyleExpression expression;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Let(List<? extends StyleExpression> bindings, StyleExpression expression) {
            super(null);
            Intrinsics.checkNotNullParameter(bindings, "bindings");
            Intrinsics.checkNotNullParameter(expression, "expression");
            this.bindings = bindings;
            this.expression = expression;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Let copy$default(Let let, List list, StyleExpression styleExpression, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = let.bindings;
            }
            if ((i2 & 2) != 0) {
                styleExpression = let.expression;
            }
            return let.copy(list, styleExpression);
        }

        public final List<StyleExpression> component1() {
            return this.bindings;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final StyleExpression getExpression() {
            return this.expression;
        }

        public final Let copy(List<? extends StyleExpression> bindings, StyleExpression expression) {
            Intrinsics.checkNotNullParameter(bindings, "bindings");
            Intrinsics.checkNotNullParameter(expression, "expression");
            return new Let(bindings, expression);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Let)) {
                return false;
            }
            Let let = (Let) other;
            return Intrinsics.areEqual(this.bindings, let.bindings) && Intrinsics.areEqual(this.expression, let.expression);
        }

        public final List<StyleExpression> getBindings() {
            return this.bindings;
        }

        public final StyleExpression getExpression() {
            return this.expression;
        }

        public int hashCode() {
            return this.expression.hashCode() + (this.bindings.hashCode() * 31);
        }

        public String toString() {
            return "Let(bindings=" + this.bindings + ", expression=" + this.expression + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: StyleExpression.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/maps/visual/style/expression/StyleExpression$LineProgress;", "Lcom/amazon/maps/visual/style/expression/StyleExpression;", "<init>", "()V", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class LineProgress extends StyleExpression {
        public static final LineProgress INSTANCE = new LineProgress();

        private LineProgress() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: StyleExpression.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0004HÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/amazon/maps/visual/style/expression/StyleExpression$LiteralArray;", "Lcom/amazon/maps/visual/style/expression/StyleExpression;", "value", "", "", "<init>", "(Ljava/util/List;)V", "getValue", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class LiteralArray extends StyleExpression {
        private final List<Object> value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LiteralArray(List<? extends Object> value) {
            super(null);
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ LiteralArray copy$default(LiteralArray literalArray, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = literalArray.value;
            }
            return literalArray.copy(list);
        }

        public final List<Object> component1() {
            return this.value;
        }

        public final LiteralArray copy(List<? extends Object> value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return new LiteralArray(value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LiteralArray) && Intrinsics.areEqual(this.value, ((LiteralArray) other).value);
        }

        public final List<Object> getValue() {
            return this.value;
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        public String toString() {
            return j$a$$ExternalSyntheticOutline1.m("LiteralArray(value=", CrashDetailKeys.CLOSED_PARENTHESIS, this.value);
        }
    }

    /* JADX INFO: compiled from: StyleExpression.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/maps/visual/style/expression/StyleExpression$LiteralBoolean;", "Lcom/amazon/maps/visual/style/expression/StyleExpression;", "value", "", "<init>", "(Z)V", "getValue", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class LiteralBoolean extends StyleExpression {
        private final boolean value;

        public LiteralBoolean(boolean z2) {
            super(null);
            this.value = z2;
        }

        public static /* synthetic */ LiteralBoolean copy$default(LiteralBoolean literalBoolean, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = literalBoolean.value;
            }
            return literalBoolean.copy(z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getValue() {
            return this.value;
        }

        public final LiteralBoolean copy(boolean value) {
            return new LiteralBoolean(value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LiteralBoolean) && this.value == ((LiteralBoolean) other).value;
        }

        public final boolean getValue() {
            return this.value;
        }

        public int hashCode() {
            return Boolean.hashCode(this.value);
        }

        public String toString() {
            return FirebaseCommonRegistrar$$ExternalSyntheticLambda0.m("LiteralBoolean(value=", CrashDetailKeys.CLOSED_PARENTHESIS, this.value);
        }
    }

    /* JADX INFO: compiled from: StyleExpression.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/maps/visual/style/expression/StyleExpression$LiteralColor;", "Lcom/amazon/maps/visual/style/expression/StyleExpression;", "value", "", "<init>", "(I)V", "getValue", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class LiteralColor extends StyleExpression {
        private final int value;

        public LiteralColor(int i2) {
            super(null);
            this.value = i2;
        }

        public static /* synthetic */ LiteralColor copy$default(LiteralColor literalColor, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i2 = literalColor.value;
            }
            return literalColor.copy(i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getValue() {
            return this.value;
        }

        public final LiteralColor copy(int value) {
            return new LiteralColor(value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LiteralColor) && this.value == ((LiteralColor) other).value;
        }

        public final int getValue() {
            return this.value;
        }

        public int hashCode() {
            return Integer.hashCode(this.value);
        }

        public String toString() {
            return Transition$$ExternalSyntheticLambda2.m(this.value, "LiteralColor(value=", CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: StyleExpression.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0004\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/maps/visual/style/expression/StyleExpression$LiteralNumber;", "Lcom/amazon/maps/visual/style/expression/StyleExpression;", "value", "", "<init>", "(Ljava/lang/Number;)V", "getValue", "()Ljava/lang/Number;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class LiteralNumber extends StyleExpression {
        private final Number value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LiteralNumber(Number value) {
            super(null);
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
        }

        public static /* synthetic */ LiteralNumber copy$default(LiteralNumber literalNumber, Number number, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                number = literalNumber.value;
            }
            return literalNumber.copy(number);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Number getValue() {
            return this.value;
        }

        public final LiteralNumber copy(Number value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return new LiteralNumber(value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LiteralNumber) && Intrinsics.areEqual(this.value, ((LiteralNumber) other).value);
        }

        public final Number getValue() {
            return this.value;
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        public String toString() {
            return "LiteralNumber(value=" + this.value + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: StyleExpression.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/maps/visual/style/expression/StyleExpression$LiteralString;", "Lcom/amazon/maps/visual/style/expression/StyleExpression;", "value", "", "<init>", "(Ljava/lang/String;)V", "getValue", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class LiteralString extends StyleExpression {
        private final String value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LiteralString(String value) {
            super(null);
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
        }

        public static /* synthetic */ LiteralString copy$default(LiteralString literalString, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = literalString.value;
            }
            return literalString.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        public final LiteralString copy(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return new LiteralString(value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LiteralString) && Intrinsics.areEqual(this.value, ((LiteralString) other).value);
        }

        public final String getValue() {
            return this.value;
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("LiteralString(value=", this.value, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: StyleExpression.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0001\u0012\u000e\b\u0001\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0001HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J/\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00012\u000e\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/amazon/maps/visual/style/expression/StyleExpression$Match;", "Lcom/amazon/maps/visual/style/expression/StyleExpression;", HistoryManagerImpl.INPUT_KEY, "default", MagicStopsDaoConstants.TABLE_STOPS, "", "Lcom/amazon/maps/visual/style/expression/StyleExpressionStop;", "<init>", "(Lcom/amazon/maps/visual/style/expression/StyleExpression;Lcom/amazon/maps/visual/style/expression/StyleExpression;Ljava/util/List;)V", "getInput", "()Lcom/amazon/maps/visual/style/expression/StyleExpression;", "getDefault", "getStops", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Match extends StyleExpression {
        private final StyleExpression default;
        private final StyleExpression input;
        private final List<StyleExpressionStop> stops;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Match(StyleExpression input, StyleExpression styleExpression, @Size(min = 1) List<StyleExpressionStop> stops) {
            super(null);
            Intrinsics.checkNotNullParameter(input, "input");
            Intrinsics.checkNotNullParameter(stops, "stops");
            this.input = input;
            this.default = styleExpression;
            this.stops = stops;
        }

        public /* synthetic */ Match(StyleExpression styleExpression, StyleExpression styleExpression2, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(styleExpression, (i2 & 2) != 0 ? null : styleExpression2, list);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Match copy$default(Match match, StyleExpression styleExpression, StyleExpression styleExpression2, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                styleExpression = match.input;
            }
            if ((i2 & 2) != 0) {
                styleExpression2 = match.default;
            }
            if ((i2 & 4) != 0) {
                list = match.stops;
            }
            return match.copy(styleExpression, styleExpression2, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final StyleExpression getInput() {
            return this.input;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final StyleExpression getDefault() {
            return this.default;
        }

        public final List<StyleExpressionStop> component3() {
            return this.stops;
        }

        public final Match copy(StyleExpression input, StyleExpression styleExpression, @Size(min = 1) List<StyleExpressionStop> stops) {
            Intrinsics.checkNotNullParameter(input, "input");
            Intrinsics.checkNotNullParameter(stops, "stops");
            return new Match(input, styleExpression, stops);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Match)) {
                return false;
            }
            Match match = (Match) other;
            return Intrinsics.areEqual(this.input, match.input) && Intrinsics.areEqual(this.default, match.default) && Intrinsics.areEqual(this.stops, match.stops);
        }

        public final StyleExpression getDefault() {
            return this.default;
        }

        public final StyleExpression getInput() {
            return this.input;
        }

        public final List<StyleExpressionStop> getStops() {
            return this.stops;
        }

        public int hashCode() {
            int iHashCode = this.input.hashCode() * 31;
            StyleExpression styleExpression = this.default;
            return this.stops.hashCode() + ((iHashCode + (styleExpression == null ? 0 : styleExpression.hashCode())) * 31);
        }

        public String toString() {
            StyleExpression styleExpression = this.input;
            StyleExpression styleExpression2 = this.default;
            List<StyleExpressionStop> list = this.stops;
            StringBuilder sb = new StringBuilder("Match(input=");
            sb.append(styleExpression);
            sb.append(", default=");
            sb.append(styleExpression2);
            sb.append(", stops=");
            return D$$ExternalSyntheticOutline0.m(sb, list, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: StyleExpression.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\t\u001a\u00020\u0001HÆ\u0003J\t\u0010\n\u001a\u00020\u0001HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0001HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0003\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/amazon/maps/visual/style/expression/StyleExpression$Mod;", "Lcom/amazon/maps/visual/style/expression/StyleExpression;", "arg1", "arg2", "<init>", "(Lcom/amazon/maps/visual/style/expression/StyleExpression;Lcom/amazon/maps/visual/style/expression/StyleExpression;)V", "getArg1", "()Lcom/amazon/maps/visual/style/expression/StyleExpression;", "getArg2", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Mod extends StyleExpression {
        private final StyleExpression arg1;
        private final StyleExpression arg2;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Mod(StyleExpression arg1, StyleExpression arg2) {
            super(null);
            Intrinsics.checkNotNullParameter(arg1, "arg1");
            Intrinsics.checkNotNullParameter(arg2, "arg2");
            this.arg1 = arg1;
            this.arg2 = arg2;
        }

        public static /* synthetic */ Mod copy$default(Mod mod, StyleExpression styleExpression, StyleExpression styleExpression2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                styleExpression = mod.arg1;
            }
            if ((i2 & 2) != 0) {
                styleExpression2 = mod.arg2;
            }
            return mod.copy(styleExpression, styleExpression2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final StyleExpression getArg1() {
            return this.arg1;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final StyleExpression getArg2() {
            return this.arg2;
        }

        public final Mod copy(StyleExpression arg1, StyleExpression arg2) {
            Intrinsics.checkNotNullParameter(arg1, "arg1");
            Intrinsics.checkNotNullParameter(arg2, "arg2");
            return new Mod(arg1, arg2);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Mod)) {
                return false;
            }
            Mod mod = (Mod) other;
            return Intrinsics.areEqual(this.arg1, mod.arg1) && Intrinsics.areEqual(this.arg2, mod.arg2);
        }

        public final StyleExpression getArg1() {
            return this.arg1;
        }

        public final StyleExpression getArg2() {
            return this.arg2;
        }

        public int hashCode() {
            return this.arg2.hashCode() + (this.arg1.hashCode() * 31);
        }

        public String toString() {
            return "Mod(arg1=" + this.arg1 + ", arg2=" + this.arg2 + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: StyleExpression.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0014\u001a\u00020\u0001HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0011JH\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010 \u001a\u00020\u0004HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0013\u0010\u0011¨\u0006!"}, d2 = {"Lcom/amazon/maps/visual/style/expression/StyleExpression$NumberFormat;", "Lcom/amazon/maps/visual/style/expression/StyleExpression;", InquiryField.FloatField.TYPE2, "currency", "", "locale", "minFractionDigits", "", "maxFractionDigits", "<init>", "(Lcom/amazon/maps/visual/style/expression/StyleExpression;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getNumber", "()Lcom/amazon/maps/visual/style/expression/StyleExpression;", "getCurrency", "()Ljava/lang/String;", "getLocale", "getMinFractionDigits", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMaxFractionDigits", "component1", "component2", "component3", "component4", "component5", "copy", "(Lcom/amazon/maps/visual/style/expression/StyleExpression;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/amazon/maps/visual/style/expression/StyleExpression$NumberFormat;", "equals", "", "other", "", "hashCode", "toString", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class NumberFormat extends StyleExpression {
        private final String currency;
        private final String locale;
        private final Integer maxFractionDigits;
        private final Integer minFractionDigits;
        private final StyleExpression number;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NumberFormat(StyleExpression number, String str, String str2, Integer num, Integer num2) {
            super(null);
            Intrinsics.checkNotNullParameter(number, "number");
            this.number = number;
            this.currency = str;
            this.locale = str2;
            this.minFractionDigits = num;
            this.maxFractionDigits = num2;
        }

        public /* synthetic */ NumberFormat(StyleExpression styleExpression, String str, String str2, Integer num, Integer num2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(styleExpression, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? null : num, (i2 & 16) != 0 ? null : num2);
        }

        public static /* synthetic */ NumberFormat copy$default(NumberFormat numberFormat, StyleExpression styleExpression, String str, String str2, Integer num, Integer num2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                styleExpression = numberFormat.number;
            }
            if ((i2 & 2) != 0) {
                str = numberFormat.currency;
            }
            if ((i2 & 4) != 0) {
                str2 = numberFormat.locale;
            }
            if ((i2 & 8) != 0) {
                num = numberFormat.minFractionDigits;
            }
            if ((i2 & 16) != 0) {
                num2 = numberFormat.maxFractionDigits;
            }
            Integer num3 = num2;
            String str3 = str2;
            return numberFormat.copy(styleExpression, str, str3, num, num3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final StyleExpression getNumber() {
            return this.number;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getCurrency() {
            return this.currency;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getLocale() {
            return this.locale;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Integer getMinFractionDigits() {
            return this.minFractionDigits;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Integer getMaxFractionDigits() {
            return this.maxFractionDigits;
        }

        public final NumberFormat copy(StyleExpression number, String currency, String locale, Integer minFractionDigits, Integer maxFractionDigits) {
            Intrinsics.checkNotNullParameter(number, "number");
            return new NumberFormat(number, currency, locale, minFractionDigits, maxFractionDigits);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NumberFormat)) {
                return false;
            }
            NumberFormat numberFormat = (NumberFormat) other;
            return Intrinsics.areEqual(this.number, numberFormat.number) && Intrinsics.areEqual(this.currency, numberFormat.currency) && Intrinsics.areEqual(this.locale, numberFormat.locale) && Intrinsics.areEqual(this.minFractionDigits, numberFormat.minFractionDigits) && Intrinsics.areEqual(this.maxFractionDigits, numberFormat.maxFractionDigits);
        }

        public final String getCurrency() {
            return this.currency;
        }

        public final String getLocale() {
            return this.locale;
        }

        public final Integer getMaxFractionDigits() {
            return this.maxFractionDigits;
        }

        public final Integer getMinFractionDigits() {
            return this.minFractionDigits;
        }

        public final StyleExpression getNumber() {
            return this.number;
        }

        public int hashCode() {
            int iHashCode = this.number.hashCode() * 31;
            String str = this.currency;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.locale;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            Integer num = this.minFractionDigits;
            int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
            Integer num2 = this.maxFractionDigits;
            return iHashCode4 + (num2 != null ? num2.hashCode() : 0);
        }

        public String toString() {
            StyleExpression styleExpression = this.number;
            String str = this.currency;
            String str2 = this.locale;
            Integer num = this.minFractionDigits;
            Integer num2 = this.maxFractionDigits;
            StringBuilder sb = new StringBuilder("NumberFormat(number=");
            sb.append(styleExpression);
            sb.append(", currency=");
            sb.append(str);
            sb.append(", locale=");
            FtsTableInfo$$ExternalSyntheticOutline0.m(num, str2, ", minFractionDigits=", ", maxFractionDigits=", sb);
            return Transition$$ExternalSyntheticLambda2.m(sb, num2, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: StyleExpression.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\t\u001a\u00020\u0001HÆ\u0003J\t\u0010\n\u001a\u00020\u0001HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0001HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0003\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/amazon/maps/visual/style/expression/StyleExpression$Product;", "Lcom/amazon/maps/visual/style/expression/StyleExpression;", "arg1", "arg2", "<init>", "(Lcom/amazon/maps/visual/style/expression/StyleExpression;Lcom/amazon/maps/visual/style/expression/StyleExpression;)V", "getArg1", "()Lcom/amazon/maps/visual/style/expression/StyleExpression;", "getArg2", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Product extends StyleExpression {
        private final StyleExpression arg1;
        private final StyleExpression arg2;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Product(StyleExpression arg1, StyleExpression arg2) {
            super(null);
            Intrinsics.checkNotNullParameter(arg1, "arg1");
            Intrinsics.checkNotNullParameter(arg2, "arg2");
            this.arg1 = arg1;
            this.arg2 = arg2;
        }

        public static /* synthetic */ Product copy$default(Product product, StyleExpression styleExpression, StyleExpression styleExpression2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                styleExpression = product.arg1;
            }
            if ((i2 & 2) != 0) {
                styleExpression2 = product.arg2;
            }
            return product.copy(styleExpression, styleExpression2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final StyleExpression getArg1() {
            return this.arg1;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final StyleExpression getArg2() {
            return this.arg2;
        }

        public final Product copy(StyleExpression arg1, StyleExpression arg2) {
            Intrinsics.checkNotNullParameter(arg1, "arg1");
            Intrinsics.checkNotNullParameter(arg2, "arg2");
            return new Product(arg1, arg2);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Product)) {
                return false;
            }
            Product product = (Product) other;
            return Intrinsics.areEqual(this.arg1, product.arg1) && Intrinsics.areEqual(this.arg2, product.arg2);
        }

        public final StyleExpression getArg1() {
            return this.arg1;
        }

        public final StyleExpression getArg2() {
            return this.arg2;
        }

        public int hashCode() {
            return this.arg2.hashCode() + (this.arg1.hashCode() * 31);
        }

        public String toString() {
            return "Product(arg1=" + this.arg1 + ", arg2=" + this.arg2 + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: StyleExpression.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0001HÆ\u0003J\t\u0010\f\u001a\u00020\u0001HÆ\u0003J\t\u0010\r\u001a\u00020\u0001HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0001HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0003\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0017"}, d2 = {"Lcom/amazon/maps/visual/style/expression/StyleExpression$Rgb;", "Lcom/amazon/maps/visual/style/expression/StyleExpression;", "red", "green", "blue", "<init>", "(Lcom/amazon/maps/visual/style/expression/StyleExpression;Lcom/amazon/maps/visual/style/expression/StyleExpression;Lcom/amazon/maps/visual/style/expression/StyleExpression;)V", "getRed", "()Lcom/amazon/maps/visual/style/expression/StyleExpression;", "getGreen", "getBlue", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Rgb extends StyleExpression {
        private final StyleExpression blue;
        private final StyleExpression green;
        private final StyleExpression red;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Rgb(StyleExpression red, StyleExpression green, StyleExpression blue) {
            super(null);
            Intrinsics.checkNotNullParameter(red, "red");
            Intrinsics.checkNotNullParameter(green, "green");
            Intrinsics.checkNotNullParameter(blue, "blue");
            this.red = red;
            this.green = green;
            this.blue = blue;
        }

        public static /* synthetic */ Rgb copy$default(Rgb rgb, StyleExpression styleExpression, StyleExpression styleExpression2, StyleExpression styleExpression3, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                styleExpression = rgb.red;
            }
            if ((i2 & 2) != 0) {
                styleExpression2 = rgb.green;
            }
            if ((i2 & 4) != 0) {
                styleExpression3 = rgb.blue;
            }
            return rgb.copy(styleExpression, styleExpression2, styleExpression3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final StyleExpression getRed() {
            return this.red;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final StyleExpression getGreen() {
            return this.green;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final StyleExpression getBlue() {
            return this.blue;
        }

        public final Rgb copy(StyleExpression red, StyleExpression green, StyleExpression blue) {
            Intrinsics.checkNotNullParameter(red, "red");
            Intrinsics.checkNotNullParameter(green, "green");
            Intrinsics.checkNotNullParameter(blue, "blue");
            return new Rgb(red, green, blue);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Rgb)) {
                return false;
            }
            Rgb rgb = (Rgb) other;
            return Intrinsics.areEqual(this.red, rgb.red) && Intrinsics.areEqual(this.green, rgb.green) && Intrinsics.areEqual(this.blue, rgb.blue);
        }

        public final StyleExpression getBlue() {
            return this.blue;
        }

        public final StyleExpression getGreen() {
            return this.green;
        }

        public final StyleExpression getRed() {
            return this.red;
        }

        public int hashCode() {
            return this.blue.hashCode() + ((this.green.hashCode() + (this.red.hashCode() * 31)) * 31);
        }

        public String toString() {
            return "Rgb(red=" + this.red + ", green=" + this.green + ", blue=" + this.blue + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: StyleExpression.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\r\u001a\u00020\u0001HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0001HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0001HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0001HÆ\u0003J1\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u0001HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0003\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u001a"}, d2 = {"Lcom/amazon/maps/visual/style/expression/StyleExpression$Rgba;", "Lcom/amazon/maps/visual/style/expression/StyleExpression;", "red", "green", "blue", "alpha", "<init>", "(Lcom/amazon/maps/visual/style/expression/StyleExpression;Lcom/amazon/maps/visual/style/expression/StyleExpression;Lcom/amazon/maps/visual/style/expression/StyleExpression;Lcom/amazon/maps/visual/style/expression/StyleExpression;)V", "getRed", "()Lcom/amazon/maps/visual/style/expression/StyleExpression;", "getGreen", "getBlue", "getAlpha", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Rgba extends StyleExpression {
        private final StyleExpression alpha;
        private final StyleExpression blue;
        private final StyleExpression green;
        private final StyleExpression red;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Rgba(StyleExpression red, StyleExpression green, StyleExpression blue, StyleExpression alpha) {
            super(null);
            Intrinsics.checkNotNullParameter(red, "red");
            Intrinsics.checkNotNullParameter(green, "green");
            Intrinsics.checkNotNullParameter(blue, "blue");
            Intrinsics.checkNotNullParameter(alpha, "alpha");
            this.red = red;
            this.green = green;
            this.blue = blue;
            this.alpha = alpha;
        }

        public static /* synthetic */ Rgba copy$default(Rgba rgba, StyleExpression styleExpression, StyleExpression styleExpression2, StyleExpression styleExpression3, StyleExpression styleExpression4, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                styleExpression = rgba.red;
            }
            if ((i2 & 2) != 0) {
                styleExpression2 = rgba.green;
            }
            if ((i2 & 4) != 0) {
                styleExpression3 = rgba.blue;
            }
            if ((i2 & 8) != 0) {
                styleExpression4 = rgba.alpha;
            }
            return rgba.copy(styleExpression, styleExpression2, styleExpression3, styleExpression4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final StyleExpression getRed() {
            return this.red;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final StyleExpression getGreen() {
            return this.green;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final StyleExpression getBlue() {
            return this.blue;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final StyleExpression getAlpha() {
            return this.alpha;
        }

        public final Rgba copy(StyleExpression red, StyleExpression green, StyleExpression blue, StyleExpression alpha) {
            Intrinsics.checkNotNullParameter(red, "red");
            Intrinsics.checkNotNullParameter(green, "green");
            Intrinsics.checkNotNullParameter(blue, "blue");
            Intrinsics.checkNotNullParameter(alpha, "alpha");
            return new Rgba(red, green, blue, alpha);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Rgba)) {
                return false;
            }
            Rgba rgba = (Rgba) other;
            return Intrinsics.areEqual(this.red, rgba.red) && Intrinsics.areEqual(this.green, rgba.green) && Intrinsics.areEqual(this.blue, rgba.blue) && Intrinsics.areEqual(this.alpha, rgba.alpha);
        }

        public final StyleExpression getAlpha() {
            return this.alpha;
        }

        public final StyleExpression getBlue() {
            return this.blue;
        }

        public final StyleExpression getGreen() {
            return this.green;
        }

        public final StyleExpression getRed() {
            return this.red;
        }

        public int hashCode() {
            return this.alpha.hashCode() + ((this.blue.hashCode() + ((this.green.hashCode() + (this.red.hashCode() * 31)) * 31)) * 31);
        }

        public String toString() {
            return "Rgba(red=" + this.red + ", green=" + this.green + ", blue=" + this.blue + ", alpha=" + this.alpha + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: StyleExpression.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0001\u0012\u000e\b\u0001\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0001HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0001HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00012\u000e\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0003\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/amazon/maps/visual/style/expression/StyleExpression$Step;", "Lcom/amazon/maps/visual/style/expression/StyleExpression;", HistoryManagerImpl.INPUT_KEY, "defaultOutput", "steps", "", "Lcom/amazon/maps/visual/style/expression/StyleExpressionStop;", "<init>", "(Lcom/amazon/maps/visual/style/expression/StyleExpression;Lcom/amazon/maps/visual/style/expression/StyleExpression;Ljava/util/List;)V", "getInput", "()Lcom/amazon/maps/visual/style/expression/StyleExpression;", "getDefaultOutput", "getSteps", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Step extends StyleExpression {
        private final StyleExpression defaultOutput;
        private final StyleExpression input;
        private final List<StyleExpressionStop> steps;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Step(StyleExpression input, StyleExpression defaultOutput, @Size(min = 1) List<StyleExpressionStop> steps) {
            super(null);
            Intrinsics.checkNotNullParameter(input, "input");
            Intrinsics.checkNotNullParameter(defaultOutput, "defaultOutput");
            Intrinsics.checkNotNullParameter(steps, "steps");
            this.input = input;
            this.defaultOutput = defaultOutput;
            this.steps = steps;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Step copy$default(Step step, StyleExpression styleExpression, StyleExpression styleExpression2, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                styleExpression = step.input;
            }
            if ((i2 & 2) != 0) {
                styleExpression2 = step.defaultOutput;
            }
            if ((i2 & 4) != 0) {
                list = step.steps;
            }
            return step.copy(styleExpression, styleExpression2, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final StyleExpression getInput() {
            return this.input;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final StyleExpression getDefaultOutput() {
            return this.defaultOutput;
        }

        public final List<StyleExpressionStop> component3() {
            return this.steps;
        }

        public final Step copy(StyleExpression input, StyleExpression defaultOutput, @Size(min = 1) List<StyleExpressionStop> steps) {
            Intrinsics.checkNotNullParameter(input, "input");
            Intrinsics.checkNotNullParameter(defaultOutput, "defaultOutput");
            Intrinsics.checkNotNullParameter(steps, "steps");
            return new Step(input, defaultOutput, steps);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Step)) {
                return false;
            }
            Step step = (Step) other;
            return Intrinsics.areEqual(this.input, step.input) && Intrinsics.areEqual(this.defaultOutput, step.defaultOutput) && Intrinsics.areEqual(this.steps, step.steps);
        }

        public final StyleExpression getDefaultOutput() {
            return this.defaultOutput;
        }

        public final StyleExpression getInput() {
            return this.input;
        }

        public final List<StyleExpressionStop> getSteps() {
            return this.steps;
        }

        public int hashCode() {
            return this.steps.hashCode() + ((this.defaultOutput.hashCode() + (this.input.hashCode() * 31)) * 31);
        }

        public String toString() {
            StyleExpression styleExpression = this.input;
            StyleExpression styleExpression2 = this.defaultOutput;
            List<StyleExpressionStop> list = this.steps;
            StringBuilder sb = new StringBuilder("Step(input=");
            sb.append(styleExpression);
            sb.append(", defaultOutput=");
            sb.append(styleExpression2);
            sb.append(", steps=");
            return D$$ExternalSyntheticOutline0.m(sb, list, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: StyleExpression.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\t\u001a\u00020\u0001HÆ\u0003J\t\u0010\n\u001a\u00020\u0001HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0001HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0003\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/amazon/maps/visual/style/expression/StyleExpression$Subtract;", "Lcom/amazon/maps/visual/style/expression/StyleExpression;", "arg1", "arg2", "<init>", "(Lcom/amazon/maps/visual/style/expression/StyleExpression;Lcom/amazon/maps/visual/style/expression/StyleExpression;)V", "getArg1", "()Lcom/amazon/maps/visual/style/expression/StyleExpression;", "getArg2", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Subtract extends StyleExpression {
        private final StyleExpression arg1;
        private final StyleExpression arg2;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Subtract(StyleExpression arg1, StyleExpression arg2) {
            super(null);
            Intrinsics.checkNotNullParameter(arg1, "arg1");
            Intrinsics.checkNotNullParameter(arg2, "arg2");
            this.arg1 = arg1;
            this.arg2 = arg2;
        }

        public static /* synthetic */ Subtract copy$default(Subtract subtract, StyleExpression styleExpression, StyleExpression styleExpression2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                styleExpression = subtract.arg1;
            }
            if ((i2 & 2) != 0) {
                styleExpression2 = subtract.arg2;
            }
            return subtract.copy(styleExpression, styleExpression2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final StyleExpression getArg1() {
            return this.arg1;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final StyleExpression getArg2() {
            return this.arg2;
        }

        public final Subtract copy(StyleExpression arg1, StyleExpression arg2) {
            Intrinsics.checkNotNullParameter(arg1, "arg1");
            Intrinsics.checkNotNullParameter(arg2, "arg2");
            return new Subtract(arg1, arg2);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Subtract)) {
                return false;
            }
            Subtract subtract = (Subtract) other;
            return Intrinsics.areEqual(this.arg1, subtract.arg1) && Intrinsics.areEqual(this.arg2, subtract.arg2);
        }

        public final StyleExpression getArg1() {
            return this.arg1;
        }

        public final StyleExpression getArg2() {
            return this.arg2;
        }

        public int hashCode() {
            return this.arg2.hashCode() + (this.arg1.hashCode() * 31);
        }

        public String toString() {
            return "Subtract(arg1=" + this.arg1 + ", arg2=" + this.arg2 + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: StyleExpression.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\t\u001a\u00020\u0001HÆ\u0003J\t\u0010\n\u001a\u00020\u0001HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0001HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0003\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/amazon/maps/visual/style/expression/StyleExpression$Sum;", "Lcom/amazon/maps/visual/style/expression/StyleExpression;", "arg1", "arg2", "<init>", "(Lcom/amazon/maps/visual/style/expression/StyleExpression;Lcom/amazon/maps/visual/style/expression/StyleExpression;)V", "getArg1", "()Lcom/amazon/maps/visual/style/expression/StyleExpression;", "getArg2", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Sum extends StyleExpression {
        private final StyleExpression arg1;
        private final StyleExpression arg2;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Sum(StyleExpression arg1, StyleExpression arg2) {
            super(null);
            Intrinsics.checkNotNullParameter(arg1, "arg1");
            Intrinsics.checkNotNullParameter(arg2, "arg2");
            this.arg1 = arg1;
            this.arg2 = arg2;
        }

        public static /* synthetic */ Sum copy$default(Sum sum, StyleExpression styleExpression, StyleExpression styleExpression2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                styleExpression = sum.arg1;
            }
            if ((i2 & 2) != 0) {
                styleExpression2 = sum.arg2;
            }
            return sum.copy(styleExpression, styleExpression2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final StyleExpression getArg1() {
            return this.arg1;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final StyleExpression getArg2() {
            return this.arg2;
        }

        public final Sum copy(StyleExpression arg1, StyleExpression arg2) {
            Intrinsics.checkNotNullParameter(arg1, "arg1");
            Intrinsics.checkNotNullParameter(arg2, "arg2");
            return new Sum(arg1, arg2);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Sum)) {
                return false;
            }
            Sum sum = (Sum) other;
            return Intrinsics.areEqual(this.arg1, sum.arg1) && Intrinsics.areEqual(this.arg2, sum.arg2);
        }

        public final StyleExpression getArg1() {
            return this.arg1;
        }

        public final StyleExpression getArg2() {
            return this.arg2;
        }

        public int hashCode() {
            return this.arg2.hashCode() + (this.arg1.hashCode() * 31);
        }

        public String toString() {
            return "Sum(arg1=" + this.arg1 + ", arg2=" + this.arg2 + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: StyleExpression.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0001HÆ\u0003J#\u0010\r\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0001HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/amazon/maps/visual/style/expression/StyleExpression$SwitchCase;", "Lcom/amazon/maps/visual/style/expression/StyleExpression;", "conditions", "", "defaultOutput", "<init>", "(Ljava/util/List;Lcom/amazon/maps/visual/style/expression/StyleExpression;)V", "getConditions", "()Ljava/util/List;", "getDefaultOutput", "()Lcom/amazon/maps/visual/style/expression/StyleExpression;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SwitchCase extends StyleExpression {
        private final List<StyleExpression> conditions;
        private final StyleExpression defaultOutput;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public SwitchCase(List<? extends StyleExpression> conditions, StyleExpression defaultOutput) {
            super(null);
            Intrinsics.checkNotNullParameter(conditions, "conditions");
            Intrinsics.checkNotNullParameter(defaultOutput, "defaultOutput");
            this.conditions = conditions;
            this.defaultOutput = defaultOutput;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ SwitchCase copy$default(SwitchCase switchCase, List list, StyleExpression styleExpression, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = switchCase.conditions;
            }
            if ((i2 & 2) != 0) {
                styleExpression = switchCase.defaultOutput;
            }
            return switchCase.copy(list, styleExpression);
        }

        public final List<StyleExpression> component1() {
            return this.conditions;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final StyleExpression getDefaultOutput() {
            return this.defaultOutput;
        }

        public final SwitchCase copy(List<? extends StyleExpression> conditions, StyleExpression defaultOutput) {
            Intrinsics.checkNotNullParameter(conditions, "conditions");
            Intrinsics.checkNotNullParameter(defaultOutput, "defaultOutput");
            return new SwitchCase(conditions, defaultOutput);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SwitchCase)) {
                return false;
            }
            SwitchCase switchCase = (SwitchCase) other;
            return Intrinsics.areEqual(this.conditions, switchCase.conditions) && Intrinsics.areEqual(this.defaultOutput, switchCase.defaultOutput);
        }

        public final List<StyleExpression> getConditions() {
            return this.conditions;
        }

        public final StyleExpression getDefaultOutput() {
            return this.defaultOutput;
        }

        public int hashCode() {
            return this.defaultOutput.hashCode() + (this.conditions.hashCode() * 31);
        }

        public String toString() {
            return "SwitchCase(conditions=" + this.conditions + ", defaultOutput=" + this.defaultOutput + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: StyleExpression.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0001HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001HÆ\u0001J\u0014\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/amazon/maps/visual/style/expression/StyleExpression$ToBoolean;", "Lcom/amazon/maps/visual/style/expression/StyleExpression;", "expression", "<init>", "(Lcom/amazon/maps/visual/style/expression/StyleExpression;)V", "getExpression", "()Lcom/amazon/maps/visual/style/expression/StyleExpression;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ToBoolean extends StyleExpression {
        private final StyleExpression expression;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ToBoolean(StyleExpression expression) {
            super(null);
            Intrinsics.checkNotNullParameter(expression, "expression");
            this.expression = expression;
        }

        public static /* synthetic */ ToBoolean copy$default(ToBoolean toBoolean, StyleExpression styleExpression, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                styleExpression = toBoolean.expression;
            }
            return toBoolean.copy(styleExpression);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final StyleExpression getExpression() {
            return this.expression;
        }

        public final ToBoolean copy(StyleExpression expression) {
            Intrinsics.checkNotNullParameter(expression, "expression");
            return new ToBoolean(expression);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ToBoolean) && Intrinsics.areEqual(this.expression, ((ToBoolean) other).expression);
        }

        public final StyleExpression getExpression() {
            return this.expression;
        }

        public int hashCode() {
            return this.expression.hashCode();
        }

        public String toString() {
            return "ToBoolean(expression=" + this.expression + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: StyleExpression.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0001HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001HÆ\u0001J\u0014\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/amazon/maps/visual/style/expression/StyleExpression$ToColor;", "Lcom/amazon/maps/visual/style/expression/StyleExpression;", "expression", "<init>", "(Lcom/amazon/maps/visual/style/expression/StyleExpression;)V", "getExpression", "()Lcom/amazon/maps/visual/style/expression/StyleExpression;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ToColor extends StyleExpression {
        private final StyleExpression expression;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ToColor(StyleExpression expression) {
            super(null);
            Intrinsics.checkNotNullParameter(expression, "expression");
            this.expression = expression;
        }

        public static /* synthetic */ ToColor copy$default(ToColor toColor, StyleExpression styleExpression, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                styleExpression = toColor.expression;
            }
            return toColor.copy(styleExpression);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final StyleExpression getExpression() {
            return this.expression;
        }

        public final ToColor copy(StyleExpression expression) {
            Intrinsics.checkNotNullParameter(expression, "expression");
            return new ToColor(expression);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ToColor) && Intrinsics.areEqual(this.expression, ((ToColor) other).expression);
        }

        public final StyleExpression getExpression() {
            return this.expression;
        }

        public int hashCode() {
            return this.expression.hashCode();
        }

        public String toString() {
            return "ToColor(expression=" + this.expression + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: StyleExpression.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0001HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001HÆ\u0001J\u0014\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/amazon/maps/visual/style/expression/StyleExpression$ToNumber;", "Lcom/amazon/maps/visual/style/expression/StyleExpression;", "expression", "<init>", "(Lcom/amazon/maps/visual/style/expression/StyleExpression;)V", "getExpression", "()Lcom/amazon/maps/visual/style/expression/StyleExpression;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ToNumber extends StyleExpression {
        private final StyleExpression expression;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ToNumber(StyleExpression expression) {
            super(null);
            Intrinsics.checkNotNullParameter(expression, "expression");
            this.expression = expression;
        }

        public static /* synthetic */ ToNumber copy$default(ToNumber toNumber, StyleExpression styleExpression, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                styleExpression = toNumber.expression;
            }
            return toNumber.copy(styleExpression);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final StyleExpression getExpression() {
            return this.expression;
        }

        public final ToNumber copy(StyleExpression expression) {
            Intrinsics.checkNotNullParameter(expression, "expression");
            return new ToNumber(expression);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ToNumber) && Intrinsics.areEqual(this.expression, ((ToNumber) other).expression);
        }

        public final StyleExpression getExpression() {
            return this.expression;
        }

        public int hashCode() {
            return this.expression.hashCode();
        }

        public String toString() {
            return "ToNumber(expression=" + this.expression + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: StyleExpression.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0001HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001HÆ\u0001J\u0014\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/amazon/maps/visual/style/expression/StyleExpression$ToString;", "Lcom/amazon/maps/visual/style/expression/StyleExpression;", "expression", "<init>", "(Lcom/amazon/maps/visual/style/expression/StyleExpression;)V", "getExpression", "()Lcom/amazon/maps/visual/style/expression/StyleExpression;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ToString extends StyleExpression {
        private final StyleExpression expression;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ToString(StyleExpression expression) {
            super(null);
            Intrinsics.checkNotNullParameter(expression, "expression");
            this.expression = expression;
        }

        public static /* synthetic */ ToString copy$default(ToString toString, StyleExpression styleExpression, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                styleExpression = toString.expression;
            }
            return toString.copy(styleExpression);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final StyleExpression getExpression() {
            return this.expression;
        }

        public final ToString copy(StyleExpression expression) {
            Intrinsics.checkNotNullParameter(expression, "expression");
            return new ToString(expression);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ToString) && Intrinsics.areEqual(this.expression, ((ToString) other).expression);
        }

        public final StyleExpression getExpression() {
            return this.expression;
        }

        public int hashCode() {
            return this.expression.hashCode();
        }

        public String toString() {
            return "ToString(expression=" + this.expression + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: StyleExpression.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0001HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001HÆ\u0001J\u0014\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/amazon/maps/visual/style/expression/StyleExpression$Upcase;", "Lcom/amazon/maps/visual/style/expression/StyleExpression;", "expression", "<init>", "(Lcom/amazon/maps/visual/style/expression/StyleExpression;)V", "getExpression", "()Lcom/amazon/maps/visual/style/expression/StyleExpression;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Upcase extends StyleExpression {
        private final StyleExpression expression;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Upcase(StyleExpression expression) {
            super(null);
            Intrinsics.checkNotNullParameter(expression, "expression");
            this.expression = expression;
        }

        public static /* synthetic */ Upcase copy$default(Upcase upcase, StyleExpression styleExpression, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                styleExpression = upcase.expression;
            }
            return upcase.copy(styleExpression);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final StyleExpression getExpression() {
            return this.expression;
        }

        public final Upcase copy(StyleExpression expression) {
            Intrinsics.checkNotNullParameter(expression, "expression");
            return new Upcase(expression);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Upcase) && Intrinsics.areEqual(this.expression, ((Upcase) other).expression);
        }

        public final StyleExpression getExpression() {
            return this.expression;
        }

        public int hashCode() {
            return this.expression.hashCode();
        }

        public String toString() {
            return "Upcase(expression=" + this.expression + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: StyleExpression.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0001HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001HÆ\u0001J\u0014\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/amazon/maps/visual/style/expression/StyleExpression$Var;", "Lcom/amazon/maps/visual/style/expression/StyleExpression;", "expression", "<init>", "(Lcom/amazon/maps/visual/style/expression/StyleExpression;)V", "getExpression", "()Lcom/amazon/maps/visual/style/expression/StyleExpression;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Var extends StyleExpression {
        private final StyleExpression expression;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Var(StyleExpression expression) {
            super(null);
            Intrinsics.checkNotNullParameter(expression, "expression");
            this.expression = expression;
        }

        public static /* synthetic */ Var copy$default(Var var, StyleExpression styleExpression, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                styleExpression = var.expression;
            }
            return var.copy(styleExpression);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final StyleExpression getExpression() {
            return this.expression;
        }

        public final Var copy(StyleExpression expression) {
            Intrinsics.checkNotNullParameter(expression, "expression");
            return new Var(expression);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Var) && Intrinsics.areEqual(this.expression, ((Var) other).expression);
        }

        public final StyleExpression getExpression() {
            return this.expression;
        }

        public int hashCode() {
            return this.expression.hashCode();
        }

        public String toString() {
            return "Var(expression=" + this.expression + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: StyleExpression.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/maps/visual/style/expression/StyleExpression$Zoom;", "Lcom/amazon/maps/visual/style/expression/StyleExpression;", "<init>", "()V", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Zoom extends StyleExpression {
        public static final Zoom INSTANCE = new Zoom();

        private Zoom() {
            super(null);
        }
    }

    private StyleExpression() {
    }

    public /* synthetic */ StyleExpression(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
