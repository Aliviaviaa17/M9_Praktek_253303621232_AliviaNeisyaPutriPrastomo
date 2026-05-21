import java.util.HashSet;
import java.util.ArrayList;
import java.util.HashMap;

public class GuildSystem {
    public static void main(String[] args) {
        
        // 2. Implementasi Set (Pencegah KTP Dobel)
        HashSet<String> registeredID = new HashSet<>();
        registeredID.add("A01");
        registeredID.add("A02");
        registeredID.add("A01"); // Sengaja dibuat dobel

        // 3. Implementasi List (History Log)
        ArrayList<String> loginHistory = new ArrayList<>();
        loginHistory.add("A01 logged in");
        loginHistory.add("A02 logged in");

        // 4. Implementasi Map (Database Cepat)
        HashMap<String, String> memberJob = new HashMap<>();
        memberJob.put("A01", "Sniper");
        memberJob.put("A02", "Healer");

        // 5. Output (Print ke Terminal)
        System.out.println("========== OUTPUT GUILD SYSTEM ==========");
        
        // a. Print ukuran dari registeredID menggunakan .size()
        System.out.println("Ukuran registeredID: " + registeredID.size());
        System.out.println(); // Baris baru agar rapi

        // b. Looping pada loginHistory dan print isinya
        System.out.println("--- Login History ---");
        for (String history : loginHistory) {
            System.out.println(history);
        }
        System.out.println();

        // c. Ambil data Job dari ID "A02" secara langsung menggunakan .get()
        System.out.println("--- Pencarian Job Cepat ---");
        String jobA02 = memberJob.get("A02");
        System.out.println("Job dari ID A02 adalah: " + jobA02);
        
        System.out.println("=========================================");
    }
}