import java.util.*;
import java.util.concurrent.TimeUnit;

enum Difficulty {
    EASY(30, "Easy"),
    MEDIUM(20, "Medium"), 
    HARD(10, "Hard");
    
    private final int timeLimit;
    private final String displayName;
    
    Difficulty(int timeLimit, String displayName) {
        this.timeLimit = timeLimit;
        this.displayName = displayName;
    }
    
    public int getTimeLimit() { return timeLimit; }
    public String getDisplayName() { return displayName; }
}

class AICompanion {
    private static final String[] ENCOURAGEMENTS = {
        "🤖 You've got this! Trust your instincts!",
        "🧠 Think carefully, I believe in you!",
        "⭐ You're doing great so far!",
        "🎯 Focus and take your time!",
        "💪 Show this question who's boss!",
        "🚀 You're on fire! Keep it up!",
        "🌟 Your knowledge is impressive!",
        "🎊 Fantastic effort!"
    };
    
    private static final String[] CORRECT_RESPONSES = {
        "🤖✨ Brilliant! My circuits are impressed!",
        "🧠💫 Excellent reasoning! You nailed it!",
        "🎯🔥 Perfect! You're a quiz champion!",
        "⚡🏆 Outstanding! My AI analysis confirms: you're awesome!",
        "🌟💎 Superb! Your intelligence is sparkling!",
        "🚀🎉 Magnificent! You're crushing this quiz!"
    };
    
    private static final String[] WRONG_RESPONSES = {
        "🤖💙 No worries! Even AI makes mistakes while learning!",
        "🧠📚 That's okay! Knowledge grows with every attempt!",
        "💫🌱 Learning moment! You'll get the next one!",
        "🎯💪 Close one! Your thinking process is getting stronger!",
        "⭐🔄 Don't let this slow you down! Onward and upward!",
        "🌟🎈 It happens! You're still doing amazingly well!"
    };
    
    private static final String[] TIMEOUT_RESPONSES = {
        "🤖⏰ Time flew by! My processors would struggle too!",
        "🧠💨 Quick thinking is tough! You're doing great overall!",
        "⚡🎯 Speed rounds are challenging for everyone!",
        "🌟⏳ Even supercomputers need time to process complex data!",
        "🚀💭 Thinking time is valuable time! Don't worry!"
    };
    
    private Random random = new Random();
    
    public void greetPlayer(String playerName) {
        System.out.println("\n" + "╔" + "═".repeat(78) + "╗");
        System.out.println("║🤖 Hello " + playerName + "! I'm ARIA, your AI Quiz Companion!" + " ".repeat(78 - 45 - playerName.length()) + "║");
        System.out.println("║   I'll be here to encourage you and make this experience amazing! " + " ".repeat(9) + "║");
        System.out.println("╚" + "═".repeat(78) + "╝");
    }
    
    public void encourageBeforeQuestion(int questionNum, int totalQuestions) {
        if (questionNum == 1) {
            System.out.println("🤖💫 ARIA: Ready to showcase your knowledge? Let's begin this adventure!");
        } else if (questionNum == totalQuestions / 2) {
            System.out.println("🤖⚡ ARIA: Halfway there! You're maintaining excellent momentum!");
        } else if (questionNum == totalQuestions) {
            System.out.println("🤖🏁 ARIA: Final question! Finish strong - you've been incredible!");
        } else {
            System.out.println("🤖✨ ARIA: " + ENCOURAGEMENTS[random.nextInt(ENCOURAGEMENTS.length)]);
        }
    }
    
    public void respondToCorrect() {
        System.out.println("🤖 ARIA: " + CORRECT_RESPONSES[random.nextInt(CORRECT_RESPONSES.length)]);
    }
    
    public void respondToWrong() {
        System.out.println("🤖 ARIA: " + WRONG_RESPONSES[random.nextInt(WRONG_RESPONSES.length)]);
    }
    
    public void respondToTimeout() {
        System.out.println("🤖 ARIA: " + TIMEOUT_RESPONSES[random.nextInt(TIMEOUT_RESPONSES.length)]);
    }
    
