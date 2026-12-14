package kotlinx.datetime.format;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.datetime.internal.format.AppendableFormatStructure;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: LocalTimeFormat.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class LocalTimeFormatKt {
    private static final Lazy ISO_TIME$delegate = LazyKt.lazy(new Function0<LocalTimeFormat>() { // from class: kotlinx.datetime.format.LocalTimeFormatKt$ISO_TIME$2

        /* JADX INFO: renamed from: kotlinx.datetime.format.LocalTimeFormatKt$ISO_TIME$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: LocalTimeFormat.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithTime;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
        public final class AnonymousClass1 extends Lambda implements Function1<DateTimeFormatBuilder.WithTime, Unit> {
            public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

            public AnonymousClass1() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Unit invoke(DateTimeFormatBuilder.WithTime withTime) {
                DateTimeFormatBuilder.WithTime build = withTime;
                Intrinsics.checkNotNullParameter(build, "$this$build");
                DateTimeFormatBuilder.WithTime.DefaultImpls.hour$default(build, null, 1, null);
                DateTimeFormatBuilderKt.m22954char(build, AbstractJsonLexerKt.COLON);
                DateTimeFormatBuilder.WithTime.DefaultImpls.minute$default(build, null, 1, null);
                DateTimeFormatBuilderKt.alternativeParsing(build, new Function1[]{new Function1<DateTimeFormatBuilder.WithTime, Unit>() { // from class: kotlinx.datetime.format.LocalTimeFormatKt.ISO_TIME.2.1.1
                    @Override // kotlin.jvm.functions.Function1
                    public final Unit invoke(DateTimeFormatBuilder.WithTime withTime2) {
                        DateTimeFormatBuilder.WithTime alternativeParsing = withTime2;
                        Intrinsics.checkNotNullParameter(alternativeParsing, "$this$alternativeParsing");
                        return Unit.INSTANCE;
                    }
                }}, new Function1<DateTimeFormatBuilder.WithTime, Unit>() { // from class: kotlinx.datetime.format.LocalTimeFormatKt.ISO_TIME.2.1.2
                    @Override // kotlin.jvm.functions.Function1
                    public final Unit invoke(DateTimeFormatBuilder.WithTime withTime2) {
                        DateTimeFormatBuilder.WithTime alternativeParsing = withTime2;
                        Intrinsics.checkNotNullParameter(alternativeParsing, "$this$alternativeParsing");
                        DateTimeFormatBuilderKt.m22954char(alternativeParsing, AbstractJsonLexerKt.COLON);
                        DateTimeFormatBuilder.WithTime.DefaultImpls.second$default(alternativeParsing, null, 1, null);
                        DateTimeFormatBuilderKt.optional$default(alternativeParsing, null, new Function1<DateTimeFormatBuilder.WithTime, Unit>() { // from class: kotlinx.datetime.format.LocalTimeFormatKt.ISO_TIME.2.1.2.1
                            @Override // kotlin.jvm.functions.Function1
                            public final Unit invoke(DateTimeFormatBuilder.WithTime withTime3) {
                                DateTimeFormatBuilder.WithTime optional = withTime3;
                                Intrinsics.checkNotNullParameter(optional, "$this$optional");
                                DateTimeFormatBuilderKt.m22954char(optional, '.');
                                optional.secondFraction(1, 9);
                                return Unit.INSTANCE;
                            }
                        }, 1, null);
                        return Unit.INSTANCE;
                    }
                });
                return Unit.INSTANCE;
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public final LocalTimeFormat invoke() {
            LocalTimeFormat.Companion companion = LocalTimeFormat.Companion;
            AnonymousClass1 block = AnonymousClass1.INSTANCE;
            companion.getClass();
            Intrinsics.checkNotNullParameter(block, "block");
            LocalTimeFormat.Builder builder = new LocalTimeFormat.Builder(new AppendableFormatStructure());
            block.invoke(builder);
            return new LocalTimeFormat(AbstractDateTimeFormatBuilder.DefaultImpls.build(builder));
        }
    });
    private static final IncompleteLocalTime emptyIncompleteLocalTime = new IncompleteLocalTime(0);

    public static final LocalTimeFormat getISO_TIME() {
        return (LocalTimeFormat) ISO_TIME$delegate.getValue();
    }
}
