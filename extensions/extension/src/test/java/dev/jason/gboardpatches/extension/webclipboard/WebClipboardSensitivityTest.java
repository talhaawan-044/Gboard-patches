package dev.jason.gboardpatches.extension.webclipboard;

import android.content.ClipData;
import android.content.ClipDescription;
import android.os.PersistableBundle;

import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.annotation.Config;

@RunWith(RobolectricTestRunner.class)
@Config(sdk = 33)
public final class WebClipboardSensitivityTest {
    @Test
    public void detectsBooleanSensitiveFlag() {
        ClipDescription description = new ClipDescription("secret", new String[]{"text/plain"});
        PersistableBundle extras = new PersistableBundle();
        extras.putBoolean(WebClipboardSensitivity.EXTRA_IS_SENSITIVE, true);
        description.setExtras(extras);
        ClipData clip = new ClipData(description, new ClipData.Item("hunter2"));

        Assert.assertTrue(WebClipboardSensitivity.isSensitive(clip));
    }

    @Test
    public void detectsIntegerSensitiveFlag() {
        ClipDescription description = new ClipDescription("secret", new String[]{"text/plain"});
        PersistableBundle extras = new PersistableBundle();
        extras.putInt(WebClipboardSensitivity.EXTRA_IS_SENSITIVE, 1);
        description.setExtras(extras);
        ClipData clip = new ClipData(description, new ClipData.Item("123456"));

        Assert.assertTrue(WebClipboardSensitivity.isSensitive(clip));
    }

    @Test
    public void ignoresNonSensitiveAndMissingExtras() {
        ClipData plain = ClipData.newPlainText("note", "hello world");
        Assert.assertFalse(WebClipboardSensitivity.isSensitive(plain));

        ClipDescription explicitFalse = new ClipDescription("note", new String[]{"text/plain"});
        PersistableBundle extras = new PersistableBundle();
        extras.putBoolean(WebClipboardSensitivity.EXTRA_IS_SENSITIVE, false);
        explicitFalse.setExtras(extras);
        ClipData clip = new ClipData(explicitFalse, new ClipData.Item("hello"));
        Assert.assertFalse(WebClipboardSensitivity.isSensitive(clip));

        Assert.assertFalse(WebClipboardSensitivity.isSensitive((ClipData) null));
        Assert.assertFalse(WebClipboardSensitivity.isSensitive((ClipDescription) null));
    }
}