    public void provideFinalAnalysis(QuizStats stats, String playerName) {
        double percentage = stats.getPercentage();
        
        System.out.println("\n" + "╔" + "═".repeat(78) + "╗");
        System.out.println("║🤖 ARIA'S FINAL ANALYSIS FOR " + playerName.toUpperCase() + " ".repeat(78 - 30 - playerName.length()) + "║");
        
        if (percentage >= 90) {
            System.out.println("║   🏆 PHENOMENAL! You've achieved quiz mastery! My AI is in awe!     " + " ".repeat(9) + "║");
        } else if (percentage >= 80) {
            System.out.println("║   🥇 EXCELLENT! Your knowledge database is truly impressive!        " + " ".repeat(9) + "║");
        } else if (percentage >= 70) {
            System.out.println("║   🥈 GREAT JOB! You've demonstrated solid understanding!            " + " ".repeat(9) + "║");
        } else if (percentage >= 60) {
            System.out.println("║   🥉 GOOD EFFORT! You're building a strong knowledge foundation!    " + " ".repeat(9) + "║");
        } else {
            System.out.println("║   📚 KEEP LEARNING! Every expert was once a beginner like you!      " + " ".repeat(9) + "║");
        }
        
        System.out.println("║   Your performance metrics have been analyzed and logged! 📊        " + " ".repeat(9) + "║");
        System.out.println("╚" + "═".repeat(78) + "╝");
    }
    
    public void sayGoodbye() {
        System.out.println("\n🤖💙 ARIA: Thank you for letting me be part of your quiz journey!");
        System.out.println("🤖🌟 ARIA: Remember, learning never stops - neither does my support!");
        System.out.println("🤖🚀 ARIA: Until next time, keep exploring and stay curious!");
    }
}

class Question {
    private String question;
    private String optionA, optionB, optionC, optionD;
    private char correctOption;
    private String explanation;
    private String category;
    private Difficulty difficulty;
    
    public Question(String question, String a, String b, String c, String d, 
                   char correctOption, String explanation, String category, Difficulty difficulty) {
        this.question = question;
        this.optionA = a;
        this.optionB = b;
        this.optionC = c;
        this.optionD = d;
        this.correctOption = Character.toUpperCase(correctOption);
        this.explanation = explanation;
        this.category = category;
        this.difficulty = difficulty;
    }
    
    public String getCorrectAnswer() {
        switch(correctOption) {
            case 'A': return optionA;
            case 'B': return optionB;
            case 'C': return optionC;
            case 'D': return optionD;
            default: return "";
        }
    }
    
    public QuestionResult ask(Scanner scanner, AICompanion ai) {
        System.out.println("\n" + "╔" + "═".repeat(78) + "╗");
        System.out.println("║ 📝 CATEGORY: " + category + " | DIFFICULTY: " + difficulty.getDisplayName() + 
                          " ".repeat(78 - 20 - category.length() - difficulty.getDisplayName().length()) + "║");
        System.out.println("║ ⏱️  TIME LIMIT: " + difficulty.getTimeLimit() + " seconds" + 
                          " ".repeat(78 - 17 - String.valueOf(difficulty.getTimeLimit()).length()) + "║");
        System.out.println("╚" + "═".repeat(78) + "╝");
        
        System.out.println("\n┌─ " + "─".repeat(74) + " ┐");
        System.out.println("│ " + formatQuestionText(question) + " │");
        System.out.println("├─ " + "─".repeat(74) + " ─┤");
        System.out.println("│ 🅰️  " + formatOptionText(optionA) + " │");
        System.out.println("│ 🅱️  " + formatOptionText(optionB) + " │");
        System.out.println("│ 🅲️  " + formatOptionText(optionC) + " │");
        System.out.println("│ 🅳️  " + formatOptionText(optionD) + " │");
        System.out.println("└─ " + "─".repeat(74) + " ─┘");
        
        System.out.print("\n🎯 Your answer (A/B/C/D): ");
        
        long startTime = System.currentTimeMillis();
        char answer = getTimedInput(scanner, difficulty.getTimeLimit());
        long endTime = System.currentTimeMillis();
        long responseTime = endTime - startTime;
        
        if (answer == '?') {
            System.out.println("\n⏰ Time's up!");
            ai.respondToTimeout();
            displayCorrectAnswer();
            return new QuestionResult(false, responseTime, true);
        }
        
        if (answer == correctOption) {
            System.out.println("\n✅ Correct!");
            ai.respondToCorrect();
            if (responseTime < 5000) {
                System.out.println("🚀 Lightning fast! (" + responseTime/1000.0 + "s) - ARIA is impressed by your speed!");
            } else if (responseTime < 10000) {
                System.out.println("⚡ Good speed! (" + responseTime/1000.0 + "s) - Perfect timing!");
            }
            return new QuestionResult(true, responseTime, false);
        } else {
            System.out.println("\n❌ Wrong!");
            ai.respondToWrong();
            displayCorrectAnswer();
            return new QuestionResult(false, responseTime, false);
        }
    }
    
