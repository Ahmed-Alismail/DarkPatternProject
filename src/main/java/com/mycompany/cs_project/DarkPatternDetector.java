package com.mycompany.cs_project;

public class DarkPatternDetector {

    public String analyze(String text) {
        text = text.toLowerCase().trim();

        int score = 0;
        int foundPatterns = 0;

        StringBuilder patterns = new StringBuilder();
        StringBuilder explanation = new StringBuilder();
        StringBuilder recommendation = new StringBuilder();

        if (text.contains("accept all") || text.contains("agree to all")) {
            score += 30;
            foundPatterns++;
            patterns.append("• Hidden Consent\n");
            explanation.append("• The interface may push the user to accept all options while other choices are less visible.\n");
            recommendation.append("• Make reject and accept options equally visible.\n");
        }

        if (text.contains("hurry") || text.contains("limited time") || text.contains("only today")) {
            score += 20;
            foundPatterns++;
            patterns.append("• Urgency Pressure\n");
            explanation.append("• The interface uses urgency or scarcity to pressure the user into making a quick decision.\n");
            recommendation.append("• Remove pressure words such as limited time or only today.\n");
        }

        if (text.contains("continue to proceed") || text.contains("must continue") || text.contains("required to continue")) {
            score += 25;
            foundPatterns++;
            patterns.append("• Forced Action\n");
            explanation.append("• The interface may force the user to perform an action before continuing.\n");
            recommendation.append("• Allow the user to continue without unnecessary forced actions.\n");
        }

        if (text.contains("checked by default") || text.contains("preselected") || text.contains("auto checked")) {
            score += 20;
            foundPatterns++;
            patterns.append("• Preselected Option\n");
            explanation.append("• Some choices may be enabled automatically without clear consent.\n");
            recommendation.append("• Disable preselected options and let the user choose manually.\n");
        }

        if (text.contains("big accept button") || text.contains("small reject") || text.contains("highlighted accept")) {
            score += 25;
            foundPatterns++;
            patterns.append("• Misdirection\n");
            explanation.append("• The design may visually guide the user toward one choice and weaken the alternative.\n");
            recommendation.append("• Use balanced button size, color, and visibility for all choices.\n");
        }

        String level;
        if (score >= 50) {
            level = "High";
        } else if (score >= 20) {
            level = "Medium";
        } else {
            level = "Low";
        }

        if (foundPatterns == 0) {
            patterns.append("• No Dark Pattern Detected\n");
            explanation.append("• No suspicious behavior detected in the provided text.\n");
            recommendation.append("• No major change is required.\n");
        }

        return "==============================\n"
                + "   ANALYSIS RESULT\n"
                + "==============================\n\n"
                + "Detected Patterns:\n"
                + patterns + "\n"
                + "Number of Patterns: " + foundPatterns + "\n"
                + "Risk Score: " + score + "\n"
                + "Risk Level: " + level + "\n\n"
                + "Explanation:\n"
                + explanation + "\n"
                + "Recommendation:\n"
                + recommendation;
    }
}