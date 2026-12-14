package com.withpersona.sdk2.camera;

import android.graphics.Bitmap;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GovernmentIdFeed.kt */
/* JADX INFO: loaded from: classes19.dex */
public interface ParsedIdSideOrNone {

    /* JADX INFO: compiled from: GovernmentIdFeed.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/camera/ParsedIdSideOrNone$None;", "Lcom/withpersona/sdk2/camera/ParsedIdSideOrNone;", "camera_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class None implements ParsedIdSideOrNone {
        public final ImageLightCondition imageLightCondition;

        public None() {
            this(null);
        }

        public None(ImageLightCondition imageLightCondition) {
            this.imageLightCondition = imageLightCondition;
        }

        public static None copy$default(None none, ImageLightCondition imageLightCondition, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                imageLightCondition = none.imageLightCondition;
            }
            none.getClass();
            return new None(imageLightCondition);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof None) && Intrinsics.areEqual(this.imageLightCondition, ((None) obj).imageLightCondition);
        }

        @Override // com.withpersona.sdk2.camera.ParsedIdSideOrNone
        public final ImageLightCondition getImageLightCondition() {
            return this.imageLightCondition;
        }

        public final int hashCode() {
            ImageLightCondition imageLightCondition = this.imageLightCondition;
            if (imageLightCondition == null) {
                return 0;
            }
            return imageLightCondition.hashCode();
        }

        public final String toString() {
            return "None(imageLightCondition=" + this.imageLightCondition + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: GovernmentIdFeed.kt */
    public static final class ParsedIdSide implements ParsedIdSideOrNone {
        public final Bitmap bitmap;
        public final BarcodeInfo extractedBarcode;
        public final ExtractedTexts extractedTexts;
        public final ImageLightCondition imageLightCondition;
        public final ImageIdMetadata metadata;
        public final Side side;

        public ParsedIdSide(Side side, Bitmap bitmap, ImageIdMetadata imageIdMetadata, BarcodeInfo barcodeInfo, ExtractedTexts extractedTexts, ImageLightCondition imageLightCondition) {
            Intrinsics.checkNotNullParameter(side, "side");
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            this.side = side;
            this.bitmap = bitmap;
            this.metadata = imageIdMetadata;
            this.extractedBarcode = barcodeInfo;
            this.extractedTexts = extractedTexts;
            this.imageLightCondition = imageLightCondition;
        }

        public static ParsedIdSide copy$default(ParsedIdSide parsedIdSide, Side side, Bitmap bitmap, ImageIdMetadata imageIdMetadata, BarcodeInfo barcodeInfo, ExtractedTexts extractedTexts, ImageLightCondition imageLightCondition, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                side = parsedIdSide.side;
            }
            if ((i2 & 2) != 0) {
                bitmap = parsedIdSide.bitmap;
            }
            if ((i2 & 4) != 0) {
                imageIdMetadata = parsedIdSide.metadata;
            }
            if ((i2 & 8) != 0) {
                barcodeInfo = parsedIdSide.extractedBarcode;
            }
            if ((i2 & 16) != 0) {
                extractedTexts = parsedIdSide.extractedTexts;
            }
            if ((i2 & 32) != 0) {
                imageLightCondition = parsedIdSide.imageLightCondition;
            }
            ImageLightCondition imageLightCondition2 = imageLightCondition;
            parsedIdSide.getClass();
            Intrinsics.checkNotNullParameter(side, "side");
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            ExtractedTexts extractedTexts2 = extractedTexts;
            ImageIdMetadata imageIdMetadata2 = imageIdMetadata;
            return new ParsedIdSide(side, bitmap, imageIdMetadata2, barcodeInfo, extractedTexts2, imageLightCondition2);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ParsedIdSide)) {
                return false;
            }
            ParsedIdSide parsedIdSide = (ParsedIdSide) obj;
            return this.side == parsedIdSide.side && Intrinsics.areEqual(this.bitmap, parsedIdSide.bitmap) && Intrinsics.areEqual(this.metadata, parsedIdSide.metadata) && Intrinsics.areEqual(this.extractedBarcode, parsedIdSide.extractedBarcode) && Intrinsics.areEqual(this.extractedTexts, parsedIdSide.extractedTexts) && Intrinsics.areEqual(this.imageLightCondition, parsedIdSide.imageLightCondition);
        }

        @Override // com.withpersona.sdk2.camera.ParsedIdSideOrNone
        public final ImageLightCondition getImageLightCondition() {
            return this.imageLightCondition;
        }

        public final int hashCode() {
            int iHashCode = (this.bitmap.hashCode() + (this.side.hashCode() * 31)) * 31;
            ImageIdMetadata imageIdMetadata = this.metadata;
            int iHashCode2 = (iHashCode + (imageIdMetadata == null ? 0 : imageIdMetadata.textOnImage.hashCode())) * 31;
            BarcodeInfo barcodeInfo = this.extractedBarcode;
            int iHashCode3 = (iHashCode2 + (barcodeInfo == null ? 0 : barcodeInfo.hashCode())) * 31;
            ExtractedTexts extractedTexts = this.extractedTexts;
            int iHashCode4 = (iHashCode3 + (extractedTexts == null ? 0 : extractedTexts.hashCode())) * 31;
            ImageLightCondition imageLightCondition = this.imageLightCondition;
            return iHashCode4 + (imageLightCondition != null ? imageLightCondition.hashCode() : 0);
        }

        public final String toString() {
            return "ParsedIdSide(side=" + this.side + ", bitmap=" + this.bitmap + ", metadata=" + this.metadata + ", extractedBarcode=" + this.extractedBarcode + ", extractedTexts=" + this.extractedTexts + ", imageLightCondition=" + this.imageLightCondition + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: GovernmentIdFeed.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/withpersona/sdk2/camera/ParsedIdSideOrNone$Side;", "", "<init>", "(Ljava/lang/String;I)V", "Front", "Back", "camera_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Side {
        Front,
        Back;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Side> getEntries() {
            return $ENTRIES;
        }
    }

    ImageLightCondition getImageLightCondition();
}