    private String formatQuestionText(String text) {
        if (text.length() <= 72) {
            return text + " ".repeat(72 - text.length());
        }
        return text.substring(0, 69) + "...";
    }
    
    private String formatOptionText(String text) {
        if (text.length() <= 69) {
            return text + " ".repeat(69 - text.length());
        }
        return text.substring(0, 66) + "...";
    }
    
    private void displayCorrectAnswer() {
        System.out.println("\n┌─ ANSWER REVEAL " + "─".repeat(58) + " ─┐");
        System.out.println("│ 🎯 CORRECT: " + correctOption + ") " + getCorrectAnswer() + 
                          " ".repeat(Math.max(0, 61 - getCorrectAnswer().length())) + " │");
        System.out.println("│ 💡 EXPLANATION: " + formatExplanation(explanation) + " │");
        System.out.println("└─ " + "─".repeat(74) + " ─┘");
    }
    
    private String formatExplanation(String text) {
        if (text.length() <= 57) {
            return text + " ".repeat(57 - text.length());
        }
        return text.substring(0, 54) + "...";
    }
    
    private char getTimedInput(Scanner scanner, int timeLimit) {
        Timer timer = new Timer();
        final boolean[] timeUp = {false};
        
        timer.schedule(new TimerTask() {
            @Override
            public void run() {
                timeUp[0] = true;
                System.out.println("\n⏰ TIME'S UP!");
            }
        }, timeLimit * 1000);
        
        char answer = '?';
        while (!timeUp[0]) {
            if (scanner.hasNext()) {
                String input = scanner.next();
                if (!input.isEmpty()) {
                    answer = Character.toUpperCase(input.charAt(0));
                    if (answer >= 'A' && answer <= 'D') {
                        timer.cancel();
                        return answer;
                    } else {
                        System.out.print("🤖 ARIA: Please enter A, B, C, or D: ");
                    }
                }
            }
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        
        timer.cancel();
        return '?';
    }
    
    public String getCategory() { return category; }
    public Difficulty getDifficulty() { return difficulty; }
}

class QuestionResult {
    private boolean correct;
    private long responseTime;
    private boolean timedOut;
    
    public QuestionResult(boolean correct, long responseTime, boolean timedOut) {
        this.correct = correct;
        this.responseTime = responseTime;
        this.timedOut = timedOut;
    }
    
    public boolean isCorrect() { return correct; }
    public long getResponseTime() { return responseTime; }
    public boolean isTimedOut() { return timedOut; }
}

class QuizStats {
    private int totalQuestions;
    private int correctAnswers;
    private int timeouts;
    private long totalTime;
    private Map<String, Integer> categoryStats;
    private Map<Difficulty, Integer> difficultyStats;
    
    public QuizStats() {
        this.categoryStats = new HashMap<>();
        this.difficultyStats = new HashMap<>();
    }
    
    public void addResult(Question question, QuestionResult result) {
        totalQuestions++;
        totalTime += result.getResponseTime();
        
        if (result.isCorrect()) {
            correctAnswers++;
        }
        
        if (result.isTimedOut()) {
            timeouts++;
        }
        
        // Category stats
        categoryStats.merge(question.getCategory(), result.isCorrect() ? 1 : 0, Integer::sum);
        
        // Difficulty stats
        difficultyStats.merge(question.getDifficulty(), result.isCorrect() ? 1 : 0, Integer::sum);
    }
    
    public double getPercentage() {
        return (double) correctAnswers / totalQuestions * 100;
    }
    
