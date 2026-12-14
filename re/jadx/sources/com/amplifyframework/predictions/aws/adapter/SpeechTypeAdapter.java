package com.amplifyframework.predictions.aws.adapter;

import aws.sdk.kotlin.services.comprehend.model.PartOfSpeechTagType;
import com.amplifyframework.predictions.models.SpeechType;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SpeechTypeAdapter.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/amplifyframework/predictions/aws/adapter/SpeechTypeAdapter;", "", "<init>", "()V", "fromComprehend", "Lcom/amplifyframework/predictions/models/SpeechType;", "tag", "", "aws-predictions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SpeechTypeAdapter {
    public static final SpeechTypeAdapter INSTANCE = new SpeechTypeAdapter();

    private SpeechTypeAdapter() {
    }

    @JvmStatic
    public static final SpeechType fromComprehend(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        PartOfSpeechTagType.INSTANCE.getClass();
        PartOfSpeechTagType partOfSpeechTagTypeFromValue = PartOfSpeechTagType.Companion.fromValue(tag);
        if (Intrinsics.areEqual(partOfSpeechTagTypeFromValue, PartOfSpeechTagType.Adj.INSTANCE)) {
            return SpeechType.ADJECTIVE;
        }
        if (Intrinsics.areEqual(partOfSpeechTagTypeFromValue, PartOfSpeechTagType.Adp.INSTANCE)) {
            return SpeechType.ADPOSITION;
        }
        if (Intrinsics.areEqual(partOfSpeechTagTypeFromValue, PartOfSpeechTagType.Adv.INSTANCE)) {
            return SpeechType.ADVERB;
        }
        if (Intrinsics.areEqual(partOfSpeechTagTypeFromValue, PartOfSpeechTagType.Aux.INSTANCE)) {
            return SpeechType.AUXILIARY;
        }
        if (Intrinsics.areEqual(partOfSpeechTagTypeFromValue, PartOfSpeechTagType.Cconj.INSTANCE)) {
            return SpeechType.COORDINATING_CONJUNCTION;
        }
        if (Intrinsics.areEqual(partOfSpeechTagTypeFromValue, PartOfSpeechTagType.Det.INSTANCE)) {
            return SpeechType.DETERMINER;
        }
        if (Intrinsics.areEqual(partOfSpeechTagTypeFromValue, PartOfSpeechTagType.Intj.INSTANCE)) {
            return SpeechType.INTERJECTION;
        }
        if (Intrinsics.areEqual(partOfSpeechTagTypeFromValue, PartOfSpeechTagType.Noun.INSTANCE)) {
            return SpeechType.NOUN;
        }
        if (Intrinsics.areEqual(partOfSpeechTagTypeFromValue, PartOfSpeechTagType.Num.INSTANCE)) {
            return SpeechType.NUMERAL;
        }
        if (Intrinsics.areEqual(partOfSpeechTagTypeFromValue, PartOfSpeechTagType.Part.INSTANCE)) {
            return SpeechType.PARTICLE;
        }
        if (Intrinsics.areEqual(partOfSpeechTagTypeFromValue, PartOfSpeechTagType.Pron.INSTANCE)) {
            return SpeechType.PRONOUN;
        }
        if (Intrinsics.areEqual(partOfSpeechTagTypeFromValue, PartOfSpeechTagType.Propn.INSTANCE)) {
            return SpeechType.PROPER_NOUN;
        }
        if (Intrinsics.areEqual(partOfSpeechTagTypeFromValue, PartOfSpeechTagType.Punct.INSTANCE)) {
            return SpeechType.PUNCTUATION;
        }
        if (Intrinsics.areEqual(partOfSpeechTagTypeFromValue, PartOfSpeechTagType.Sconj.INSTANCE)) {
            return SpeechType.SUBORDINATING_CONJUNCTION;
        }
        if (Intrinsics.areEqual(partOfSpeechTagTypeFromValue, PartOfSpeechTagType.Sym.INSTANCE)) {
            return SpeechType.SYMBOL;
        }
        return Intrinsics.areEqual(partOfSpeechTagTypeFromValue, PartOfSpeechTagType.Verb.INSTANCE) ? SpeechType.VERB : SpeechType.UNKNOWN;
    }
}
