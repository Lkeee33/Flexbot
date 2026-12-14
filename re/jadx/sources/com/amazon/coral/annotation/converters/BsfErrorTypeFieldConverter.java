package com.amazon.coral.annotation.converters;

import androidx.camera.core.impl.utils.Exif$$ExternalSyntheticOutline0;
import com.amazon.coral.annotation.BsfErrorType;
import com.amazon.coral.annotation.customtrait.IValueConverter;
import com.amazonaws.services.s3.model.InstructionFileId;

/* JADX INFO: loaded from: classes23.dex */
public class BsfErrorTypeFieldConverter implements IValueConverter<Enum, String> {
    @Override // com.amazon.coral.annotation.customtrait.IValueConverter
    public String convert(Enum r2) {
        return Exif$$ExternalSyntheticOutline0.m(BsfErrorType.class.getName(), InstructionFileId.DOT, r2.name());
    }
}
