package club.aetherium.api.util.impl.general;

import org.languagetool.JLanguageTool;
import org.languagetool.MultiThreadedJLanguageTool;
import org.languagetool.language.AmericanEnglish;

/**
 * @author refactoring
 * @date 13-11-2023
 * @project aether
 */
public class AutoCorrect {
    public static JLanguageTool checker = new MultiThreadedJLanguageTool(new AmericanEnglish());
}