package com.withpersona.sdk2.inquiry.steps.ui.components;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;

/* JADX INFO: compiled from: InputMaskedTextComponent.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u0000 \u00042\u00020\u0001:\u0005\u0005\u0006\u0007\b\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\t\n\u000b\f¨\u0006\r"}, d2 = {"Lcom/withpersona/sdk2/inquiry/steps/ui/components/MaskChar;", "", "<init>", "()V", "Companion", "AnyNumber", "AnyLetter", "AnyNumberOrLetter", "Literal", "Lcom/withpersona/sdk2/inquiry/steps/ui/components/MaskChar$AnyLetter;", "Lcom/withpersona/sdk2/inquiry/steps/ui/components/MaskChar$AnyNumber;", "Lcom/withpersona/sdk2/inquiry/steps/ui/components/MaskChar$AnyNumberOrLetter;", "Lcom/withpersona/sdk2/inquiry/steps/ui/components/MaskChar$Literal;", "ui-step-renderer_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class MaskChar {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);

    /* JADX INFO: compiled from: InputMaskedTextComponent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/inquiry/steps/ui/components/MaskChar$AnyLetter;", "Lcom/withpersona/sdk2/inquiry/steps/ui/components/MaskChar;", "<init>", "()V", "ui-step-renderer_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class AnyLetter extends MaskChar {
        public static final AnyLetter INSTANCE = new AnyLetter();

        private AnyLetter() {
            super(0);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof AnyLetter);
        }

        public final int hashCode() {
            return 423652819;
        }

        public final String toString() {
            return "AnyLetter";
        }
    }

    /* JADX INFO: compiled from: InputMaskedTextComponent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/inquiry/steps/ui/components/MaskChar$AnyNumber;", "Lcom/withpersona/sdk2/inquiry/steps/ui/components/MaskChar;", "<init>", "()V", "ui-step-renderer_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class AnyNumber extends MaskChar {
        public static final AnyNumber INSTANCE = new AnyNumber();

        private AnyNumber() {
            super(0);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof AnyNumber);
        }

        public final int hashCode() {
            return 495461622;
        }

        public final String toString() {
            return "AnyNumber";
        }
    }

    /* JADX INFO: compiled from: InputMaskedTextComponent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/inquiry/steps/ui/components/MaskChar$AnyNumberOrLetter;", "Lcom/withpersona/sdk2/inquiry/steps/ui/components/MaskChar;", "<init>", "()V", "ui-step-renderer_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class AnyNumberOrLetter extends MaskChar {
        public static final AnyNumberOrLetter INSTANCE = new AnyNumberOrLetter();

        private AnyNumberOrLetter() {
            super(0);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof AnyNumberOrLetter);
        }

        public final int hashCode() {
            return 1398807295;
        }

        public final String toString() {
            return "AnyNumberOrLetter";
        }
    }

    /* JADX INFO: compiled from: InputMaskedTextComponent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/inquiry/steps/ui/components/MaskChar$Companion;", "", "<init>", "()V", "ui-step-renderer_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        public static MaskChar fromChar(char c2) {
            if (c2 == '#') {
                return AnyNumber.INSTANCE;
            }
            if (c2 != '*') {
                return c2 != '@' ? new Literal(c2) : AnyLetter.INSTANCE;
            }
            return AnyNumberOrLetter.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: InputMaskedTextComponent.kt */
    public static final class Literal extends MaskChar {

        /* JADX INFO: renamed from: char, reason: not valid java name */
        public final char f158char;

        public Literal(char c2) {
            super(0);
            this.f158char = c2;
        }

        public static Literal copy$default(Literal literal, char c2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                c2 = literal.f158char;
            }
            literal.getClass();
            return new Literal(c2);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Literal) && this.f158char == ((Literal) obj).f158char;
        }

        public final int hashCode() {
            return Character.hashCode(this.f158char);
        }

        public final String toString() {
            return G$$ExternalSyntheticOutline0.m("Literal(char=", this.f158char, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private MaskChar() {
    }

    public /* synthetic */ MaskChar(int i2) {
        this();
    }
}