    public void displayStats(String playerName) {
        System.out.println("\n" + "╔" + "═".repeat(78) + "╗");
        System.out.println("║" + " ".repeat(20) + "📊 FINAL RESULTS FOR " + playerName.toUpperCase() + 
                          " ".repeat(78 - 42 - playerName.length()) + "║");
        System.out.println("╠" + "═".repeat(78) + "╣");
        
        double percentage = getPercentage();
        System.out.println("║ 🎯 Score: " + correctAnswers + "/" + totalQuestions + " (" + String.format("%.1f", percentage) + "%)" +
                          " ".repeat(78 - 11 - String.valueOf(correctAnswers).length() - String.valueOf(totalQuestions).length() - 
                          String.format("%.1f", percentage).length()) + "║");
        System.out.println("║ ⏱️  Average Time: " + String.format("%.1f", totalTime / (double) totalQuestions / 1000) + " seconds" +
                          " ".repeat(78 - 18 - String.format("%.1f", totalTime / (double) totalQuestions / 1000).length()) + "║");
        System.out.println("║ ⏰ Timeouts: " + timeouts + 
                          " ".repeat(78 - 13 - String.valueOf(timeouts).length()) + "║");
        
        // Performance rating
        String rating = getPerformanceRating(percentage);
        System.out.println("║ 🏆 Performance: " + rating + " ".repeat(78 - 17 - rating.length()) + "║");
        
        System.out.println("╠" + "═".repeat(78) + "╣");
        
        // Category breakdown
        System.out.println("║ 📚 CATEGORY BREAKDOWN:" + " ".repeat(54) + "║");
        categoryStats.forEach((category, correct) -> {
            String line = "║    " + category + ": " + correct + " correct";
            System.out.println(line + " ".repeat(78 - line.length()) + "║");
        });
        
        System.out.println("║" + " ".repeat(78) + "║");
        
        // Difficulty breakdown
        System.out.println("║ 🎚️  DIFFICULTY BREAKDOWN:" + " ".repeat(51) + "║");
        difficultyStats.forEach((difficulty, correct) -> {
            String line = "║    " + difficulty.getDisplayName() + ": " + correct + " correct";
            System.out.println(line + " ".repeat(78 - line.length()) + "║");
        });
        
        System.out.println("╚" + "═".repeat(78) + "╝");
    }
    
    private String getPerformanceRating(double percentage) {
        if (percentage >= 90) return "🏆 EXCELLENT - Quiz Master!";
        if (percentage >= 80) return "🥇 VERY GOOD - Well done!";
        if (percentage >= 70) return "🥈 GOOD - Nice work!";
        if (percentage >= 60) return "🥉 FAIR - Keep practicing!";
        if (percentage >= 50) return "📖 NEEDS IMPROVEMENT - Study more!";
        return "📚 POOR - Time to hit the books!";
    }
}

public class AdvancedQuizGame {
    private static final Scanner scanner = new Scanner(System.in);
    private static final List<Question> questionBank = new ArrayList<>();
    private static final AICompanion ai = new AICompanion();
    
    static {
        initializeQuestions();
    }
    
