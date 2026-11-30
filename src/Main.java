void main() {
    double etudeHours;
    double otmHours;
    double choreoHours;
    double otherHours;

    // Read hours from file
    try (BufferedReader br = new BufferedReader(new FileReader("hours.txt"))) {
        etudeHours = Double.parseDouble(br.readLine());
        otmHours = Double.parseDouble(br.readLine());
        choreoHours = Double.parseDouble(br.readLine());
        otherHours = Double.parseDouble(br.readLine());
    } catch (IOException e) {
        // If the file doesn't exist, initialize all hours to 0
        etudeHours = 0.0;
        otmHours = 0.0;
        choreoHours = 0.0;
        otherHours = 0.0;
    }

    // Create the scanner
    Scanner in = new Scanner(System.in);

    // Main running loop handling adding and viewing hours
    String response;
    do {
        IO.println("Add hours, view hours, or exit program?");
        IO.println("[1 - Add/2 - View/3 - Exit]");
        response = in.nextLine();
        if (response.equals("1")) {
            IO.println("Choose a category:");
            IO.println("[1 - Etudes/2 - OTM/3 - Choreography/4 - Other]");
            switch (in.nextLine()) {
                case "1" -> {
                    IO.println("How many hours?");
                    etudeHours += in.nextDouble();
                    in.nextLine(); // Clear leftover newline
                }
                case "2" -> {
                    IO.println("How many hours?");
                    otmHours += in.nextDouble();
                    in.nextLine(); // Clear leftover newline
                }
                case "3" -> {
                    IO.println("How many hours?");
                    choreoHours += in.nextDouble();
                    in.nextLine(); // Clear leftover newline
                }
                case "4" -> {
                    IO.println("How many hours?");
                    otherHours += in.nextDouble();
                    in.nextLine(); // Clear leftover newline
                }
            }
        } else if (response.equals("2")) {
            IO.println("Etudes: " + etudeHours + " hours");
            IO.println("OTM: " + otmHours + " hours");
            IO.println("Choreography: " + choreoHours + " hours");
            IO.println("Other: " + otherHours + " hours");
            IO.println("Overall: " + (etudeHours + otmHours + choreoHours + otherHours) + " hours");
        } else if (response.equals("3")) {
            IO.println("Final hours:");
        }
    } while (!response.equals("3"));

    // Print total hours one more time before saving to file
    IO.println("Etudes: " + etudeHours + " hours");
    IO.println("OTM: " + otmHours + " hours");
    IO.println("Choreography: " + choreoHours + " hours");
    IO.println("Other: " + otherHours + " hours");
    IO.println("Overall: " + (etudeHours + otmHours + choreoHours + otherHours) + " hours");

    // Save hours to file
    try (BufferedWriter bw = new BufferedWriter(new FileWriter("hours.txt"))) {
        bw.write(String.valueOf(etudeHours));
        bw.newLine();
        bw.write(String.valueOf(otmHours));
        bw.newLine();
        bw.write(String.valueOf(choreoHours));
        bw.newLine();
        bw.write(String.valueOf(otherHours));
    } catch (IOException e) {
        IO.println("Could not find/create hours.txt");
    }
}