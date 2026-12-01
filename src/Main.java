void main() {
    double etudeHours;
    double otmHours;
    double choreoHours;
    double otherHours;

    // Create the scanner
    Scanner in = new Scanner(System.in);

    IO.println("=== Audition Tracker ===");
    IO.println("Enter audition name:");

    String audition = in.nextLine();

    // Read hours from file
    try (BufferedReader br = new BufferedReader(new FileReader(audition + ".txt"))) {
        etudeHours = Double.parseDouble(br.readLine());
        otmHours = Double.parseDouble(br.readLine());
        choreoHours = Double.parseDouble(br.readLine());
        otherHours = Double.parseDouble(br.readLine());
    } catch (IOException e) {
        // If the file doesn't exist, initialize all hours to 0
        IO.println(audition + " doesn't yet exist, new file will be created upon saving");
        etudeHours = 0.0;
        otmHours = 0.0;
        choreoHours = 0.0;
        otherHours = 0.0;
    }

    // Main running loop handling adding and viewing hours
    String response;
    do {
        IO.println("Add hours, view hours, or save and exit the program?");
        IO.println("[1 - Add/2 - View/3 - Save & Exit]");
        response = in.nextLine();
        IO.println();
        if (response.equals("1")) {
            // Option 1 - Add hours to a category
            IO.println("Choose a category:");
            IO.println("[1 - Etudes/2 - OTM/3 - Choreography/4 - Other]");
            switch (in.nextLine()) {
                case "1" -> {
                    // Category 1 - Etude hours
                    IO.println();
                    IO.println("How many hours?");
                    // Check whether input is a number
                    if (in.hasNextDouble()) {
                        double num = in.nextDouble();
                        // Check for negative hours
                        if (num < 0.0) {
                            IO.println();
                            IO.println("Hours cannot be negative");
                        } else {
                            etudeHours += num;
                        }
                    } else {
                        IO.println();
                        IO.println("Hours must be a number");
                    }
                    in.nextLine(); // Clear leftover line/newline
                    IO.println();
                }
                case "2" -> {
                    // Category 2 - OTM (On the Move) hours
                    IO.println();
                    IO.println("How many hours?");
                    // Check whether input is a number
                    if (in.hasNextDouble()) {
                        double num = in.nextDouble();
                        // Check for negative hours
                        if (num < 0.0) {
                            IO.println();
                            IO.println("Hours cannot be negative");
                        } else {
                            otmHours += num;
                        }
                    } else {
                        IO.println();
                        IO.println("Hours must be a number");
                    }
                    in.nextLine(); // Clear leftover line/newline
                    IO.println();
                }
                case "3" -> {
                    // Category 3 - Choreography hours
                    IO.println();
                    IO.println("How many hours?");
                    // Check whether input is a number
                    if (in.hasNextDouble()) {
                        double num = in.nextDouble();
                        // Check for negative hours
                        if (num < 0.0) {
                            IO.println();
                            IO.println("Hours cannot be negative");
                        } else {
                            choreoHours += num;
                        }
                    } else {
                        IO.println();
                        IO.println("Hours must be a number");
                    }
                    in.nextLine(); // Clear leftover line/newline
                    IO.println();
                }
                case "4" -> {
                    // Category 4 - Other hours
                    IO.println();
                    IO.println("How many hours?");
                    // Check whether input is a number
                    if (in.hasNextDouble()) {
                        double num = in.nextDouble();
                        // Check for negative hours
                        if (num < 0.0) {
                            IO.println();
                            IO.println("Hours cannot be negative");
                        } else {
                            otherHours += num;
                        }
                    } else {
                        IO.println();
                        IO.println("Hours must be a number");
                    }
                    in.nextLine(); // Clear leftover line/newline
                    IO.println();
                }
                default -> IO.println("Invalid category");
            }
        } else if (response.equals("2")) {
            // Option 2 - View hours in each category and total hours
            IO.println("Etudes: " + etudeHours + " hours");
            IO.println("OTM: " + otmHours + " hours");
            IO.println("Choreography: " + choreoHours + " hours");
            IO.println("Other: " + otherHours + " hours");
            IO.println("Overall: " + (etudeHours + otmHours + choreoHours + otherHours) + " hours");
            IO.println();
        } else if (response.equals("3")) {
            // Option 3 - Exit the program
            IO.println("Final hours:");
        } else {
            IO.println("Invalid option");
            IO.println();
        }
    } while (!response.equals("3"));

    // Print total hours one more time before saving to file and exiting
    IO.println("Etudes: " + etudeHours + " hours");
    IO.println("OTM: " + otmHours + " hours");
    IO.println("Choreography: " + choreoHours + " hours");
    IO.println("Other: " + otherHours + " hours");
    IO.println("Overall: " + (etudeHours + otmHours + choreoHours + otherHours) + " hours");
    IO.println();

    // Save hours to file (creates new file if one doesn't exist)
    try (BufferedWriter bw = new BufferedWriter(new FileWriter(audition + ".txt"))) {
        bw.write(String.valueOf(etudeHours));
        bw.newLine();
        bw.write(String.valueOf(otmHours));
        bw.newLine();
        bw.write(String.valueOf(choreoHours));
        bw.newLine();
        bw.write(String.valueOf(otherHours));
        IO.println("Successfully saved to " + audition + ".txt");
    } catch (IOException e) {
        IO.println("Could not find/create " + audition + ".txt, not saved");
    }
}