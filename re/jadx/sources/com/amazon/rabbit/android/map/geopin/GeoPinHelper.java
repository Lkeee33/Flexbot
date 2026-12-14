package com.amazon.rabbit.android.map.geopin;

import com.amazon.rabbit.android.map.GeoPinBitmapDescriptor;
import com.amazon.rabbit.android.map.LabelOptions;
import com.amazon.rabbit.android.map.PinLabelOption;
import com.withpersona.sdk2.inquiry.network.dto.InquiryField;
import javax.inject.Inject;
import kotlin.Metadata;

/* JADX INFO: compiled from: GeoPinHelper.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003JF\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u0007J4\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u0007H\u0002J \u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0002J \u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0002J4\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u0007H\u0002J \u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0002J \u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0002J,\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u0007H\u0002J\u0018\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0002J\u0018\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0002J,\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u0007H\u0007J\u001e\u0010\u001b\u001a\u00020\u00182\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0007¨\u0006\u001d"}, d2 = {"Lcom/amazon/rabbit/android/map/geopin/GeoPinHelper;", "", "<init>", "()V", "getBitMapDescriptor", "Lcom/amazon/rabbit/android/map/GeoPinBitmapDescriptor;", "isCurrent", "", "isScheduled", "isSelected", "isScheduledHighlighted", "isReattemptable", "isRevampEnabled", "isMlsStop", "getSelectedBitmapDescriptor", "getSelectedRevampBitmapDescriptor", "getSelectedRevampMlsBitmapDescriptor", "getUnselectedBitmapDescriptor", "getUnselectedRevampBitmapDescriptor", "getUnselectedRevampMlsBitmapDescriptor", "getReattemptableBitmapDescriptor", "getRevampReattemptableBitmapDescriptor", "getRevampMlsReattemptableBitmapDescriptor", "createLabelOptions", "Lcom/amazon/rabbit/android/map/LabelOptions;", InquiryField.FloatField.TYPE2, "", "createEmptyLabelOptions", "Companion", "RabbitMappingComponentsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class GeoPinHelper {
    private static final int FIRST_NUMBER_IN_3_DIGIT = 100;

    @Inject
    public GeoPinHelper() {
    }

    public static /* synthetic */ LabelOptions createLabelOptions$default(GeoPinHelper geoPinHelper, int i2, boolean z2, boolean z3, boolean z4, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            z3 = false;
        }
        if ((i3 & 8) != 0) {
            z4 = false;
        }
        return geoPinHelper.createLabelOptions(i2, z2, z3, z4);
    }

    public static /* synthetic */ GeoPinBitmapDescriptor getBitMapDescriptor$default(GeoPinHelper geoPinHelper, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            z5 = false;
        }
        if ((i2 & 16) != 0) {
            z6 = false;
        }
        if ((i2 & 32) != 0) {
            z7 = false;
        }
        if ((i2 & 64) != 0) {
            z8 = false;
        }
        return geoPinHelper.getBitMapDescriptor(z2, z3, z4, z5, z6, z7, z8);
    }

    private final GeoPinBitmapDescriptor getReattemptableBitmapDescriptor(boolean isCurrent, boolean isSelected, boolean isRevampEnabled, boolean isMlsStop) {
        if (isRevampEnabled && isMlsStop) {
            return getRevampMlsReattemptableBitmapDescriptor(isCurrent, isSelected);
        }
        if (isRevampEnabled) {
            return getRevampReattemptableBitmapDescriptor(isCurrent, isSelected);
        }
        if (isCurrent && isSelected) {
            return GeoPinBitmapDescriptor.CURRENT_BITMAP_REATTEMPTABLE_SELECTED;
        }
        if (!isCurrent || isSelected) {
            return isSelected ? GeoPinBitmapDescriptor.COMPLETED_BITMAP_REATTEMPTABLE_SELECTED : GeoPinBitmapDescriptor.COMPLETED_BITMAP_REATTEMPTABLE_UNSELECTED;
        }
        return GeoPinBitmapDescriptor.CURRENT_BITMAP_REATTEMPTABLE_UNSELECTED;
    }

    public static /* synthetic */ GeoPinBitmapDescriptor getReattemptableBitmapDescriptor$default(GeoPinHelper geoPinHelper, boolean z2, boolean z3, boolean z4, boolean z5, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z4 = false;
        }
        if ((i2 & 8) != 0) {
            z5 = false;
        }
        return geoPinHelper.getReattemptableBitmapDescriptor(z2, z3, z4, z5);
    }

    private final GeoPinBitmapDescriptor getRevampMlsReattemptableBitmapDescriptor(boolean isCurrent, boolean isSelected) {
        if (isCurrent && isSelected) {
            return GeoPinBitmapDescriptor.CURRENT_BITMAP_REATTEMPTABLE_SELECTED_REVAMP_MLS;
        }
        if (!isCurrent || isSelected) {
            return isSelected ? GeoPinBitmapDescriptor.COMPLETED_BITMAP_REATTEMPTABLE_SELECTED_REVAMP_MLS : GeoPinBitmapDescriptor.COMPLETED_BITMAP_REATTEMPTABLE_UNSELECTED_REVAMP_MLS;
        }
        return GeoPinBitmapDescriptor.CURRENT_BITMAP_REATTEMPTABLE_UNSELECTED_REVAMP_MLS;
    }

    private final GeoPinBitmapDescriptor getRevampReattemptableBitmapDescriptor(boolean isCurrent, boolean isSelected) {
        if (isCurrent && isSelected) {
            return GeoPinBitmapDescriptor.CURRENT_BITMAP_REATTEMPTABLE_SELECTED_REVAMP;
        }
        if (!isCurrent || isSelected) {
            return isSelected ? GeoPinBitmapDescriptor.COMPLETED_BITMAP_REATTEMPTABLE_SELECTED_REVAMP : GeoPinBitmapDescriptor.COMPLETED_BITMAP_REATTEMPTABLE_UNSELECTED_REVAMP;
        }
        return GeoPinBitmapDescriptor.CURRENT_BITMAP_REATTEMPTABLE_UNSELECTED_REVAMP;
    }

    private final GeoPinBitmapDescriptor getSelectedBitmapDescriptor(boolean isCurrent, boolean isScheduled, boolean isScheduledHighlighted, boolean isRevampEnabled, boolean isMlsStop) {
        if (isRevampEnabled && isMlsStop) {
            return getSelectedRevampMlsBitmapDescriptor(isCurrent, isScheduled, isScheduledHighlighted);
        }
        if (isRevampEnabled) {
            return getSelectedRevampBitmapDescriptor(isCurrent, isScheduled, isScheduledHighlighted);
        }
        if (isScheduled && isCurrent && isScheduledHighlighted) {
            return GeoPinBitmapDescriptor.CURRENT_BITMAP_SCHEDULED_HIGHLIGHTED_SELECTED;
        }
        if (isScheduled && isCurrent) {
            return GeoPinBitmapDescriptor.CURRENT_BITMAP_SCHEDULED_SELECTED;
        }
        if (isScheduled && isScheduledHighlighted) {
            return GeoPinBitmapDescriptor.UPCOMING_BITMAP_SCHEDULED_HIGHLIGHTED_SELECTED;
        }
        if (isScheduled) {
            return GeoPinBitmapDescriptor.UPCOMING_BITMAP_SCHEDULED_SELECTED;
        }
        return isCurrent ? GeoPinBitmapDescriptor.CURRENT_BITMAP_SELECTED : GeoPinBitmapDescriptor.UPCOMING_BITMAP_SELECTED;
    }

    public static /* synthetic */ GeoPinBitmapDescriptor getSelectedBitmapDescriptor$default(GeoPinHelper geoPinHelper, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            z5 = false;
        }
        if ((i2 & 16) != 0) {
            z6 = false;
        }
        return geoPinHelper.getSelectedBitmapDescriptor(z2, z3, z4, z5, z6);
    }

    private final GeoPinBitmapDescriptor getSelectedRevampBitmapDescriptor(boolean isCurrent, boolean isScheduled, boolean isScheduledHighlighted) {
        if (isScheduled && isCurrent && isScheduledHighlighted) {
            return GeoPinBitmapDescriptor.CURRENT_BITMAP_SCHEDULED_HIGHLIGHTED_SELECTED_REVAMP;
        }
        if (isScheduled && isCurrent) {
            return GeoPinBitmapDescriptor.CURRENT_BITMAP_SCHEDULED_SELECTED_REVAMP;
        }
        if (isScheduled && isScheduledHighlighted) {
            return GeoPinBitmapDescriptor.UPCOMING_BITMAP_SCHEDULED_HIGHLIGHTED_SELECTED_REVAMP;
        }
        if (isScheduled) {
            return GeoPinBitmapDescriptor.UPCOMING_BITMAP_SCHEDULED_SELECTED_REVAMP;
        }
        return isCurrent ? GeoPinBitmapDescriptor.CURRENT_BITMAP_SELECTED_REVAMP : GeoPinBitmapDescriptor.UPCOMING_BITMAP_SELECTED_REVAMP;
    }

    private final GeoPinBitmapDescriptor getSelectedRevampMlsBitmapDescriptor(boolean isCurrent, boolean isScheduled, boolean isScheduledHighlighted) {
        if (isScheduled && isCurrent && isScheduledHighlighted) {
            return GeoPinBitmapDescriptor.CURRENT_BITMAP_SCHEDULED_HIGHLIGHTED_SELECTED_REVAMP_MLS;
        }
        if (isScheduled && isCurrent) {
            return GeoPinBitmapDescriptor.CURRENT_BITMAP_SCHEDULED_SELECTED_REVAMP_MLS;
        }
        if (isScheduled && isScheduledHighlighted) {
            return GeoPinBitmapDescriptor.UPCOMING_BITMAP_SCHEDULED_HIGHLIGHTED_SELECTED_REVAMP_MLS;
        }
        if (isScheduled) {
            return GeoPinBitmapDescriptor.UPCOMING_BITMAP_SCHEDULED_SELECTED_REVAMP_MLS;
        }
        return isCurrent ? GeoPinBitmapDescriptor.CURRENT_BITMAP_SELECTED_REVAMP_MLS : GeoPinBitmapDescriptor.UPCOMING_BITMAP_SELECTED_REVAMP_MLS;
    }

    private final GeoPinBitmapDescriptor getUnselectedBitmapDescriptor(boolean isCurrent, boolean isScheduled, boolean isScheduledHighlighted, boolean isRevampEnabled, boolean isMlsStop) {
        if (isRevampEnabled && isMlsStop) {
            return getUnselectedRevampMlsBitmapDescriptor(isCurrent, isScheduled, isScheduledHighlighted);
        }
        if (isRevampEnabled) {
            return getUnselectedRevampBitmapDescriptor(isCurrent, isScheduled, isScheduledHighlighted);
        }
        if (isScheduled && isCurrent && isScheduledHighlighted) {
            return GeoPinBitmapDescriptor.CURRENT_BITMAP_SCHEDULED_HIGHLIGHTED_UNSELECTED;
        }
        if (isScheduled && isCurrent) {
            return GeoPinBitmapDescriptor.CURRENT_BITMAP_SCHEDULED_UNSELECTED;
        }
        if (isScheduled && isScheduledHighlighted) {
            return GeoPinBitmapDescriptor.UPCOMING_BITMAP_SCHEDULED_HIGHLIGHTED_UNSELECTED;
        }
        if (isScheduled) {
            return GeoPinBitmapDescriptor.UPCOMING_BITMAP_SCHEDULED_UNSELECTED;
        }
        return isCurrent ? GeoPinBitmapDescriptor.CURRENT_BITMAP_UNSELECTED : GeoPinBitmapDescriptor.UPCOMING_BITMAP_UNSELECTED;
    }

    public static /* synthetic */ GeoPinBitmapDescriptor getUnselectedBitmapDescriptor$default(GeoPinHelper geoPinHelper, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            z5 = false;
        }
        if ((i2 & 16) != 0) {
            z6 = false;
        }
        return geoPinHelper.getUnselectedBitmapDescriptor(z2, z3, z4, z5, z6);
    }

    private final GeoPinBitmapDescriptor getUnselectedRevampBitmapDescriptor(boolean isCurrent, boolean isScheduled, boolean isScheduledHighlighted) {
        if (isScheduled && isCurrent && isScheduledHighlighted) {
            return GeoPinBitmapDescriptor.CURRENT_BITMAP_SCHEDULED_HIGHLIGHTED_UNSELECTED_REVAMP;
        }
        if (isScheduled && isCurrent) {
            return GeoPinBitmapDescriptor.CURRENT_BITMAP_SCHEDULED_UNSELECTED_REVAMP;
        }
        if (isScheduled && isScheduledHighlighted) {
            return GeoPinBitmapDescriptor.UPCOMING_BITMAP_SCHEDULED_HIGHLIGHTED_UNSELECTED_REVAMP;
        }
        if (isScheduled) {
            return GeoPinBitmapDescriptor.UPCOMING_BITMAP_SCHEDULED_UNSELECTED_REVAMP;
        }
        return isCurrent ? GeoPinBitmapDescriptor.CURRENT_BITMAP_UNSELECTED_REVAMP : GeoPinBitmapDescriptor.UPCOMING_BITMAP_UNSELECTED_REVAMP;
    }

    private final GeoPinBitmapDescriptor getUnselectedRevampMlsBitmapDescriptor(boolean isCurrent, boolean isScheduled, boolean isScheduledHighlighted) {
        if (isScheduled && isCurrent && isScheduledHighlighted) {
            return GeoPinBitmapDescriptor.CURRENT_BITMAP_SCHEDULED_HIGHLIGHTED_UNSELECTED_REVAMP_MLS;
        }
        if (isScheduled && isCurrent) {
            return GeoPinBitmapDescriptor.CURRENT_BITMAP_SCHEDULED_UNSELECTED_REVAMP_MLS;
        }
        if (isScheduled && isScheduledHighlighted) {
            return GeoPinBitmapDescriptor.UPCOMING_BITMAP_SCHEDULED_HIGHLIGHTED_UNSELECTED_REVAMP_MLS;
        }
        if (isScheduled) {
            return GeoPinBitmapDescriptor.UPCOMING_BITMAP_SCHEDULED_UNSELECTED_REVAMP_MLS;
        }
        return isCurrent ? GeoPinBitmapDescriptor.CURRENT_BITMAP_UNSELECTED_REVAMP_MLS : GeoPinBitmapDescriptor.UPCOMING_BITMAP_UNSELECTED_REVAMP_MLS;
    }

    public final LabelOptions createEmptyLabelOptions(boolean isSelected, boolean isRevampEnabled, boolean isMlsStop) {
        return LabelOptions.copy$default(createLabelOptions(0, isSelected, isRevampEnabled, isMlsStop), 0.0f, 0.0f, 0.0f, "", 7, null);
    }

    public final LabelOptions createLabelOptions(int i2, boolean z2) {
        return createLabelOptions$default(this, i2, z2, false, false, 12, null);
    }

    public final LabelOptions createLabelOptions(int i2, boolean z2, boolean z3) {
        return createLabelOptions$default(this, i2, z2, z3, false, 8, null);
    }

    public final LabelOptions createLabelOptions(int number, boolean isSelected, boolean isRevampEnabled, boolean isMlsStop) {
        float xOffset;
        float yOffset;
        float fontSize;
        if (isRevampEnabled && isMlsStop) {
            if (number < 100) {
                xOffset = (isSelected ? PinLabelOption.FOCUS_MLS : PinLabelOption.IDLE_MLS).getXOffset();
            } else {
                xOffset = (isSelected ? PinLabelOption.FOCUS_THREE_DIGIT_MLS : PinLabelOption.IDLE_THREE_DIGIT_MLS).getXOffset();
            }
            if (number < 100) {
                yOffset = (isSelected ? PinLabelOption.FOCUS_MLS : PinLabelOption.IDLE_MLS).getYOffset();
            } else {
                yOffset = (isSelected ? PinLabelOption.FOCUS_THREE_DIGIT_MLS : PinLabelOption.IDLE_THREE_DIGIT_MLS).getYOffset();
            }
            if (number < 100) {
                fontSize = (isSelected ? PinLabelOption.FOCUS_MLS : PinLabelOption.IDLE_MLS).getFontSize();
            } else {
                fontSize = (isSelected ? PinLabelOption.FOCUS_THREE_DIGIT_MLS : PinLabelOption.IDLE_THREE_DIGIT_MLS).getFontSize();
            }
        } else if (isRevampEnabled) {
            if (number < 100) {
                xOffset = (isSelected ? PinLabelOption.FOCUS_REVAMP : PinLabelOption.IDLE_REVAMP).getXOffset();
            } else {
                xOffset = isSelected ? PinLabelOption.FOCUS_THREE_DIGIT_REVAMP.getXOffset() : PinLabelOption.IDLE_THREE_DIGIT_REVAMP.getXOffset();
            }
            if (number < 100) {
                yOffset = (isSelected ? PinLabelOption.FOCUS_REVAMP : PinLabelOption.IDLE_REVAMP).getYOffset();
            } else {
                yOffset = isSelected ? PinLabelOption.FOCUS_THREE_DIGIT_REVAMP.getYOffset() : PinLabelOption.IDLE_THREE_DIGIT_REVAMP.getYOffset();
            }
            if (number < 100) {
                fontSize = isSelected ? PinLabelOption.FOCUS_REVAMP.getFontSize() : PinLabelOption.IDLE_REVAMP.getFontSize();
            } else {
                fontSize = isSelected ? PinLabelOption.FOCUS_THREE_DIGIT_REVAMP.getFontSize() : PinLabelOption.IDLE_THREE_DIGIT_REVAMP.getFontSize();
            }
        } else {
            xOffset = (isSelected ? PinLabelOption.FOCUS : PinLabelOption.IDLE).getXOffset();
            yOffset = (isSelected ? PinLabelOption.FOCUS : PinLabelOption.IDLE).getYOffset();
            if (number < 100) {
                fontSize = (isSelected ? PinLabelOption.FOCUS : PinLabelOption.IDLE).getFontSize();
            } else {
                fontSize = (isSelected ? PinLabelOption.FOCUS_THREE_DIGIT : PinLabelOption.IDLE_THREE_DIGIT).getFontSize();
            }
        }
        return new LabelOptions(xOffset, yOffset, fontSize, String.valueOf(number));
    }

    public final GeoPinBitmapDescriptor getBitMapDescriptor(boolean isCurrent, boolean isScheduled, boolean isSelected, boolean isScheduledHighlighted, boolean isReattemptable, boolean isRevampEnabled, boolean isMlsStop) {
        if (isReattemptable) {
            return getReattemptableBitmapDescriptor(isCurrent, isSelected, isRevampEnabled, isMlsStop);
        }
        return isSelected ? getSelectedBitmapDescriptor(isCurrent, isScheduled, isScheduledHighlighted, isRevampEnabled, isMlsStop) : getUnselectedBitmapDescriptor(isCurrent, isScheduled, isScheduledHighlighted, isRevampEnabled, isMlsStop);
    }
}
