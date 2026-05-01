package com.mycompany.cs_project;

public class DarkPatternDetector {

    public String analyze(String text) {

    text = text.toLowerCase().trim();

    int score = 0;
    int foundPatterns = 0;

    StringBuilder patterns = new StringBuilder();
    StringBuilder explanation = new StringBuilder();
    StringBuilder recommendation = new StringBuilder();

    // Hidden Consent
    if (text.contains("accept all") || text.contains("agree to all")) {
        score += 30;
        foundPatterns++;
        patterns.append("• Hidden Consent\n");
        explanation.append("• The interface pushes the user to accept all options.\n");
        recommendation.append("• Show equal reject option.\n");
    }

    // Urgency
    if (text.contains("hurry") || text.contains("limited time") || text.contains("only today")) {
        score += 20;
        foundPatterns++;
        patterns.append("• Urgency Pressure\n");
        explanation.append("• The interface uses urgency to rush decisions.\n");
        recommendation.append("• Remove urgency wording.\n");
    }

    // Forced Action
    if (text.contains("must") || text.contains("required")) {
        score += 25;
        foundPatterns++;
        patterns.append("• Forced Action\n");
        explanation.append("• User is forced to take action.\n");
        recommendation.append("• Allow optional actions.\n");
    }

    // Preselected
    if (text.contains("checked") || text.contains("preselected")) {
        score += 20;
        foundPatterns++;
        patterns.append("• Preselected Option\n");
        explanation.append("• Option selected by default.\n");
        recommendation.append("• Let user choose manually.\n");
    }

    // Misdirection
    if (text.contains("big") || text.contains("small reject")) {
        score += 25;
        foundPatterns++;
        patterns.append("• Misdirection\n");
        explanation.append("• Design favors one option.\n");
        recommendation.append("• Balance UI design.\n");
    }

    String level;
    if (score >= 50) level = "High";
    else if (score >= 20) level = "Medium";
    else level = "Low";

    if (foundPatterns == 0) {
        patterns.append("• No Dark Pattern Detected\n");
        explanation.append("• No suspicious behavior detected.\n");
        recommendation.append("• No change required.\n");
    }

    return "Detected Patterns:\n" + patterns + "\n"
            + "Number of Patterns: " + foundPatterns + "\n"
            + "Risk Score: " + score + "\n"
            + "Risk Level: " + level + "\n\n"
            + "Explanation:\n" + explanation + "\n"
            + "Recommendation:\n" + recommendation;
}
}
