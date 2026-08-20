import java.util.*;

public class ResumeOptimizer {

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.println("---------");
        System.out.println(" RESUME OPTIMIZER");
        System.out.println("------");

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter your skills (comma separated): ");
        String skillsInput = sc.nextLine();

        System.out.print("Enter your education: ");
        String education = sc.nextLine();

        System.out.print("Enter job description: ");
        String jobDescription = sc.nextLine();

        // Convert skills into an array  
      //object name skills
      //we converted every thing to tolower
        String[] skills = skillsInput.toLowerCase().split(",");

        // Convert job description to lowercase
        jobDescription = jobDescription.toLowerCase();

        int matchedSkills = 0;

        System.out.println("\n========== RESUME ANALYSIS ==========");
        System.out.println("Candidate: " + name);
        System.out.println("Education: " + education);

        System.out.println("\nMatched Skills:");

        for (String skill : skills) {

            skill = skill.trim();

            if (jobDescription.contains(skill)) {
                System.out.println("✓ " + skill);
                matchedSkills++;
            }
        }

        // Calculate percentage
        int totalSkills = skills.length;

        double percentage = ((double) matchedSkills / totalSkills) * 100;

        System.out.println("\nATS Match Score: " +
                String.format("%.2f", percentage) + "%");

        // Suggestions
        System.out.println("\n========== SUGGESTIONS ==========");

        if (percentage >= 70) {
            System.out.println("Good match for the job!");
            System.out.println("Your resume contains many required skills.");
        }
        else if (percentage >= 40) {
            System.out.println("Average match.");
            System.out.println("Consider adding more job-related skills.");
        }
        else {
            System.out.println("Low match.");
            System.out.println("Add skills mentioned in the job description.");
        }

        System.out.println("\nResume optimization completed!");

        sc.close();
    }
}
