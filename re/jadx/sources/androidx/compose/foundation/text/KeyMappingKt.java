package androidx.compose.foundation.text;

import android.view.KeyEvent;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent_androidKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: KeyMapping.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0017\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\"\u0014\u0010\u0006\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"commonKeyMapping", "Landroidx/compose/foundation/text/KeyMapping;", "systemShortcutModifiers", "Landroidx/compose/foundation/text/KeyModifiers;", "commonKeyMapping-VSD1kLU", "(I)Landroidx/compose/foundation/text/KeyMapping;", "defaultKeyMapping", "getDefaultKeyMapping", "()Landroidx/compose/foundation/text/KeyMapping;", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class KeyMappingKt {
    private static final KeyMapping defaultKeyMapping;

    static {
        final KeyMapping keyMappingM1891commonKeyMappingVSD1kLU = m1891commonKeyMappingVSD1kLU(KeyModifiers.INSTANCE.m1927getCtrlAuQ4EfA());
        defaultKeyMapping = new KeyMapping() { // from class: androidx.compose.foundation.text.KeyMappingKt$defaultKeyMapping$1$1
            /* JADX WARN: Code duplicated, block: B:16:0x004b  */
            @Override // androidx.compose.foundation.text.KeyMapping
            /* JADX INFO: renamed from: map-ZmokQxo */
            public KeyCommand mo1890mapZmokQxo(KeyEvent event) {
                KeyCommand keyCommand;
                int iM1935getModifiersZmokQxo = KeyModifiersKt.m1935getModifiersZmokQxo(event);
                long jM7780getKeyZmokQxo = KeyEvent_androidKt.m7780getKeyZmokQxo(event);
                Key.Companion companion = Key.INSTANCE;
                KeyCommand keyCommand2 = null;
                if (Key.m7460equalsimpl0(jM7780getKeyZmokQxo, companion.m7478getBackspaceEK5gGoQ())) {
                    KeyModifiers.Companion companion2 = KeyModifiers.INSTANCE;
                    if (KeyModifiers.m1897equalsimpl0(iM1935getModifiersZmokQxo, companion2.m1932getNoneAuQ4EfA()) || KeyModifiers.m1897equalsimpl0(iM1935getModifiersZmokQxo, companion2.m1933getShiftAuQ4EfA()) || KeyModifiers.m1897equalsimpl0(iM1935getModifiersZmokQxo, companion2.m1934getShiftMetaAuQ4EfA())) {
                        keyCommand = KeyCommand.DELETE_PREV_CHAR;
                    } else if (KeyModifiers.m1897equalsimpl0(iM1935getModifiersZmokQxo, companion2.m1927getCtrlAuQ4EfA()) || KeyModifiers.m1897equalsimpl0(iM1935getModifiersZmokQxo, companion2.m1930getCtrlShiftAuQ4EfA())) {
                        keyCommand = KeyCommand.DELETE_PREV_WORD;
                    } else {
                        keyCommand = null;
                    }
                } else if (Key.m7460equalsimpl0(jM7780getKeyZmokQxo, companion.m7547getEnterEK5gGoQ()) || Key.m7460equalsimpl0(jM7780getKeyZmokQxo, companion.m7644getNumPadEnterEK5gGoQ())) {
                    KeyModifiers.Companion companion3 = KeyModifiers.INSTANCE;
                    if (KeyModifiers.m1897equalsimpl0(iM1935getModifiersZmokQxo, companion3.m1932getNoneAuQ4EfA()) || KeyModifiers.m1897equalsimpl0(iM1935getModifiersZmokQxo, companion3.m1933getShiftAuQ4EfA()) || KeyModifiers.m1897equalsimpl0(iM1935getModifiersZmokQxo, companion3.m1927getCtrlAuQ4EfA()) || KeyModifiers.m1897equalsimpl0(iM1935getModifiersZmokQxo, companion3.m1930getCtrlShiftAuQ4EfA())) {
                        keyCommand = KeyCommand.NEW_LINE;
                    } else {
                        keyCommand = null;
                    }
                } else {
                    keyCommand = null;
                }
                if (keyCommand != null) {
                    return keyCommand;
                }
                int iM1935getModifiersZmokQxo2 = KeyModifiersKt.m1935getModifiersZmokQxo(event);
                KeyModifiers.Companion companion4 = KeyModifiers.INSTANCE;
                if (KeyModifiers.m1897equalsimpl0(iM1935getModifiersZmokQxo2, companion4.m1930getCtrlShiftAuQ4EfA())) {
                    long jM7780getKeyZmokQxo2 = KeyEvent_androidKt.m7780getKeyZmokQxo(event);
                    if (Key.m7460equalsimpl0(jM7780getKeyZmokQxo2, companion.m7537getDirectionLeftEK5gGoQ()) || Key.m7460equalsimpl0(jM7780getKeyZmokQxo2, companion.m7639getNumPadDirectionLeftEK5gGoQ())) {
                        keyCommand2 = KeyCommand.SELECT_LEFT_WORD;
                    } else if (Key.m7460equalsimpl0(jM7780getKeyZmokQxo2, companion.m7538getDirectionRightEK5gGoQ()) || Key.m7460equalsimpl0(jM7780getKeyZmokQxo2, companion.m7640getNumPadDirectionRightEK5gGoQ())) {
                        keyCommand2 = KeyCommand.SELECT_RIGHT_WORD;
                    } else if (Key.m7460equalsimpl0(jM7780getKeyZmokQxo2, companion.m7539getDirectionUpEK5gGoQ()) || Key.m7460equalsimpl0(jM7780getKeyZmokQxo2, companion.m7641getNumPadDirectionUpEK5gGoQ())) {
                        keyCommand2 = KeyCommand.SELECT_PREV_PARAGRAPH;
                    } else if (Key.m7460equalsimpl0(jM7780getKeyZmokQxo2, companion.m7534getDirectionDownEK5gGoQ()) || Key.m7460equalsimpl0(jM7780getKeyZmokQxo2, companion.m7638getNumPadDirectionDownEK5gGoQ())) {
                        keyCommand2 = KeyCommand.SELECT_NEXT_PARAGRAPH;
                    }
                } else if (KeyModifiers.m1897equalsimpl0(iM1935getModifiersZmokQxo2, companion4.m1927getCtrlAuQ4EfA())) {
                    long jM7780getKeyZmokQxo3 = KeyEvent_androidKt.m7780getKeyZmokQxo(event);
                    if (Key.m7460equalsimpl0(jM7780getKeyZmokQxo3, companion.m7537getDirectionLeftEK5gGoQ()) || Key.m7460equalsimpl0(jM7780getKeyZmokQxo3, companion.m7639getNumPadDirectionLeftEK5gGoQ())) {
                        keyCommand2 = KeyCommand.LEFT_WORD;
                    } else if (Key.m7460equalsimpl0(jM7780getKeyZmokQxo3, companion.m7538getDirectionRightEK5gGoQ()) || Key.m7460equalsimpl0(jM7780getKeyZmokQxo3, companion.m7640getNumPadDirectionRightEK5gGoQ())) {
                        keyCommand2 = KeyCommand.RIGHT_WORD;
                    } else if (Key.m7460equalsimpl0(jM7780getKeyZmokQxo3, companion.m7539getDirectionUpEK5gGoQ()) || Key.m7460equalsimpl0(jM7780getKeyZmokQxo3, companion.m7641getNumPadDirectionUpEK5gGoQ())) {
                        keyCommand2 = KeyCommand.PREV_PARAGRAPH;
                    } else if (Key.m7460equalsimpl0(jM7780getKeyZmokQxo3, companion.m7534getDirectionDownEK5gGoQ()) || Key.m7460equalsimpl0(jM7780getKeyZmokQxo3, companion.m7638getNumPadDirectionDownEK5gGoQ())) {
                        keyCommand2 = KeyCommand.NEXT_PARAGRAPH;
                    } else if (Key.m7460equalsimpl0(jM7780getKeyZmokQxo3, companion.m7572getHEK5gGoQ())) {
                        keyCommand2 = KeyCommand.DELETE_PREV_CHAR;
                    } else if (Key.m7460equalsimpl0(jM7780getKeyZmokQxo3, companion.m7532getDeleteEK5gGoQ())) {
                        keyCommand2 = KeyCommand.DELETE_NEXT_WORD;
                    } else if (Key.m7460equalsimpl0(jM7780getKeyZmokQxo3, companion.m7477getBackslashEK5gGoQ())) {
                        keyCommand2 = KeyCommand.DESELECT;
                    }
                } else if (KeyModifiers.m1897equalsimpl0(iM1935getModifiersZmokQxo2, companion4.m1933getShiftAuQ4EfA())) {
                    long jM7780getKeyZmokQxo4 = KeyEvent_androidKt.m7780getKeyZmokQxo(event);
                    if (Key.m7460equalsimpl0(jM7780getKeyZmokQxo4, companion.m7613getMoveHomeEK5gGoQ()) || Key.m7460equalsimpl0(jM7780getKeyZmokQxo4, companion.m7649getNumPadMoveHomeEK5gGoQ())) {
                        keyCommand2 = KeyCommand.SELECT_LINE_START;
                    } else if (Key.m7460equalsimpl0(jM7780getKeyZmokQxo4, companion.m7612getMoveEndEK5gGoQ()) || Key.m7460equalsimpl0(jM7780getKeyZmokQxo4, companion.m7648getNumPadMoveEndEK5gGoQ())) {
                        keyCommand2 = KeyCommand.SELECT_LINE_END;
                    }
                } else if (KeyModifiers.m1897equalsimpl0(iM1935getModifiersZmokQxo2, companion4.m1924getAltAuQ4EfA()) && Key.m7460equalsimpl0(KeyEvent_androidKt.m7780getKeyZmokQxo(event), companion.m7532getDeleteEK5gGoQ())) {
                    keyCommand2 = KeyCommand.DELETE_TO_LINE_END;
                }
                return keyCommand2 == null ? keyMappingM1891commonKeyMappingVSD1kLU.mo1890mapZmokQxo(event) : keyCommand2;
            }
        };
    }

    /* JADX INFO: renamed from: commonKeyMapping-VSD1kLU, reason: not valid java name */
    public static final KeyMapping m1891commonKeyMappingVSD1kLU(final int i2) {
        return new KeyMapping() { // from class: androidx.compose.foundation.text.KeyMappingKt$commonKeyMapping$1
            @Override // androidx.compose.foundation.text.KeyMapping
            /* JADX INFO: renamed from: map-ZmokQxo */
            public KeyCommand mo1890mapZmokQxo(KeyEvent event) {
                int iM1935getModifiersZmokQxo = KeyModifiersKt.m1935getModifiersZmokQxo(event);
                int i3 = i2;
                KeyModifiers.Companion companion = KeyModifiers.INSTANCE;
                if (KeyModifiers.m1897equalsimpl0(iM1935getModifiersZmokQxo, KeyModifiers.m1910plus1uj4btU(i3, companion.m1933getShiftAuQ4EfA()))) {
                    if (Key.m7460equalsimpl0(KeyEvent_androidKt.m7780getKeyZmokQxo(event), Key.INSTANCE.m7758getZEK5gGoQ())) {
                        return KeyCommand.REDO;
                    }
                    return null;
                }
                if (KeyModifiers.m1897equalsimpl0(iM1935getModifiersZmokQxo, i2)) {
                    long jM7780getKeyZmokQxo = KeyEvent_androidKt.m7780getKeyZmokQxo(event);
                    Key.Companion companion2 = Key.INSTANCE;
                    if (Key.m7460equalsimpl0(jM7780getKeyZmokQxo, companion2.m7515getCEK5gGoQ()) || Key.m7460equalsimpl0(jM7780getKeyZmokQxo, companion2.m7579getInsertEK5gGoQ()) || Key.m7460equalsimpl0(jM7780getKeyZmokQxo, companion2.m7646getNumPadInsertEK5gGoQ())) {
                        return KeyCommand.COPY;
                    }
                    if (Key.m7460equalsimpl0(jM7780getKeyZmokQxo, companion2.m7747getVEK5gGoQ())) {
                        return KeyCommand.PASTE;
                    }
                    if (Key.m7460equalsimpl0(jM7780getKeyZmokQxo, companion2.m7755getXEK5gGoQ())) {
                        return KeyCommand.CUT;
                    }
                    if (Key.m7460equalsimpl0(jM7780getKeyZmokQxo, companion2.m7465getAEK5gGoQ())) {
                        return KeyCommand.SELECT_ALL;
                    }
                    if (Key.m7460equalsimpl0(jM7780getKeyZmokQxo, companion2.m7756getYEK5gGoQ())) {
                        return KeyCommand.REDO;
                    }
                    if (Key.m7460equalsimpl0(jM7780getKeyZmokQxo, companion2.m7758getZEK5gGoQ())) {
                        return KeyCommand.UNDO;
                    }
                    return null;
                }
                if (KeyModifiers.m1897equalsimpl0(iM1935getModifiersZmokQxo, companion.m1933getShiftAuQ4EfA())) {
                    long jM7780getKeyZmokQxo2 = KeyEvent_androidKt.m7780getKeyZmokQxo(event);
                    Key.Companion companion3 = Key.INSTANCE;
                    if (Key.m7460equalsimpl0(jM7780getKeyZmokQxo2, companion3.m7537getDirectionLeftEK5gGoQ()) || Key.m7460equalsimpl0(jM7780getKeyZmokQxo2, companion3.m7639getNumPadDirectionLeftEK5gGoQ())) {
                        return KeyCommand.SELECT_LEFT_CHAR;
                    }
                    if (Key.m7460equalsimpl0(jM7780getKeyZmokQxo2, companion3.m7538getDirectionRightEK5gGoQ()) || Key.m7460equalsimpl0(jM7780getKeyZmokQxo2, companion3.m7640getNumPadDirectionRightEK5gGoQ())) {
                        return KeyCommand.SELECT_RIGHT_CHAR;
                    }
                    if (Key.m7460equalsimpl0(jM7780getKeyZmokQxo2, companion3.m7539getDirectionUpEK5gGoQ()) || Key.m7460equalsimpl0(jM7780getKeyZmokQxo2, companion3.m7641getNumPadDirectionUpEK5gGoQ())) {
                        return KeyCommand.SELECT_UP;
                    }
                    if (Key.m7460equalsimpl0(jM7780getKeyZmokQxo2, companion3.m7534getDirectionDownEK5gGoQ()) || Key.m7460equalsimpl0(jM7780getKeyZmokQxo2, companion3.m7638getNumPadDirectionDownEK5gGoQ())) {
                        return KeyCommand.SELECT_DOWN;
                    }
                    if (Key.m7460equalsimpl0(jM7780getKeyZmokQxo2, companion3.m7660getPageUpEK5gGoQ()) || Key.m7460equalsimpl0(jM7780getKeyZmokQxo2, companion3.m7652getNumPadPageUpEK5gGoQ())) {
                        return KeyCommand.SELECT_PAGE_UP;
                    }
                    if (Key.m7460equalsimpl0(jM7780getKeyZmokQxo2, companion3.m7659getPageDownEK5gGoQ()) || Key.m7460equalsimpl0(jM7780getKeyZmokQxo2, companion3.m7651getNumPadPageDownEK5gGoQ())) {
                        return KeyCommand.SELECT_PAGE_DOWN;
                    }
                    if (Key.m7460equalsimpl0(jM7780getKeyZmokQxo2, companion3.m7613getMoveHomeEK5gGoQ()) || Key.m7460equalsimpl0(jM7780getKeyZmokQxo2, companion3.m7649getNumPadMoveHomeEK5gGoQ())) {
                        return KeyCommand.SELECT_LINE_START;
                    }
                    if (Key.m7460equalsimpl0(jM7780getKeyZmokQxo2, companion3.m7612getMoveEndEK5gGoQ()) || Key.m7460equalsimpl0(jM7780getKeyZmokQxo2, companion3.m7648getNumPadMoveEndEK5gGoQ())) {
                        return KeyCommand.SELECT_LINE_END;
                    }
                    if (Key.m7460equalsimpl0(jM7780getKeyZmokQxo2, companion3.m7579getInsertEK5gGoQ()) || Key.m7460equalsimpl0(jM7780getKeyZmokQxo2, companion3.m7646getNumPadInsertEK5gGoQ())) {
                        return KeyCommand.PASTE;
                    }
                    return null;
                }
                if (!KeyModifiers.m1897equalsimpl0(iM1935getModifiersZmokQxo, companion.m1932getNoneAuQ4EfA())) {
                    return null;
                }
                long jM7780getKeyZmokQxo3 = KeyEvent_androidKt.m7780getKeyZmokQxo(event);
                Key.Companion companion4 = Key.INSTANCE;
                if (Key.m7460equalsimpl0(jM7780getKeyZmokQxo3, companion4.m7537getDirectionLeftEK5gGoQ()) || Key.m7460equalsimpl0(jM7780getKeyZmokQxo3, companion4.m7639getNumPadDirectionLeftEK5gGoQ())) {
                    return KeyCommand.LEFT_CHAR;
                }
                if (Key.m7460equalsimpl0(jM7780getKeyZmokQxo3, companion4.m7538getDirectionRightEK5gGoQ()) || Key.m7460equalsimpl0(jM7780getKeyZmokQxo3, companion4.m7640getNumPadDirectionRightEK5gGoQ())) {
                    return KeyCommand.RIGHT_CHAR;
                }
                if (Key.m7460equalsimpl0(jM7780getKeyZmokQxo3, companion4.m7539getDirectionUpEK5gGoQ()) || Key.m7460equalsimpl0(jM7780getKeyZmokQxo3, companion4.m7641getNumPadDirectionUpEK5gGoQ())) {
                    return KeyCommand.UP;
                }
                if (Key.m7460equalsimpl0(jM7780getKeyZmokQxo3, companion4.m7534getDirectionDownEK5gGoQ()) || Key.m7460equalsimpl0(jM7780getKeyZmokQxo3, companion4.m7638getNumPadDirectionDownEK5gGoQ())) {
                    return KeyCommand.DOWN;
                }
                if (Key.m7460equalsimpl0(jM7780getKeyZmokQxo3, companion4.m7533getDirectionCenterEK5gGoQ())) {
                    return KeyCommand.CENTER;
                }
                if (Key.m7460equalsimpl0(jM7780getKeyZmokQxo3, companion4.m7660getPageUpEK5gGoQ()) || Key.m7460equalsimpl0(jM7780getKeyZmokQxo3, companion4.m7652getNumPadPageUpEK5gGoQ())) {
                    return KeyCommand.PAGE_UP;
                }
                if (Key.m7460equalsimpl0(jM7780getKeyZmokQxo3, companion4.m7659getPageDownEK5gGoQ()) || Key.m7460equalsimpl0(jM7780getKeyZmokQxo3, companion4.m7651getNumPadPageDownEK5gGoQ())) {
                    return KeyCommand.PAGE_DOWN;
                }
                if (Key.m7460equalsimpl0(jM7780getKeyZmokQxo3, companion4.m7613getMoveHomeEK5gGoQ()) || Key.m7460equalsimpl0(jM7780getKeyZmokQxo3, companion4.m7649getNumPadMoveHomeEK5gGoQ())) {
                    return KeyCommand.LINE_START;
                }
                if (Key.m7460equalsimpl0(jM7780getKeyZmokQxo3, companion4.m7612getMoveEndEK5gGoQ()) || Key.m7460equalsimpl0(jM7780getKeyZmokQxo3, companion4.m7648getNumPadMoveEndEK5gGoQ())) {
                    return KeyCommand.LINE_END;
                }
                if (Key.m7460equalsimpl0(jM7780getKeyZmokQxo3, companion4.m7547getEnterEK5gGoQ()) || Key.m7460equalsimpl0(jM7780getKeyZmokQxo3, companion4.m7644getNumPadEnterEK5gGoQ())) {
                    return KeyCommand.NEW_LINE;
                }
                if (Key.m7460equalsimpl0(jM7780getKeyZmokQxo3, companion4.m7478getBackspaceEK5gGoQ())) {
                    return KeyCommand.DELETE_PREV_CHAR;
                }
                if (Key.m7460equalsimpl0(jM7780getKeyZmokQxo3, companion4.m7532getDeleteEK5gGoQ())) {
                    return KeyCommand.DELETE_NEXT_CHAR;
                }
                if (Key.m7460equalsimpl0(jM7780getKeyZmokQxo3, companion4.m7662getPasteEK5gGoQ())) {
                    return KeyCommand.PASTE;
                }
                if (Key.m7460equalsimpl0(jM7780getKeyZmokQxo3, companion4.m7530getCutEK5gGoQ())) {
                    return KeyCommand.CUT;
                }
                if (Key.m7460equalsimpl0(jM7780getKeyZmokQxo3, companion4.m7527getCopyEK5gGoQ())) {
                    return KeyCommand.COPY;
                }
                if (Key.m7460equalsimpl0(jM7780getKeyZmokQxo3, companion4.m7708getTabEK5gGoQ())) {
                    return KeyCommand.TAB;
                }
                return null;
            }
        };
    }

    public static final KeyMapping getDefaultKeyMapping() {
        return defaultKeyMapping;
    }
}
