package dev.jason.gboardpatches.extension.webclipboard;

import android.content.ClipData;
import android.content.ClipDescription;
import android.os.Build;
import android.os.PersistableBundle;

/** Helper for identifying clipboard entries marked sensitive by password managers or Android. */
final class WebClipboardSensitivity {
    static final String EXTRA_IS_SENSITIVE = "android.content.extra.IS_SENSITIVE";

    private WebClipboardSensitivity() {
    }

    static boolean isSensitive(ClipData clipData) {
        if (clipData == null) {
            return false;
        }
        try {
            return isSensitive(clipData.getDescription());
        } catch (Throwable ignored) {
            return false;
        }
    }

    static boolean isSensitive(ClipDescription description) {
        if (description == null) {
            return false;
        }
        try {
            PersistableBundle extras = description.getExtras();
            if (extras == null) {
                return false;
            }
            if (Build.VERSION.SDK_INT >= 33) {
                if (extras.getBoolean(ClipDescription.EXTRA_IS_SENSITIVE, false)) {
                    return true;
                }
            }
            return extras.getBoolean(EXTRA_IS_SENSITIVE, false)
                    || extras.getInt(EXTRA_IS_SENSITIVE, 0) != 0;
        } catch (Throwable ignored) {
            return false;
        }
    }
}
