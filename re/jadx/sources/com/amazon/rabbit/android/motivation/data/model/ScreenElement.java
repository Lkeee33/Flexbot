package com.amazon.rabbit.android.motivation.data.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.platform.logging.LogExtensionsKt;
import com.amazon.rabbit.platform.logging.Logger;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.cms.CMSAttributeTableGenerator;

/* JADX INFO: compiled from: ScreenElement.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0011J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J'\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/android/motivation/data/model/ScreenElement;", "", CMSAttributeTableGenerator.CONTENT_TYPE, "", "elementType", "Lcom/amazon/rabbit/android/motivation/data/model/ElementType;", "element", "Lcom/amazon/rabbit/android/motivation/data/model/Element;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/motivation/data/model/ElementType;Lcom/amazon/rabbit/android/motivation/data/model/Element;)V", "getContentType", "()Ljava/lang/String;", "getElementType", "()Lcom/amazon/rabbit/android/motivation/data/model/ElementType;", "getElement", "()Lcom/amazon/rabbit/android/motivation/data/model/Element;", "getImageUrl", "", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitTransporterMotivation-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ScreenElement {
    private final String contentType;
    private final Element element;
    private final ElementType elementType;

    /* JADX INFO: compiled from: ScreenElement.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ElementType.values().length];
            try {
                iArr[ElementType.IMAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ElementType.GENERIC_CARD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ElementType.STREAK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ElementType.IMPROVEMENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ElementType.ACHIEVEMENT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ElementType.PROMOTION.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ElementType.TOAST.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public ScreenElement(String contentType, ElementType elementType, Element element) {
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(elementType, "elementType");
        Intrinsics.checkNotNullParameter(element, "element");
        this.contentType = contentType;
        this.elementType = elementType;
        this.element = element;
    }

    public static /* synthetic */ ScreenElement copy$default(ScreenElement screenElement, String str, ElementType elementType, Element element, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = screenElement.contentType;
        }
        if ((i2 & 2) != 0) {
            elementType = screenElement.elementType;
        }
        if ((i2 & 4) != 0) {
            element = screenElement.element;
        }
        return screenElement.copy(str, elementType, element);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getContentType() {
        return this.contentType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ElementType getElementType() {
        return this.elementType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Element getElement() {
        return this.element;
    }

    public final ScreenElement copy(String contentType, ElementType elementType, Element element) {
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(elementType, "elementType");
        Intrinsics.checkNotNullParameter(element, "element");
        return new ScreenElement(contentType, elementType, element);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScreenElement)) {
            return false;
        }
        ScreenElement screenElement = (ScreenElement) other;
        return Intrinsics.areEqual(this.contentType, screenElement.contentType) && this.elementType == screenElement.elementType && Intrinsics.areEqual(this.element, screenElement.element);
    }

    public final String getContentType() {
        return this.contentType;
    }

    public final Element getElement() {
        return this.element;
    }

    public final ElementType getElementType() {
        return this.elementType;
    }

    public final List<String> getImageUrl() {
        switch (WhenMappings.$EnumSwitchMapping$0[this.elementType.ordinal()]) {
            case 1:
                Element element = this.element;
                Intrinsics.checkNotNull(element, "null cannot be cast to non-null type com.amazon.rabbit.android.motivation.data.model.Element.Image");
                return CollectionsKt__CollectionsJVMKt.listOf(((Element.Image) this.element).getResourceUrl());
            case 2:
                Element element2 = this.element;
                Intrinsics.checkNotNull(element2, "null cannot be cast to non-null type com.amazon.rabbit.android.motivation.data.model.Element.GenericCard");
                return CollectionsKt__CollectionsJVMKt.listOf(((Element.GenericCard) this.element).getImageUrl());
            case 3:
                Element element3 = this.element;
                Intrinsics.checkNotNull(element3, "null cannot be cast to non-null type com.amazon.rabbit.android.motivation.data.model.Element.Streak");
                return CollectionsKt__CollectionsJVMKt.listOf(((Element.Streak) this.element).getImageUrl());
            case 4:
                Element element4 = this.element;
                Intrinsics.checkNotNull(element4, "null cannot be cast to non-null type com.amazon.rabbit.android.motivation.data.model.Element.Improvement");
                return CollectionsKt__CollectionsJVMKt.listOf(((Element.Improvement) this.element).getImageUrl());
            case 5:
                Element element5 = this.element;
                Intrinsics.checkNotNull(element5, "null cannot be cast to non-null type com.amazon.rabbit.android.motivation.data.model.Element.Achievement");
                return CollectionsKt__CollectionsJVMKt.listOf(((Element.Achievement) this.element).getImageUrl());
            case 6:
                Element element6 = this.element;
                Intrinsics.checkNotNull(element6, "null cannot be cast to non-null type com.amazon.rabbit.android.motivation.data.model.Element.Promotion");
                return CollectionsKt__CollectionsJVMKt.listOf(((Element.Promotion) this.element).getImageUrl());
            case 7:
                Element element7 = this.element;
                Intrinsics.checkNotNull(element7, "null cannot be cast to non-null type com.amazon.rabbit.android.motivation.data.model.Element.Toast");
                return CollectionsKt__CollectionsJVMKt.listOf(((Element.Toast) this.element).getImageUrl());
            default:
                Logger platformLogger = LogExtensionsKt.getPlatformLogger();
                Intrinsics.checkNotNullExpressionValue("ScreenElement", "getSimpleName(...)");
                platformLogger.d("ScreenElement", "No image url present for " + this.elementType, null);
                return CollectionsKt__CollectionsKt.emptyList();
        }
    }

    public int hashCode() {
        return this.element.hashCode() + ((this.elementType.hashCode() + (this.contentType.hashCode() * 31)) * 31);
    }

    public String toString() {
        return "ScreenElement(contentType=" + this.contentType + ", elementType=" + this.elementType + ", element=" + this.element + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
