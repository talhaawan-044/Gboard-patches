package dev.jason.gboardpatches.extension.calculator;

import android.text.InputType;

import org.junit.Assert;
import org.junit.Test;

public final class GboardCalculatorRuntimePasswordTest {
    @Test
    public void detectsAllStandardPasswordInputTypes() {
        Assert.assertTrue(GboardCalculatorRuntime.isPasswordInputType(
                InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD));
        Assert.assertTrue(GboardCalculatorRuntime.isPasswordInputType(
                InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD));
        Assert.assertTrue(GboardCalculatorRuntime.isPasswordInputType(
                InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_WEB_PASSWORD));
        Assert.assertTrue(GboardCalculatorRuntime.isPasswordInputType(
                InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_VARIATION_PASSWORD));
    }

    @Test
    public void allowsNormalTextAndNumberFields() {
        Assert.assertFalse(GboardCalculatorRuntime.isPasswordInputType(InputType.TYPE_CLASS_TEXT));
        Assert.assertFalse(GboardCalculatorRuntime.isPasswordInputType(
                InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS));
        Assert.assertFalse(GboardCalculatorRuntime.isPasswordInputType(
                InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_URI));
        Assert.assertFalse(GboardCalculatorRuntime.isPasswordInputType(InputType.TYPE_CLASS_NUMBER));
        Assert.assertFalse(GboardCalculatorRuntime.isPasswordInputType(
                InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL));
        Assert.assertFalse(GboardCalculatorRuntime.isPasswordInputType(InputType.TYPE_NULL));
    }

    @Test
    public void nullEditorInfoIsNotTreatedAsPasswordField() {
        Assert.assertFalse(GboardCalculatorRuntime.isPasswordField(null));
    }
}
