import java.util.*;
import java.io.*;

public class Meme {

    // Fields for meme data
    private String template;
    private String topText;
    private String bottomText;
    int predictedScore;

    // History + Scanner
    private List<Meme> memeHistory = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    // Default constructor (for main object)
    public Meme() {}

    // Parameterized constructor
    public Meme(String template, String top, String bottom) {
        this.template = template;
        this.topText = top;
        this.bottomText = bottom;
        this.predictedScore = calculateScore();
    }

    // Score calculation logic
    private int calculateScore() {
        int score = 50;

        if (!topText.isEmpty()) score += 15;
        if (!bottomText.isEmpty()) score += 15;

        if (template.toLowerCase().contains("drake")) score += 20;
        if (template.toLowerCase().contains("distracted")) score += 10;

        return Math.min(score, 100);
    }

    // Display meme
    public String toString() {
        return "🎭 Template: " + template +
               "\n📝 " + topText +
               "\n📝 " + bottomText +
               "\n🔥 Score: " + predictedScore + "/100\n";
    }

    public void run() {
        System.out.println("""
            🔥🔥 MEME VIRALITY PREDICTOR 🔥🔥
            Predict if your meme will go VIRAL!
            """);

        while (true) {
            showMenu();
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1 -> createMeme();
                case 2 -> showHistory();
                case 3 -> analyzeTrends();
                case 4 -> loadSampleMemes();
                case 0 -> {
                    saveHistory();
                    System.out.println("👋 Thanks for memeing!");
                    return;
                }
                default -> System.out.println("❌ Invalid choice!");
            }
        }
    }

    private void showMenu() {
        System.out.println("""
            📋 MENU:
            1. ➕ Create & Analyze New Meme
            2. 📊 Show Meme History
            3. 📈 Analyze Trends
            4. 🎁 Load Sample Memes
            0. ❌ Exit & Save
            """);
    }

    private void createMeme() {
        System.out.print("📸 Template: ");
        String template = scanner.nextLine();

        System.out.print("📝 Top text: ");
        String top = scanner.nextLine();

        System.out.print("📝 Bottom text: ");
        String bottom = scanner.nextLine();

        Meme meme = new Meme(template, top, bottom);
        memeHistory.add(meme);

        System.out.println("\n" + meme);
    }

    private void showHistory() {
        if (memeHistory.isEmpty()) {
            System.out.println("📭 No memes created yet!");
            return;
        }

        System.out.println("\n📜 MEME HISTORY (" + memeHistory.size() + " memes):");
        for (int i = 0; i < memeHistory.size(); i++) {
            System.out.println((i + 1) + ". " + memeHistory.get(i));
        }
    }

    private void analyzeTrends() {
        if (memeHistory.isEmpty()) {
            System.out.println("📊 No data for analysis!");
            return;
        }

        int totalScore = memeHistory.stream()
                .mapToInt(m -> m.predictedScore)
                .sum();

        double avgScore = totalScore / (double) memeHistory.size();

        long viralCount = memeHistory.stream()
                .mapToInt(m -> m.predictedScore)
                .filter(s -> s >= 85)
                .count();

        System.out.printf("""
            📈 TRENDS ANALYSIS:
            Average Score: %.1f/100
            Viral Memes: %d/%d (%.1f%%)
            Success Rate: %s
            """,
            avgScore,
            viralCount,
            memeHistory.size(),
            (viralCount * 100.0 / memeHistory.size()),
            avgScore > 70 ? "🔥 You're a meme lord!" : "📈 Keep improving!"
        );
    }

    private void loadSampleMemes() {
        memeHistory.add(new Meme("Drake Hotline Bling",
                "When you see work on Monday",
                "When you see weekend plans"));

        memeHistory.add(new Meme("Distracted Boyfriend",
                "Me vs Sleep",
                "Choosing Netflix"));

        memeHistory.add(new Meme("This Is Fine",
                "",
                "Me trying to adult"));

        System.out.println("🎁 Loaded 3 sample memes!");
        showHistory();
    }

    private void saveHistory() {
        try (PrintWriter out = new PrintWriter("meme_history.txt")) {
            for (Meme meme : memeHistory) {
                out.println(meme.toString());
                out.println("---");
            }
            System.out.println("💾 History saved to meme_history.txt");
        } catch (Exception e) {
            System.out.println("💾 Save failed!");
        }
    }

    public static void main(String[] args) {
        new Meme().run();
    }
}