    private static void initializeQuestions() {
        // Geography - Easy
        questionBank.add(new Question("What is the capital of France?", "Berlin", "London", "Paris", "Madrid", 'C',
            "Paris is the capital and largest city of France, known for the Eiffel Tower and Louvre Museum.", "Geography", Difficulty.EASY));
        
        // Science - Medium
        questionBank.add(new Question("Which planet is known as the Red Planet?", "Earth", "Mars", "Venus", "Jupiter", 'B',
            "Mars appears red due to iron oxide (rust) on its surface, giving it the nickname 'Red Planet'.", "Science", Difficulty.MEDIUM));
        
        // Literature - Medium
        questionBank.add(new Question("Who wrote 'Romeo and Juliet'?", "Chaucer", "Milton", "Shakespeare", "Shelley", 'C',
            "William Shakespeare wrote this famous tragedy around 1595, one of his most popular plays.", "Literature", Difficulty.MEDIUM));
        
        // Technology - Easy
        questionBank.add(new Question("Which language runs in a web browser?", "Java", "Python", "C", "JavaScript", 'D',
            "JavaScript is the primary programming language that runs natively in web browsers.", "Technology", Difficulty.EASY));
        
        // Technology - Medium
        questionBank.add(new Question("What does HTTP stand for?", "Hyper Text Transfer Protocol", "High Transfer Text Protocol", "Hyperlink Text Transfer Protocol", "None", 'A',
            "HTTP is the foundation of data communication on the World Wide Web.", "Technology", Difficulty.MEDIUM));
        
        // Computer Science - Medium
        questionBank.add(new Question("Which data structure uses FIFO?", "Stack", "Queue", "Tree", "Graph", 'B',
            "Queue follows First In, First Out (FIFO) principle, like a line of people waiting.", "Computer Science", Difficulty.MEDIUM));
        
        // Science - Easy
        questionBank.add(new Question("Which element has the chemical symbol 'O'?", "Oxygen", "Gold", "Osmium", "Iron", 'A',
            "Oxygen is essential for life and makes up about 21% of Earth's atmosphere.", "Science", Difficulty.EASY));
        
        // Mathematics - Easy
        questionBank.add(new Question("What is the square root of 144?", "10", "11", "12", "14", 'C',
            "12 × 12 = 144, so the square root of 144 is 12.", "Mathematics", Difficulty.EASY));
        
        // History - Medium
        questionBank.add(new Question("What year did World War II end?", "1942", "1945", "1947", "1939", 'B',
            "World War II ended in 1945 with the surrender of Japan in September.", "History", Difficulty.MEDIUM));
        
        // Technology - Easy
        questionBank.add(new Question("Which company created the iPhone?", "Samsung", "Google", "Apple", "Microsoft", 'C',
            "Apple Inc. released the first iPhone in 2007, revolutionizing smartphones.", "Technology", Difficulty.EASY));
        
        // Food - Easy
        questionBank.add(new Question("What is the main ingredient in guacamole?", "Cucumber", "Potato", "Avocado", "Tomato", 'C',
            "Guacamole is primarily made from mashed avocados, originating from Mexico.", "Food", Difficulty.EASY));
        
        // Technology - Hard
        questionBank.add(new Question("Which programming language is primarily used for Android development?", "Swift", "Java/Kotlin", "Ruby", "C#", 'B',
            "Java was the original language for Android, now Kotlin is also officially supported by Google.", "Technology", Difficulty.HARD));
        
        // Add more challenging questions
        questionBank.add(new Question("What is the time complexity of binary search?", "O(n)", "O(log n)", "O(n²)", "O(1)", 'B',
            "Binary search divides the search space in half with each comparison, resulting in O(log n) complexity.", "Computer Science", Difficulty.HARD));
        
        questionBank.add(new Question("Which design pattern ensures only one instance of a class?", "Factory", "Singleton", "Observer", "Strategy", 'B',
            "Singleton pattern restricts instantiation of a class to one single instance.", "Computer Science", Difficulty.HARD));
        
        questionBank.add(new Question("What is the most abundant gas in Earth's atmosphere?", "Oxygen", "Nitrogen", "Carbon Dioxide", "Hydrogen", 'B',
            "Nitrogen makes up about 78% of Earth's atmosphere, more than oxygen (21%).", "Science", Difficulty.MEDIUM));
    }
    
    public static void main(String[] args) {
        displayWelcome();
        
        String playerName = getPlayerName();
        ai.greetPlayer(playerName);
        
        Difficulty selectedDifficulty = selectDifficulty();
        int numQuestions = selectNumberOfQuestions();
        
        List<Question> selectedQuestions = selectQuestions(selectedDifficulty, numQuestions);
        
        QuizStats stats = new QuizStats();
        
        System.out.println("\n🎮 Starting quiz for " + playerName + "!");
        System.out.println("🎯 Difficulty: " + selectedDifficulty.getDisplayName());
        System.out.println("📝 Questions: " + selectedQuestions.size());
        
        countdown();
        
        for (int i = 0; i < selectedQuestions.size(); i++) {
            Question question = selectedQuestions.get(i);
            System.out.println("\n📍 Question " + (i + 1) + " of " + selectedQuestions.size());
            
            ai.encourageBeforeQuestion(i + 1, selectedQuestions.size());
            
            QuestionResult result = question.ask(scanner, ai);
            stats.addResult(question, result);
            
            if (i < selectedQuestions.size() - 1) {
                System.out.println("\n🤖 ARIA: Press Enter to continue to the next question...");
                scanner.nextLine();
            }
        }
        
        ai.provideFinalAnalysis(stats, playerName);
        stats.displayStats(playerName);
        
        ai.sayGoodbye();
        
        System.out.println("\n🎉 Thank you for playing the Advanced Quiz Game!");
        System.out.print("🔄 Would you like to play again? (y/n): ");
        
        if (scanner.next().toLowerCase().charAt(0) == 'y') {
            main(args);
        }
        
        scanner.close();
    }
    
