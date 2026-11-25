package utils;

public class TextFormatter {

    public static String center(String text, int width) {
        // Remove ANSI color codes when calculating visible length
        String visibleText = text.replaceAll("\u001B\\[[;\\d]*m", "");

        int padding = Math.max(0, width - visibleText.length());
        int leftPadding = padding / 2;
        int rightPadding = padding - leftPadding;

        return " ".repeat(leftPadding) + text + " ".repeat(rightPadding);
    }
}
