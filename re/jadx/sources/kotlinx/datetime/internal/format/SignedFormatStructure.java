package kotlinx.datetime.internal.format;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.datetime.internal.format.formatter.FormatterStructure;
import kotlinx.datetime.internal.format.formatter.SignedFormatter;
import kotlinx.datetime.internal.format.parser.ParserKt;
import kotlinx.datetime.internal.format.parser.ParserStructure;
import kotlinx.datetime.internal.format.parser.SignParser;

/* JADX INFO: compiled from: FormatStructure.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class SignedFormatStructure<T> implements NonConcatenatedFormatStructure<T> {
    public final Set<FieldSign<T>> fieldSigns;
    public final BasicFormatStructure format;

    /* JADX INFO: renamed from: kotlinx.datetime.internal.format.SignedFormatStructure$formatter$1, reason: invalid class name */
    /* JADX INFO: compiled from: FormatStructure.kt */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<T, Boolean> {
        public final /* synthetic */ SignedFormatStructure<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(SignedFormatStructure<? super T> signedFormatStructure) {
            super(1, Intrinsics.Kotlin.class, "checkIfAllNegative", "formatter$checkIfAllNegative(Lkotlinx/datetime/internal/format/SignedFormatStructure;Ljava/lang/Object;)Z", 0);
            this.this$0 = signedFormatStructure;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(Object obj) {
            return Boolean.valueOf(SignedFormatStructure.formatter$checkIfAllNegative(this.this$0, obj));
        }
    }

    /* JADX INFO: renamed from: kotlinx.datetime.internal.format.SignedFormatStructure$parser$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FormatStructure.kt */
    public static final class C36671 extends Lambda implements Function2<T, Boolean, Unit> {
        public final /* synthetic */ SignedFormatStructure<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C36671(SignedFormatStructure<? super T> signedFormatStructure) {
            super(2);
            this.this$0 = signedFormatStructure;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // kotlin.jvm.functions.Function2
        public final Unit invoke(Object obj, Boolean bool) {
            boolean zBooleanValue = bool.booleanValue();
            for (FieldSign fieldSign : this.this$0.fieldSigns) {
                fieldSign.getIsNegative().trySetWithoutReassigning(obj, Boolean.valueOf(zBooleanValue != Intrinsics.areEqual(fieldSign.getIsNegative().property.get((Object) obj), Boolean.TRUE)));
            }
            return Unit.INSTANCE;
        }
    }

    public SignedFormatStructure(BasicFormatStructure format) {
        Intrinsics.checkNotNullParameter(format, "format");
        this.format = format;
        List listBasicFormats = FormatStructureKt.basicFormats(format);
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listBasicFormats.iterator();
        while (it.hasNext()) {
            FieldSign sign = ((FieldFormatDirective) it.next()).getField().getSign();
            if (sign != null) {
                arrayList.add(sign);
            }
        }
        Set<FieldSign<T>> set = CollectionsKt___CollectionsKt.toSet(arrayList);
        this.fieldSigns = set;
        if (set.isEmpty()) {
            throw new IllegalArgumentException("Signed format must contain at least one field with a sign");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public static final <T> boolean formatter$checkIfAllNegative(SignedFormatStructure<? super T> signedFormatStructure, T t2) {
        boolean z2 = false;
        for (FieldSign<? super T> fieldSign : signedFormatStructure.fieldSigns) {
            if (Intrinsics.areEqual(fieldSign.getIsNegative().property.get((Object) t2), Boolean.TRUE)) {
                z2 = true;
            } else if (!fieldSign.isZero(t2)) {
                return false;
            }
        }
        return z2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof SignedFormatStructure) {
            return Intrinsics.areEqual(this.format, ((SignedFormatStructure) obj).format);
        }
        return false;
    }

    @Override // kotlinx.datetime.internal.format.FormatStructure
    public final FormatterStructure<T> formatter() {
        return new SignedFormatter(this.format.directive.formatter(), new AnonymousClass1(this));
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + (this.format.directive.hashCode() * 31);
    }

    @Override // kotlinx.datetime.internal.format.FormatStructure
    public final ParserStructure<T> parser() {
        return ParserKt.concat(CollectionsKt__CollectionsKt.listOf((Object[]) new ParserStructure[]{new ParserStructure(CollectionsKt__CollectionsJVMKt.listOf(new SignParser(new C36671(this), "sign for " + this.fieldSigns)), CollectionsKt__CollectionsKt.emptyList()), this.format.directive.parser()}));
    }

    public final String toString() {
        return "SignedFormatStructure(" + this.format + ')';
    }
}