    private static void displayWelcome() {
        System.out.println("╔" + "═".repeat(78) + "╗");
        System.out.println("║" + " ".repeat(15) + "🎮✨ ADVANCED AI-POWERED QUIZ GAME ✨🎮" + " ".repeat(15) + "║");
        System.out.println("║" + " ".repeat(10) + "🤖 Featuring ARIA - Your Intelligent Quiz Companion 🧠" + " ".repeat(10) + "║");
        System.out.println("║" + " ".repeat(18) + "Test your knowledge across categories!" + " ".repeat(18) + "║");
        System.out.println("╚" + "═".repeat(78) + "╝");
    }
    
    private static String getPlayerName() {
        System.out.print("\n👤 Enter your name: ");
        return scanner.nextLine();
    }
    
    private static Difficulty selectDifficulty() {
        System.out.println("\n╔" + "═".repeat(78) + "╗");
        System.out.println("║ 🎚️  SELECT DIFFICULTY LEVEL" + " ".repeat(48) + "║");
        System.out.println("╠" + "═".repeat(78) + "╣");
        System.out.println("║ 1. 🟢 Easy (30s per question) - Perfect for beginners!" + " ".repeat(18) + "║");
        System.out.println("║ 2. 🟡 Medium (20s per question) - Good challenge!" + " ".repeat(23) + "║");
        System.out.println("║ 3. 🔴 Hard (10s per question) - For quiz masters!" + " ".repeat(22) + "║");
        System.out.println("╚" + "═".repeat(78) + "╝");
        System.out.print("🎯 Your choice (1-3): ");
        
        int choice = scanner.nextInt();
        scanner.nextLine();
        
        switch (choice) {
            case 1: 
                System.out.println("🤖 ARIA: Excellent choice! Easy mode is perfect for building confidence!");
                return Difficulty.EASY;
            case 2: 
                System.out.println("🤖 ARIA: Great selection! Medium difficulty will test your knowledge nicely!");
                return Difficulty.MEDIUM;
            case 3: 
                System.out.println("🤖 ARIA: Wow! Hard mode - I admire your confidence! Let's see what you've got!");
                return Difficulty.HARD;
            default: 
                System.out.println("🤖 ARIA: I'll set you up with Medium difficulty - a perfect balance!");
                return Difficulty.MEDIUM;
        }
    }
    
    private static int selectNumberOfQuestions() {
        System.out.print("\n📝 How many questions would you like? (1-" + questionBank.size() + "): ");
        int num = scanner.nextInt();
        scanner.nextLine();
        
        int finalNum = Math.max(1, Math.min(num, questionBank.size()));
        System.out.println("🤖 ARIA: Perfect! " + finalNum + " questions coming right up!");
        
        return finalNum;
    }
    
    private static List<Question> selectQuestions(Difficulty difficulty, int numQuestions) {
        List<Question> filtered = new ArrayList<>();
        
        // First, try to get questions of selected difficulty
        for (Question q : questionBank) {
            if (q.getDifficulty() == difficulty) {
                filtered.add(q);
            }
        }
        
        // If not enough questions of selected difficulty, add others
        if (filtered.size() < numQuestions) {
            for (Question q : questionBank) {
                if (q.getDifficulty() != difficulty && !filtered.contains(q)) {
                    filtered.add(q);
                }
            }
        }
        
        Collections.shuffle(filtered);
        return filtered.subList(0, Math.min(numQuestions, filtered.size()));
    }
    
    private static void countdown() {
        System.out.println("\n🤖 ARIA: Initializing quiz protocols... Get ready!");
        for (int i = 3; i > 0; i--) {
            System.out.println("🚀 " + i + "...");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        System.out.println("🏁 GO! Let the quiz begin!");
    }
}